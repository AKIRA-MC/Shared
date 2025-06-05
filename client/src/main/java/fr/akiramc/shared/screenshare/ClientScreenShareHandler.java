package fr.akiramc.shared.screenshare;

import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.protocol.ProtocolHandler;
import fr.akiramc.shared.screenshare.protocol.*;
import lombok.Getter;

import java.util.*;

@Getter
public class ClientScreenShareHandler implements ScreenShareHandler {
    private final ClientAPI clientAPI;
    private final ScreenShareCollection collection;

    private final Map<UUID, ClientScreenShare> screenSharesMap = new HashMap<>();

    public ClientScreenShareHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;
        this.collection = new ScreenShareCollection(clientAPI.getMongoHandler());

        ProtocolHandler protocolHandler = clientAPI.getProtocolHandler();

        ScreenShareListener screenShareListener = new ScreenShareListener(this);

        protocolHandler.registerAdapter(ScreenShareAddPacket.class, screenShareListener);
        protocolHandler.registerAdapter(ScreenShareRemovePacket.class, screenShareListener);

        this.loadScreenShares();
    }

    private void loadScreenShares() {
        screenSharesMap.clear();

        collection.findScreenShares().subscribe(screenShare -> this.screenSharesMap.put(screenShare.getPlayer(), screenShare));
    }

    @Override
    public void addScreenShare(UUID player, UUID from) {
        ClientScreenShare screenShare = new ClientScreenShare(player, from, System.currentTimeMillis(), ScreenSharePriority.NORMAL, null);
        collection.saveScreenShare(screenShare).subscribe();
        this.screenSharesMap.put(player, screenShare);

        API.getProtocolHandler().sendPacket(new ScreenShareAddPacket(screenShare));
    }

    @Override
    public void saveScreenShare(ScreenShare screenShare) {
        collection.saveScreenShare(screenShare).subscribe();
        this.screenSharesMap.put(screenShare.getPlayer(), (ClientScreenShare) screenShare);

        API.getProtocolHandler().sendPacket(new ScreenShareAddPacket((ClientScreenShare) screenShare));
    }

    @Override
    public void removeScreenShare(ScreenShare screenShare) {
        this.screenSharesMap.remove(screenShare.getPlayer());
        collection.deleteScreenShare(screenShare).subscribe();

        API.getProtocolHandler().sendPacket(new ScreenShareRemovePacket((ClientScreenShare) screenShare));
    }

    @Override
    public Collection<ScreenShare> getScreenShares() {
        return Collections.unmodifiableCollection(screenSharesMap.values());
    }

    @Override
    public ScreenShare getScreenShare(UUID player) {
        return this.screenSharesMap.get(player);
    }
}
