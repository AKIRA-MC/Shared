package fr.akiramc.shared.connection;

import com.google.gson.JsonObject;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.collections.IpInfoCollection;
import fr.akiramc.shared.profile.Profile;
import lombok.Getter;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.logging.Level;

@Getter
public class ClientConnectionHandler implements ConnectionHandler {
    public final static String OK = "ok";

    private final ClientAPI clientAPI;
    private final OkHttpClient httpclient;

    private final Map<String, ProxyConnectionResult> cache = new HashMap<>();
    private final IpInfoCollection collection;

    public ClientConnectionHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.httpclient = new OkHttpClient.Builder()
                .connectTimeout(Duration.ofSeconds(5))
                .readTimeout(Duration.ofSeconds(5))
                .build();

        this.collection = clientAPI.getMongoHandler().getIpInfoCollection();

        collection.findAll(ProxyConnectionResult.class).collectList().subscribe(results -> {
            for (ProxyConnectionResult result : results) {
                this.cache.put(result.getIp(), result);
            }
        });
    }

    @Override
    public void checkIp(UUID player, String ip, Consumer<ConnectionResult> consumer) {
        Profile profile = clientAPI.getProfileHandler().getProfile(player);
        if (profile.isVpnBypass()) {
            consumer.accept(new ProxyConnectionResult(OK, ip, false));
            return;
        }

        if (this.cache.containsKey(ip)) {
            consumer.accept(this.cache.get(ip));
            return;
        }

        clientAPI.getLogger().info("Checking VPN result for IP of player " + player);

        Request.Builder request = new Request.Builder()
                .url("https://proxycheck.io/v2/" + ip + "?vpn=1&key=wsrc4q-8710e1-560950-324v08")
                .addHeader("User-Agent", "AKIRA - Anti VPN");

        try (Response response = httpclient.newCall(request.build()).execute()) {
            if (response.code() != 200 || response.body() == null) {
                consumer.accept(new ProxyConnectionResult("error", ip, false));
                clientAPI.getLogger().info("Failed to check VPN result for IP of player " + player);
                return;
            }

            ProxyConnectionResult result = new ProxyConnectionResult(MongoCollection.GSON.fromJson(response.body().string(), JsonObject.class));
            clientAPI.getLogger().info("VPN result for IP of player " + player + ": " + result.getStatus() + " with proxy: " + result.isProxy());

            this.cache.put(ip, result);
            collection.saveIpInfo(result).subscribe();

            consumer.accept(result);
        } catch (Exception e) {
            clientAPI.getLogger().info("Failed to check VPN result for IP of player " + player);
            consumer.accept(new ProxyConnectionResult(OK, ip, false));
        }
    }

    @Override
    public boolean isWhitelisted(String ip) {
        ConnectionResult result = this.cache.get(ip);
        return result != null && !result.isProxy();
    }

    @Override
    public boolean isWhitelistedPlayer(Profile profile) {
        return profile.isVpnBypass();
    }

    @Override
    public void addWhitelist(String ip) {
        collection.whitelistIp(ip).subscribe();
    }

    @Override
    public void removeWhitelist(String ip) {
        collection.removeIpInfo(new ProxyConnectionResult(OK, ip, false)).subscribe();
    }

    @Override
    public void addWhitelistPlayer(Profile profile) {
        profile.setVpnBypass(true);
        clientAPI.getProfileHandler().saveProfile(profile);
    }

    @Override
    public void removeWhitelistPlayer(Profile profile) {
        profile.setVpnBypass(false);
        clientAPI.getProfileHandler().saveProfile(profile);
    }
}
