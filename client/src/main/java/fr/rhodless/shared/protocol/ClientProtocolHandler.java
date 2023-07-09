package fr.rhodless.shared.protocol;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import com.rabbitmq.client.*;
import fr.rhodless.shared.API;
import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.protocol.callback.CallbackListener;
import fr.rhodless.shared.protocol.callback.CallbackPacket;
import fr.rhodless.shared.protocol.callback.CallbackResultListener;
import fr.rhodless.shared.protocol.callback.CallbackResultPacket;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.*;

/**
 * @author Hugo
 */
public class ClientProtocolHandler implements ProtocolHandler {
    private static ClientProtocolHandler instance;

    private final ClientAPI client;

    private Channel channel;
    private final ClientCallbackHandler callback;

    private final Set<Short> incomingSelfListeningPackets = new HashSet<>();
    private final Set<PacketListener<Packet>> listeners = new HashSet<>();

    private static final Map<Short, Constructor<? extends Packet>> PACKETS_CONSTRUCTORS_BY_ID = new HashMap<>();

    private final UUID clientId;

    /**
     * Creates a new RabbitProtocol instance.
     */
    public ClientProtocolHandler(ClientAPI client) {
        instance = this;

        this.client = client;

        ConnectionFactory factory = ProtocolCredentials.getDefaultCredentials().getConnectionFactory();
        this.callback = new ClientCallbackHandler();
        this.clientId = UUID.randomUUID();

        try {
            Connection connection = factory.newConnection();
            this.channel = connection.createChannel();
        } catch (Exception e) {
            client.getLogger().severe("Failed to connect to RabbitProtocol. See stacktrace below.");
            e.printStackTrace();
        }

        this.registerPacket(CallbackResultPacket.class);
        this.registerListener(new CallbackResultListener());
    }

    /**
     * Registers a listener for a packet.
     *
     * @param packet The packet class.
     */
    public void registerPacket(Class<? extends Packet> packet) {
        PacketMeta annotation = packet.getAnnotation(PacketMeta.class);
        if (annotation == null) {
            throw new RuntimeException(packet.getName() + " packet need \"Packet\" annotation");
        }

        short packetId = annotation.packetId();
        if (packetId == -1) {
            throw new RuntimeException(packet.getName() + " packet need a defined packet ID");
        }

        if (PACKETS_CONSTRUCTORS_BY_ID.containsKey(packetId)) {
            throw new RuntimeException(new UnsupportedOperationException("'" + packetId + "' packet ID is already defined"));
        }

        try {
            PACKETS_CONSTRUCTORS_BY_ID.put(packetId, packet.getConstructor());

            if (packet.getAnnotation(PacketMeta.class).listenSelf()) {
                incomingSelfListeningPackets.add(packetId);
            }

            this.channel.queueDeclare(packet.getSimpleName(), true, false, false, null);
            this.channel.basicConsume(packet.getSimpleName(), true, getDeliverCallback(), getCancelCallback());

            if (packet.getAnnotation(PacketMeta.class).listenSelf()) {
                incomingSelfListeningPackets.add(packet.getAnnotation(PacketMeta.class).packetId());
            }
        } catch (Exception e) {
            client.getLogger().severe("Failed to register adapter. See stacktrace below.");
            e.printStackTrace();
        }
        client.getLogger().info("Registered packet " + packet.getSimpleName() + " to RabbitProtocol.");
    }

    /**
     * Registers a listener for a packet.
     *
     * @param listener The listener.
     */
    public void registerListener(PacketListener<? extends Packet> listener) {
        this.listeners.add((PacketListener<Packet>) listener);

        client.getLogger().info("Registered listener " + listener.getClass().getSimpleName() + " to RabbitProtocol.");
    }

    /**
     * Gets the delivery callback for every queue.
     *
     * @return The delivery callback.
     */
    private DeliverCallback getDeliverCallback() {
        return (s, delivery) -> {
            byte[] bytes = delivery.getBody();

            ByteArrayDataInput input = ByteStreams.newDataInput(bytes);
            Short packetId = input.readShort();
            Constructor<? extends Packet> constructor = PACKETS_CONSTRUCTORS_BY_ID.get(packetId);

            if (constructor == null) {
                throw new RuntimeException("Packet not registered!");
            }

            UUID sender = new UUID(input.readLong(), input.readLong());
            if (sender.equals(clientId) && !incomingSelfListeningPackets.contains(packetId)) {
                return;
            }

            try {
                Packet packet = constructor.newInstance();
                packet.read(input);

                PacketListener<Packet> packetListener = listeners.stream()
                        .filter(listener -> listener.getClazz().getSimpleName().equals(packet.getClass().getSimpleName()))
                        .findFirst().orElse(null);
                if (packetListener == null) {
                    client.getLogger().warning("No listener found for packet " + packet.getClass().getSimpleName());
                    return;
                }
                if (packetListener instanceof CallbackListener<?> && packet instanceof CallbackPacket) {
                    String result = ((CallbackListener) packetListener).getResult((CallbackPacket) packet);

                    if (result == null) return;

                    CallbackResultPacket callbackResultPacket = new CallbackResultPacket(((CallbackPacket) packet).getCallbackId(), result);
                    instance.sendPacket(callbackResultPacket);
                } else {
                    packetListener.onReceive(packet);
                }

                client.getLogger().info("Successfully received packet: " + packet.getClass().getSimpleName());
            } catch (Exception e) {
                client.getLogger().warning("Failed to read packet " + packetId + ". See stacktrace below.");
                e.printStackTrace();
            }


        };
    }

    /**
     * Gets the cancel callback for every queue.
     *
     * @return The cancel callback.
     */
    private CancelCallback getCancelCallback() {
        return s -> client.getLogger().severe("Failed to consume packet. " + s);
    }

    /**
     * Sends a packet to the RabbitProtocol server.
     *
     * @param packet The packet to send.
     */
    public void sendPacket(Packet packet) {
        try {
            ByteArrayDataOutput output = ByteStreams.newDataOutput();
            output.writeShort(packet.getPacketId());
            output.writeLong(clientId.getMostSignificantBits());
            output.writeLong(clientId.getLeastSignificantBits());
            packet.write(output);

            API.getExecutorService().execute(() -> {
                try {
                    channel.basicPublish("", packet.getClass().getSimpleName(), null, output.toByteArray());
                } catch (IOException e) {
                    client.getLogger().severe("Failed to send packet " + packet.getClass().getSimpleName() + " to RabbitProtocol. See stacktrace below.");
                    e.printStackTrace();
                }
            });
        } catch (IOException e) {
            client.getLogger().severe("Failed to send packet " + packet.getClass().getSimpleName() + " to RabbitProtocol. See stacktrace below.");
            e.printStackTrace();
        }
    }

    /**
     * Gets the RabbitCallback instance.
     *
     * @return The RabbitCallback instance.
     */
    public ClientCallbackHandler getCallback() {
        return callback;
    }

    /**
     * Gets the RabbitProtocol instance.
     *
     * @return The instance.
     */
    public static ClientProtocolHandler getInstance() {
        return instance;
    }
}
