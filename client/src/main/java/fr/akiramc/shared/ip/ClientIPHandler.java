package fr.akiramc.shared.ip;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hazelcast.map.IMap;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.ip.alt.ClientAlt;
import fr.akiramc.shared.ip.collection.AltProfileCollection;
import fr.akiramc.shared.ip.collection.ClientIPCollection;
import fr.akiramc.shared.ip.profile.AltProfile;
import fr.akiramc.shared.ip.profile.ClientAltProfile;
import fr.akiramc.shared.ip.protocol.packet.AltProfileUpdatePacket;
import fr.akiramc.shared.ip.protocol.packet.ProfileAltAddPacket;
import fr.akiramc.shared.ip.protocol.packet.ProfileAltRemovePacket;
import lombok.Getter;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

@Getter
public class ClientIPHandler implements IPHandler {
    private final ClientAPI clientAPI;

    private final Map<UUID, ClientAltProfile> onlineAltProfiles = new HashMap<>();

    private final IMap<UUID, ClientAltProfile> altProfilesCache;

    private final AltProfileCollection altProfileCollection;
    private final ClientIPCollection clientIPCollection;

    public ClientIPHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        HazelcastHandler hazelcastHandler = clientAPI.getHazelcastHandler();
        this.altProfilesCache = hazelcastHandler.getMap(HazelcastHandler.ALT_PROFILES_MAP);

        this.altProfileCollection = new AltProfileCollection(clientAPI.getMongoHandler());
        this.clientIPCollection = new ClientIPCollection(clientAPI.getMongoHandler());
    }

    @Override
    public String getIPHash(String rawIp) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashBytes = md.digest(rawIp.getBytes());

            long value = 0;
            for (int i = 0; i < 5; i++) {
                value = (value << 8) + (hashBytes[i] & 0xff);
            }

            return String.format("%010x", value & 0xffffffffffL);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 not available", e);
        }
    }

    @Override
    public AltProfile getAltProfile(UUID uniqueId) {
        return this.onlineAltProfiles.get(uniqueId);
    }

    @Override
    public AltProfile createAltProfile(UUID uniqueId, String rawIp) {
        ClientIP ip = gatherIpInformation(uniqueId, rawIp);

        ClientAltProfile newAltProfile = new ClientAltProfile(uniqueId, ip);

        this.altProfilesCache.putAsync(uniqueId, newAltProfile);
        this.onlineAltProfiles.put(uniqueId, newAltProfile);

        altProfileCollection.saveAltProfile(newAltProfile).subscribe();

        clientAPI.getProtocolHandler().sendPacket(new AltProfileUpdatePacket(newAltProfile));

        return newAltProfile;
    }

    @Override
    public ClientIP gatherIpInformation(UUID owner, String rawIp) {
        try {
            // Get API key from environment variable
            String apiKey = System.getenv("V4_KEY");
            if (apiKey == null || apiKey.isBlank()) {
                // No v4Guard key: keep the IP hash (alts/bans still work), skip geolocation
                return new ClientIP(owner, getIPHash(rawIp), "Unknown", "Unknown", null, null, null, 0);
            }

            // Build the API URL
            String apiUrl = "https://dashboard.v4guard.io/api/v1/geolocate?query=" + rawIp;

            // Create OkHttp request
            Request.Builder request = new Request.Builder()
                    .url(apiUrl)
                    .header("Accept", "application/json")
                    .header("User-Agent", "v4Guard API")
                    .header("X-V4G-KEY", apiKey)
                    .get();

            // Execute the request
            try (Response response = clientAPI.getTranslationHandler().getHttpclient().newCall(request.build()).execute()) {
                // Check if request was successful
                if (!response.isSuccessful() || response.body() == null) {
                    throw new RuntimeException("API request failed with status: " + response.code());
                }

                // Get response body
                String responseBody = response.body().string();

                // Parse JSON response
                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode jsonNode = objectMapper.readTree(responseBody);

                // Check if API response indicates success
                if (!jsonNode.get("success").asBoolean()) {
                    throw new RuntimeException("API returned error: " + jsonNode.get("message").asText());
                }

                // Extract data from the response
                JsonNode data = jsonNode.get("data");
                JsonNode location = data.get("location");
                JsonNode connection = data.get("connection");

                // Map to ClientIP object
                String isp = connection.get("organization").asText();
                String country = location.get("country").get("name").asText();
                String region = location.get("region").get("name").asText(null); // API example shows null
                String city = location.get("city").asText(null); // API example shows null
                String zip = location.get("zip").asText(null);
                int asn = connection.get("asn").asInt();

                return new ClientIP(owner, getIPHash(rawIp), isp, country, region, city, zip, asn);
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to gather IP information for: " + rawIp, e);
        }
    }

    @Override
    public void saveAltProfile(AltProfile altProfile) {
        ClientAltProfile clientAltProfile = (ClientAltProfile) altProfile;
        this.altProfilesCache.putAsync(altProfile.getUniqueId(), clientAltProfile);

        altProfileCollection.saveAltProfile(clientAltProfile).subscribe();

        clientAPI.getProtocolHandler().sendPacket(new AltProfileUpdatePacket(clientAltProfile));
    }

    @Override
    public void loadAltProfile(UUID uniqueId, Consumer<AltProfile> consumer) {
        if (this.onlineAltProfiles.containsKey(uniqueId)) {
            consumer.accept(this.onlineAltProfiles.get(uniqueId));
            return;
        }

        this.loadAltProfileResult(consumer, uniqueId);
    }

    @Override
    public AltProfile loadAltProfile(UUID uniqueId) {
        if (this.onlineAltProfiles.containsKey(uniqueId)) {
            return this.onlineAltProfiles.get(uniqueId);
        }

        if (this.altProfilesCache.containsKey(uniqueId)) {
            try {
                ClientAltProfile altProfile = this.altProfilesCache.get(uniqueId);

                if (altProfile != null) {
                    return altProfile;
                }
            } catch (Exception e) {
                e.printStackTrace();
                this.altProfilesCache.remove(uniqueId);
            }
        }

        return this.altProfileCollection.loadAltProfile(uniqueId).block();
    }

    @Override
    public boolean hasAltProfile(UUID uniqueId) {
        return this.altProfilesCache.containsKey(uniqueId) || this.onlineAltProfiles.containsKey(uniqueId);
    }

    private void loadAltProfileResult(Consumer<AltProfile> consumer, UUID uniqueId) {
        if (this.altProfilesCache.containsKey(uniqueId)) {
            try {
                this.altProfilesCache.getAsync(uniqueId).thenAccept(consumer);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                this.altProfilesCache.removeAsync(uniqueId);
            }
        }

        this.loadFromMongo(consumer, uniqueId);
    }

    private void loadFromMongo(Consumer<AltProfile> consumer, UUID uniqueId) {
        this.altProfileCollection.loadAltProfile(uniqueId).subscribe(altProfile -> {
            if (altProfile != null) {
                this.altProfilesCache.putAsync(uniqueId, altProfile);
                consumer.accept(altProfile);
            } else {
                consumer.accept(null);
            }
        });
    }

    public List<ClientAltProfile> getClientIPsByIP(String ip) {
        return altProfileCollection.loadAltProfilesByIp(ip).collectList().block();
    }

    public void saveClientIP(ClientIP clientIP) {
        clientIPCollection.saveClientIP(clientIP).subscribe();
    }

    @Override
    public void handleIpChange(AltProfile profile, String rawIp) {
        ClientAltProfile clientProfile = (ClientAltProfile) profile;

        ClientIP newClientIP = gatherIpInformation(clientProfile.getUniqueId(), rawIp);
        saveClientIP(newClientIP);

        clientProfile.setLastIp(newClientIP);
        if (!clientProfile.containsIp(newClientIP.getIp())) {
            clientProfile.addIp(newClientIP);
        }
        clientProfile.setUnlocked(false);

        List<ClientAltProfile> altProfiles = getClientIPsByIP(newClientIP.getIp());

        for (ClientAltProfile otherAltProfile : altProfiles) {
            if (!otherAltProfile.equals(clientProfile)) {
                linkProfiles(clientProfile, otherAltProfile, newClientIP);
            }
        }

        saveAltProfile(clientProfile);
    }

    private void linkProfiles(ClientAltProfile profile1, ClientAltProfile profile2, ClientIP linkedIP) {
        long currentTime = System.currentTimeMillis();

        linkProfileAsAlt(profile1, profile2.getUniqueId(), linkedIP, currentTime);
        linkProfileAsAlt(profile2, profile1.getUniqueId(), linkedIP, currentTime);
        saveAltProfile(profile2);
    }

    private void linkProfileAsAlt(ClientAltProfile profile, UUID targetId, ClientIP linkedIP, long currentTime) {
        ClientAlt existingAlt = profile.getAlts().stream()
                .map(alt -> (ClientAlt) alt)
                .filter(alt -> alt.getTargetId().equals(targetId))
                .findFirst().orElse(null);

        if (existingAlt != null) {
            existingAlt.setUnlinked(false);
            existingAlt.setUnlinkedBy(null);
            existingAlt.setUnlinkedDate(-1);

            existingAlt.setDate(currentTime);
            existingAlt.setLinkedIp(linkedIP);
        } else {
            ClientAlt newAlt = new ClientAlt(targetId, linkedIP);
            profile.addAlt(newAlt);
        }

        ProfileAltAddPacket packet = new ProfileAltAddPacket(profile.getUniqueId(), targetId);
        clientAPI.getProtocolHandler().sendPacket(packet);
    }

    @Override
    public void unlinkAlt(AltProfile profile, UUID altUniqueId, UUID unlinkedBy) {
        ClientAlt alt = (ClientAlt) profile.getAlts().stream()
                .filter(a -> a.getTargetId().equals(altUniqueId))
                .findFirst()
                .orElse(null);

        if (alt != null) {
            alt.setUnlinked(true);
            alt.setUnlinkedDate(System.currentTimeMillis());
            alt.setUnlinkedBy(unlinkedBy);
            alt.setCount(alt.getCount() + 1);
            profile.setUnlocked(true);

            ProfileAltRemovePacket packet = new ProfileAltRemovePacket(profile.getUniqueId(), altUniqueId);
            clientAPI.getProtocolHandler().sendPacket(packet);

            saveAltProfile(profile);
        }
    }
}
