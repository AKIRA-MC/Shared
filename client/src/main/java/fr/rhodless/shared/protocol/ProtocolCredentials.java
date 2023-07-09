package fr.rhodless.shared.protocol;

import com.rabbitmq.client.ConnectionFactory;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ProtocolCredentials {
    private final String host;
    private final String username;
    private final String password;
    private final int heartbeat;
    private final int connectionTimeout;
    private final int handshakeTimeout;
    private final int workPoolTimeout;
    private final boolean automaticRecovery;

    /**
     * Creates a new RabbitMQ connection factory.
     *
     * @return The connection factory.
     */
    public ConnectionFactory getConnectionFactory() {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(host);
        factory.setPort(5672);
        factory.setUsername(this.username);
        factory.setPassword(this.password);
        factory.setRequestedHeartbeat(this.heartbeat);
        factory.setConnectionTimeout(this.connectionTimeout);
        factory.setHandshakeTimeout(this.handshakeTimeout);
        factory.setWorkPoolTimeout(this.workPoolTimeout);
        factory.setAutomaticRecoveryEnabled(this.automaticRecovery);

        return factory;
    }

    public static ProtocolCredentials getDefaultCredentials() {
        return new ProtocolCredentials(
                "localhost",
                "guest",
                "guest",
                60,
                10000,
                10000,
                10000,
                true
        );
    }
}
