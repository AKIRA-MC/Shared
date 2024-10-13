package fr.akiramc.shared.connection;

import com.google.gson.JsonObject;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.collections.IpInfoCollection;
import fr.akiramc.shared.profile.ClientProfile;
import fr.akiramc.shared.profile.Profile;
import lombok.Getter;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.time.Duration;
import java.util.*;
import java.util.function.Consumer;

@Getter
public class ClientConnectionHandler implements ConnectionHandler {
    public final static String BYPASS_KEY = "BYPASS";
    public final static String REQUEST_ERROR_KEY = "REQUEST_ERROR";

    private final ClientAPI clientAPI;
    private final OkHttpClient httpclient;

    private final Map<String, Boolean> whitelistedIps = new HashMap<>();

    private final Map<String, ClientConnectionResult> cache = new HashMap<>();
    private final IpInfoCollection collection;

    public ClientConnectionHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.httpclient = new OkHttpClient.Builder()
                .connectTimeout(Duration.ofSeconds(5))
                .readTimeout(Duration.ofSeconds(5))
                .build();

        this.collection = clientAPI.getMongoHandler().getIpInfoCollection();

        collection.findAll(ClientConnectionResult.class).collectList().subscribe(results -> {
            for (ClientConnectionResult result : results) {
                this.cache.put(result.getIp(), result);
            }
        });
    }

    @Override
    public void checkIp(UUID player, String ip, Consumer<ConnectionResult> consumer) {
        Profile profile = clientAPI.getProfileHandler().getProfile(player);
        if (profile.isVpnBypass()) {
            consumer.accept(new ClientConnectionResult(ip, BYPASS_KEY, -1, BYPASS_KEY, AddressType.NORMAL));
            return;
        }

        if (this.whitelistedIps.containsKey(ip)) {
            consumer.accept(new ClientConnectionResult(ip, BYPASS_KEY, -1, BYPASS_KEY, AddressType.NORMAL));
            return;
        }

        if (this.cache.containsKey(ip)) {
            consumer.accept(this.cache.get(ip));
            return;
        }

        Request.Builder request = new Request.Builder()
                .url("https://beta.iprisk.info/v1/" + ip)
                .addHeader("User-Agent", "Akira - Anti VPN");

        try (Response response = httpclient.newCall(request.build()).execute()) {
            if (response.code() != 200 || response.body() == null) {
                consumer.accept(new ClientConnectionResult(ip, REQUEST_ERROR_KEY, -1, REQUEST_ERROR_KEY, AddressType.NORMAL));
                return;
            }

            ClientConnectionResult result = new ClientConnectionResult(MongoCollection.GSON.fromJson(response.body().string(), JsonObject.class));

            this.cache.put(ip, result);
            collection.saveIpInfo(result).subscribe();

            consumer.accept(result);
        } catch (Exception e) {
            e.printStackTrace();
            consumer.accept(new ClientConnectionResult(ip, REQUEST_ERROR_KEY, -1, REQUEST_ERROR_KEY, AddressType.NORMAL));
        }
    }

    @Override
    public boolean isWhitelisted(String ip) {
        return this.whitelistedIps.containsKey(ip);
    }

    @Override
    public boolean isWhitelistedPlayer(UUID player) {
        return clientAPI.getProfileHandler().getProfile(player).isVpnBypass();
    }

    @Override
    public void addWhitelist(String ip) {
        this.whitelistedIps.put(ip, true);
        collection.whitelistIp(ip).subscribe();
    }

    @Override
    public void removeWhitelist(String ip) {
        this.whitelistedIps.remove(ip);
        collection.removeIpInfo(new ClientConnectionResult(ip, BYPASS_KEY, -1, BYPASS_KEY, AddressType.NORMAL)).subscribe();
    }

    @Override
    public void addWhitelistPlayer(UUID player) {
        ClientProfile profile = (ClientProfile) clientAPI.getProfileHandler().getProfile(player);
        profile.setVpnBypass(true);
        clientAPI.getProfileHandler().saveProfile(profile);
    }

    @Override
    public void removeWhitelistPlayer(UUID player) {
        ClientProfile profile = (ClientProfile) clientAPI.getProfileHandler().getProfile(player);
        profile.setVpnBypass(false);
        clientAPI.getProfileHandler().saveProfile(profile);
    }
}
