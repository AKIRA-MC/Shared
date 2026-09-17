package fr.akiramc.shared.hazelcast;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.client.config.ClientConnectionStrategyConfig;
import com.hazelcast.client.config.ClientNetworkConfig;
import com.hazelcast.client.config.ConnectionRetryConfig;
import com.hazelcast.collection.IList;
import com.hazelcast.config.*;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;
import com.hazelcast.nio.serialization.StreamSerializer;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.profile.practice.WrapperProfileData;
import fr.akiramc.shared.profile.practice.hazelcast.WrapperProfileDataSerializer;
import lombok.Getter;
import lombok.SneakyThrows;

import javax.annotation.Nonnull;

@Getter
public class HazelcastHandler {
    public static final String PROFILES_MAP = "profiles";
    public static final String NAME_TO_UUID_MAP = "nameToUUID";
    public static final String UUID_TO_NAME_MAP = "uuidToName";
    public static final String DISCORD_TO_UUID_MAP = "discordToUUID";
    public static final String DISCORD_CACHE_TO_UUID_MAP = "uuidToDiscordCode";
    public static final String UUID_TO_TEXTURE_MAP = "uuidToTexture";

    public static final String GUILDS_MAP = "guilds";
    public static final String GUILDS_NAME_TO_UUID_MAP = "guildsNameToUUID";

    public static final String REPORTS_MAP = "reports";
    public static final String MATCH_MAP = "match";

    public static final String PUNISHMENTS_MAP = "punishments";

    public static final String STATISTICS_MAP = "statistics";

    public static final String PRACTICE_PROFILES = "practice_profiles";

    public static final String PROFILE_COLORS_MAP = "profile_colors";

    public static final String POLAR_PROFILES = "polar_profiles";

    public static final String ALT_PROFILES_MAP = "alt_profiles";

    private final ClientAPI clientAPI;
    private final HazelcastInstance hzcInstance;

    @SneakyThrows
    public HazelcastHandler(String ip, ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        ClientConfig config = new ClientConfig();

        // Properties
        config.setProperty("hazelcast.client.statistics.enabled", "true");
        config.setProperty("pool.size", "10");

        // Client network config
        ClientNetworkConfig networkConfig = config.getNetworkConfig();
        networkConfig.getAutoDetectionConfig().setEnabled(false);
        networkConfig.addAddress(java.util.Objects.requireNonNullElse(System.getenv("INFRA_HOST"), clientAPI.getIp()));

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

        this.setupNearCache(config);

        SerializerConfig serializerConfig;

        try {
            Class<?> clazz = Class.forName("fr.akiramc.practice.profile.data.hazelcast.PracticeProfileDataSerializer");
            StreamSerializer object = (StreamSerializer) clazz.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            serializerConfig = new SerializerConfig().setImplementation(object).setTypeClass(WrapperProfileData.class);
            System.out.println("Serializer loaded: " + object.getClass().getName());
        } catch (Exception e) {
            final ClassLoader hazelcastClassLoader = Hazelcast.class.getClassLoader();
            ClassLoader classLoader = new ClassLoader(hazelcastClassLoader) {

                @Override
                public Class<?> loadClass(String name) throws ClassNotFoundException {
                    if (name.equals("fr.akiramc.practice.profile.data.EngineProfileData")) {
                        return WrapperProfileData.class;
                    }
                    return hazelcastClassLoader.loadClass(name);
                }
            };
            config.setClassLoader(classLoader);

            serializerConfig = new SerializerConfig()
                    .setImplementation(new WrapperProfileDataSerializer())
                    .setTypeClass(WrapperProfileData.class);

            System.out.println("Default serializer loaded: " + serializerConfig.getImplementation().getClass().getName());
        }

        config.getSerializationConfig().addSerializerConfig(serializerConfig);

        hzcInstance = HazelcastClient.newHazelcastClient(config);
    }

    public <K, V> IMap<K, V> getMap(@Nonnull String var1) {
        if (ClientAPI.DEV) {
            var1 += "_dev";
        }

        if (ClientAPI.BETA) {
            var1 += "_beta";
        }

        return hzcInstance.getMap(var1);
    }

    public <E> IList<E> getList(@Nonnull String var1) {
        if (ClientAPI.DEV) {
            var1 += "_dev";
        }

        if (ClientAPI.BETA) {
            var1 += "_beta";
        }

        return hzcInstance.getList(var1);
    }

    private void setupNearCache(ClientConfig config) {
        config.addNearCacheConfig(new NearCacheConfig()
                .setName(PROFILES_MAP)
                .setInvalidateOnChange(true)
                .setInMemoryFormat(InMemoryFormat.OBJECT)
                .setTimeToLiveSeconds(24 * 60 * 60)
                .setEvictionConfig(new EvictionConfig()
                        .setEvictionPolicy(EvictionPolicy.LRU)
                        .setMaxSizePolicy(MaxSizePolicy.ENTRY_COUNT)
                        .setSize(10000)
                ).setLocalUpdatePolicy(NearCacheConfig.LocalUpdatePolicy.INVALIDATE));

        config.addNearCacheConfig(new NearCacheConfig()
                .setName(PRACTICE_PROFILES)
                .setInvalidateOnChange(true)
                .setInMemoryFormat(InMemoryFormat.OBJECT)
                .setTimeToLiveSeconds(24 * 60 * 60)
                .setEvictionConfig(new EvictionConfig()
                        .setEvictionPolicy(EvictionPolicy.LRU)
                        .setMaxSizePolicy(MaxSizePolicy.ENTRY_COUNT)
                        .setSize(10000)
                ).setLocalUpdatePolicy(NearCacheConfig.LocalUpdatePolicy.INVALIDATE));

        config.addNearCacheConfig(new NearCacheConfig()
                .setName(STATISTICS_MAP)
                .setInvalidateOnChange(true)
                .setInMemoryFormat(InMemoryFormat.OBJECT)
                .setTimeToLiveSeconds(60 * 60)
                .setEvictionConfig(new EvictionConfig()
                        .setEvictionPolicy(EvictionPolicy.LRU)
                        .setMaxSizePolicy(MaxSizePolicy.ENTRY_COUNT)
                        .setSize(2000)
                ).setLocalUpdatePolicy(NearCacheConfig.LocalUpdatePolicy.INVALIDATE));
    }
}
