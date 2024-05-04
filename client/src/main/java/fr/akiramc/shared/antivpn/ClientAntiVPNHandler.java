package fr.akiramc.shared.antivpn;

import com.google.gson.JsonObject;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.mongo.MongoCollection;
import lombok.Getter;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.time.Duration;
import java.util.*;
import java.util.function.Consumer;

@Getter
public class ClientAntiVPNHandler implements AntiVPNHandler {
    public final static String BYPASS_KEY = "BYPASS";
    public final static String REQUEST_ERROR_KEY = "REQUEST_ERROR";

    private final ClientAPI clientAPI;
    private final OkHttpClient httpclient;

    private final Map<String, Boolean> whitelistedIps = new HashMap<>();
    private final List<UUID> whitelistedPlayers = new ArrayList<>();

    private final Map<String, ClientVPNResult> cache = new HashMap<>();

    public ClientAntiVPNHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.httpclient = new OkHttpClient.Builder()
                .connectTimeout(Duration.ofSeconds(5))
                .readTimeout(Duration.ofSeconds(5))
                .build();

        clientAPI.getMongoHandler().getIpInfoCollection().findAll(ClientVPNResult.class).collectList().subscribe(results -> {
            for (ClientVPNResult result : results) {
                this.cache.put(result.getIp(), result);
            }
        });
    }

    @Override
    public void checkIp(UUID player, String ip, Consumer<VPNResult> consumer) {
        if (this.whitelistedIps.containsKey(ip)) {
            consumer.accept(new ClientVPNResult(ip, BYPASS_KEY, -1, BYPASS_KEY, IPType.NORMAL));
            return;
        }

        if (this.whitelistedPlayers.contains(player)) {
            consumer.accept(new ClientVPNResult(ip, BYPASS_KEY, -1, BYPASS_KEY, IPType.NORMAL));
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
                consumer.accept(new ClientVPNResult(ip, REQUEST_ERROR_KEY, -1, REQUEST_ERROR_KEY, IPType.NORMAL));
                return;
            }

            ClientVPNResult result = new ClientVPNResult(MongoCollection.GSON.fromJson(response.body().string(), JsonObject.class));

            this.cache.put(ip, result);
            clientAPI.getMongoHandler().getIpInfoCollection().saveIpInfo(result).subscribe();

            consumer.accept(result);
        } catch (Exception e) {
            e.printStackTrace();
            consumer.accept(new ClientVPNResult(ip, REQUEST_ERROR_KEY, -1, REQUEST_ERROR_KEY, IPType.NORMAL));
        }
    }

    @Override
    public boolean isWhitelisted(String ip) {
        return this.whitelistedIps.containsKey(ip);
    }

    @Override
    public boolean isWhitelistedPlayer(UUID player) {
        return this.whitelistedPlayers.contains(player);
    }

    @Override
    public void addWhitelist(String ip) {
        this.whitelistedIps.put(ip, true);

        clientAPI.getMongoHandler().getWhitelistedIPsCollection().saveAddress(ip).subscribe();
    }

    @Override
    public void removeWhitelist(String ip) {
        this.whitelistedIps.remove(ip);

        clientAPI.getMongoHandler().getWhitelistedIPsCollection().removeAddress(ip).subscribe();
    }

    @Override
    public void addWhitelistPlayer(UUID player) {
        this.whitelistedPlayers.add(player);

        clientAPI.getMongoHandler().getWhitelistedPlayersCollection().savePlayer(player).subscribe();
    }

    @Override
    public void removeWhitelistPlayer(UUID player) {
        this.whitelistedPlayers.remove(player);

        clientAPI.getMongoHandler().getWhitelistedPlayersCollection().removePlayer(player).subscribe();
    }
}
