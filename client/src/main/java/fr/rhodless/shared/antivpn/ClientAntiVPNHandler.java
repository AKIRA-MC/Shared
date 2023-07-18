package fr.rhodless.shared.antivpn;

import com.google.gson.JsonObject;
import com.hazelcast.collection.IList;
import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.hazelcast.HazelcastHandler;
import fr.rhodless.shared.mongo.MongoCollection;
import lombok.AccessLevel;
import lombok.Getter;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.time.Duration;
import java.util.function.Consumer;

@Getter
public class ClientAntiVPNHandler implements AntiVPNHandler {

    @Getter(AccessLevel.NONE)
    private final ClientAPI clientAPI;
    private final IList<String> whitelistedIps;

    public final static String BYPASS_KEY = "BYPASS";
    public final static String REQUEST_ERROR_KEY = "REQUEST_ERROR";

    private final OkHttpClient httpclient;

    public ClientAntiVPNHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.httpclient = new OkHttpClient.Builder()
                .connectTimeout(Duration.ofSeconds(5))
                .readTimeout(Duration.ofSeconds(5))
                .build();

		this.whitelistedIps = clientAPI.getHazelcastHandler().getHzcInstance().getList(HazelcastHandler.WHITELISTED_IPS_LIST);
    }

    @Override
    public void checkIp(String ip, Consumer<VPNResult> consumer) {
        clientAPI.getExecutorService().execute(() -> {
            if (this.whitelistedIps.contains(ip)) {
                consumer.accept(new ClientVPNResult(ip, BYPASS_KEY, -1, BYPASS_KEY, IPType.NORMAL));
                return;
            }

            clientAPI.getMongoHandler().getWhitelistedIpsCollection().exists(ip).subscribe(exists -> {
                if (exists) {
                    consumer.accept(new ClientVPNResult(ip, BYPASS_KEY, -1, BYPASS_KEY, IPType.NORMAL));
                    return;
                }

                Request.Builder request = new Request.Builder()
                        .url("https://beta.iprisk.info/v1/" + ip)
                        .addHeader("User-Agent", "Akira - Anti VPN");

                try (Response response = httpclient.newCall(request.build()).execute())	{
                    if (response.code() != 200 || response.body() == null) {
                        consumer.accept(new ClientVPNResult(ip, REQUEST_ERROR_KEY, -1, REQUEST_ERROR_KEY, IPType.NORMAL));
                        return;
                    }

                    consumer.accept(new ClientVPNResult(MongoCollection.GSON.fromJson(response.body().string(), JsonObject.class)));
                } catch (Exception e) {
                    consumer.accept(new ClientVPNResult(ip, REQUEST_ERROR_KEY, -1, REQUEST_ERROR_KEY, IPType.NORMAL));
                }
            });
        });
    }

    @Override
    public boolean isWhitelisted(String ip) {
        return false;
    }

    @Override
    public void addWhitelist(String ip) {

    }

    @Override
    public void removeWhitelist(String ip) {

    }
}
