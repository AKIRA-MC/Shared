package fr.rhodless.shared.hazelcast;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.client.config.ClientConnectionStrategyConfig;
import com.hazelcast.client.config.ClientNetworkConfig;
import com.hazelcast.client.config.ConnectionRetryConfig;
import com.hazelcast.config.InMemoryFormat;
import com.hazelcast.config.NearCacheConfig;
import com.hazelcast.core.HazelcastInstance;
import fr.rhodless.shared.ClientAPI;
import lombok.Getter;

import java.util.UUID;

@Getter
public class HazelcastHandler {
    public static final String PROFILES_MAP = "profiles";
    public static final String NAME_TO_UUID_MAP = "nameToUUID";

    private final ClientAPI clientAPI;
    private final HazelcastInstance hzcInstance;

    public HazelcastHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        ClientConfig config = new ClientConfig();

        // Properties
        config.setProperty("hazelcast.client.statistics.enabled", "true");
        config.setProperty("pool.size", "10");

        // Cluster name
        config.setClusterName("master");

        // Instance name
        config.setInstanceName("master");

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

        // Near caches
        setupNearCaches(config);

        hzcInstance = HazelcastClient.newHazelcastClient(config);
    }

    private void setupNearCaches(ClientConfig config) {
        // players cache

        config.addNearCacheConfig(new NearCacheConfig()
                .setName(PROFILES_MAP)
                .setInvalidateOnChange(true)
                .setInMemoryFormat(InMemoryFormat.OBJECT)
                .setCacheLocalEntries(true)
                .setLocalUpdatePolicy(NearCacheConfig.LocalUpdatePolicy.CACHE_ON_UPDATE));

        config.addNearCacheConfig(new NearCacheConfig()
                .setName(NAME_TO_UUID_MAP)
                .setInvalidateOnChange(true)
                .setInMemoryFormat(InMemoryFormat.OBJECT)
                .setCacheLocalEntries(true)
                .setLocalUpdatePolicy(NearCacheConfig.LocalUpdatePolicy.CACHE_ON_UPDATE));
    }
}
