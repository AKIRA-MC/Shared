package fr.akiramc.shared.protocol;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.protocol.adapters.StringTypeAdapter;
import lombok.Getter;
import org.redisson.Redisson;
import org.redisson.api.RTopic;
import org.redisson.api.RedissonClient;
import org.redisson.api.listener.MessageListener;
import org.redisson.config.Config;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
import java.util.Map;

@Getter
public class ClientProtocolHandler implements ProtocolHandler {
    private final ClientAPI clientAPI;

    private final RedissonClient client;
    private final RTopic topic;
    private final HashMap<Class<? extends Packet>, PacketListener> adapters = new HashMap<>();
    private final HashMap<Class<? extends Packet>, String> types = new HashMap<>();
    private final HashMap<String, Class<? extends Packet>> cTypes = new HashMap<>();
    private Gson gson = new GsonBuilder().registerTypeAdapter(String.class, new StringTypeAdapter()).create();

    public ClientProtocolHandler(String ip, ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        Config config = new Config();
        config.useClusterServers().addNodeAddress("redis://" + Objects.requireNonNullElse(System.getenv("INFRA_HOST"), ip) + ":" + Objects.requireNonNullElse(System.getenv("REDIS_PORT"), "6379")).setPassword(System.getenv("AKIRA_KEY").split(":")[1]);

        this.client = Redisson.create(config);
        this.topic = this.client.getTopic(ClientAPI.DEV ? "shared-client-dev" : ClientAPI.BETA ? "shared-client-beta" : "shared-client");

        this.topic.addListener(String.class, new MessagingListener());
    }

    @Override
    public void registerTypeAdapter(Class<?> clazz, Object typeAdapter) {
        this.gson = gson.newBuilder()
                .registerTypeAdapter(clazz, typeAdapter)
                .create();
    }

    @Override
    public void registerAdapter(Class<? extends Packet> clazz, PacketListener listener) {
        this.adapters.put(clazz, listener);
        String uuid = clazz.getSimpleName();
        this.types.put(clazz, uuid);
        this.cTypes.put(uuid, clazz);
    }

    public void sendPacket(Packet packet) {
        clientAPI.getExecutorService().execute(() -> this.topic.publish(types.get(packet.getClass()) + ";" + gson.toJson(packet)));
    }

    private class MessagingListener implements MessageListener<String> {
        @Override
        public void onMessage(CharSequence charSequence, String s) {
            clientAPI.getExecutorService().execute(() -> {
                try {
                    if (s == null) {
                        return;
                    }

                    String[] split = s.split(";");
                    String id = split[0];
                    if (id == null || split.length < 2) {
                        return;
                    }

                    String data = split[1];
                    Class<? extends Packet> packetClazz = cTypes.get(id);
                    if (data == null || packetClazz == null) {
                        return;
                    }

                    Packet packet = gson.fromJson(data, packetClazz);
                    if (packet == null) {
                        return;
                    }

                    Class<? extends Packet> clazz = null;
                    for (Map.Entry<Class<? extends Packet>, String> entry : types.entrySet()) {
                        Class<? extends Packet> aClass = entry.getKey();
                        String s1 = entry.getValue();
                        if (s1.equalsIgnoreCase(id)) {
                            clazz = aClass;
                        }
                    }

                    PacketListener listener = adapters.get(clazz);
                    if (listener == null) {
                        return;
                    }

                    for (Method m : listener.getClass().getDeclaredMethods()) {
                        if (m.getDeclaredAnnotation(IncomingPacketHandler.class) != null) {
                            if (!m.getParameterTypes()[0].isAssignableFrom(packet.getClass())) {
                                continue;
                            }

                            try {
                                m.invoke(listener, packet);
                            } catch (IllegalAccessException | InvocationTargetException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }
    }
}