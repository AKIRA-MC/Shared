package fr.rhodless.shared.hazelcast;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.client.config.ClientConnectionStrategyConfig;
import com.hazelcast.client.config.ClientNetworkConfig;
import com.hazelcast.client.config.ConnectionRetryConfig;
import com.hazelcast.config.SerializationConfig;
import com.hazelcast.config.SerializerConfig;
import com.hazelcast.core.HazelcastInstance;
import fr.rhodless.shared.ClientAPI;
import lombok.Getter;

@Getter
public class HazelcastHandler {
    public static final String PROFILES_MAP = "profiles";
    public static final String NAME_TO_UUID_MAP = "nameToUUID";
    public static final String UUID_TO_NAME_MAP = "uuidToName";

    public static final String GUILDS_MAP = "guilds";
    public static final String GUILDS_NAME_TO_UUID_MAP = "guildsNameToUUID";

    public static final String WHITELISTED_IPS_LIST = "whitelistedIps";

    private final ClientAPI clientAPI;
    private final HazelcastInstance hzcInstance;

    public HazelcastHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        ClientConfig config = new ClientConfig();

        // Properties
        config.setProperty("hazelcast.client.statistics.enabled", "true");
        config.setProperty("pool.size", "10");

        // Client network config
        ClientNetworkConfig networkConfig = config.getNetworkConfig();
        networkConfig.getAutoDetectionConfig().setEnabled(false);

        // Client connection strategy config
        ClientConnectionStrategyConfig connectionStrategyConfig = config.getConnectionStrategyConfig();
        connectionStrategyConfig.setAsyncStart(false);
        connectionStrategyConfig.setReconnectMode(ClientConnectionStrategyConfig.ReconnectMode.ASYNC);

        // On connection lost/fail
        ConnectionRetryConfig connectionRetryConfig = connectionStrategyConfig.getConnectionRetryConfig();
        connectionRetryConfig
                .setInitialBackoffMillis(1000)
                .setMaxBackoffMillis(30000)
                .setMultiplier(2)
                .setJitter(0.2);

        hzcInstance = HazelcastClient.newHazelcastClient(config);
    }
}
