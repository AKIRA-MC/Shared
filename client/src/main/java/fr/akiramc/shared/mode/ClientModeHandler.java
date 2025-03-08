package fr.akiramc.shared.mode;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.mode.protocol.ModeRemovePacket;
import fr.akiramc.shared.mode.protocol.ModeUpdatePacket;
import lombok.Getter;

import java.util.*;

public class ClientModeHandler implements ModeHandler {
    private final ClientAPI clientAPI;

    @Getter
    private final Map<String, ClientMode> modeMap;

    public ClientModeHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;
        this.modeMap = new HashMap<>();

        clientAPI.getProtocolHandler().registerAdapter(ModeUpdatePacket.class, null);
        clientAPI.getProtocolHandler().registerAdapter(ModeRemovePacket.class, null);

        List<ClientMode> modes = this.clientAPI.getMongoHandler().getModeCollection().loadModes().collectList().block();
        if (modes == null) {
            clientAPI.getLogger().severe("===============================================");
            clientAPI.getLogger().severe("ALERT - ALERT - ALERT - ALERT - ALERT - ALERT");
            clientAPI.getLogger().severe("Failed to load modes from database");
            clientAPI.getLogger().severe("ALERT - ALERT - ALERT - ALERT - ALERT - ALERT");
            clientAPI.getLogger().severe("===============================================");
            return;
        }

        for (ClientMode mode : modes) {
            modeMap.put(mode.getId().toLowerCase(), mode);
        }
    }

    @Override
    public Collection<Mode> getModes() {
        return Collections.unmodifiableCollection(modeMap.values());
    }

    @Override
    public <T extends Mode> T getMode(String id) {
        return (T) this.modeMap.get(id);
    }

    @Override
    public void addMode(Mode mode) {
        modeMap.put(mode.getId().toLowerCase(), (ClientMode) mode);

        clientAPI.getMongoHandler().getModeCollection().saveMode(mode).doOnError(Throwable::printStackTrace).subscribe((updateResult) -> {
            System.out.println("Mode added: " + mode.getId());
            System.out.println("ModifiedCount: " + updateResult.getModifiedCount());
            System.out.println("MatchedCount: " + updateResult.getMatchedCount());
            System.out.println("UpsertedId: " + updateResult.getUpsertedId());
        });
        clientAPI.getProtocolHandler().sendPacket(new ModeUpdatePacket((ClientMode) mode));
    }

    @Override
    public void updateMode(Mode mode) {
        modeMap.put(mode.getId().toLowerCase(), (ClientMode) mode);

        clientAPI.getMongoHandler().getModeCollection().saveMode(mode).doOnError(Throwable::printStackTrace).subscribe();
        clientAPI.getProtocolHandler().sendPacket(new ModeUpdatePacket((ClientMode) mode));
    }

    @Override
    public void removeMode(Mode mode) {
        modeMap.remove(mode.getId().toLowerCase());

        clientAPI.getMongoHandler().getModeCollection().deleteMode(mode.getId()).doOnError(Throwable::printStackTrace).subscribe();
        clientAPI.getProtocolHandler().sendPacket(new ModeRemovePacket((ClientMode) mode));
    }

    @Override
    public void refreshModes() {
        modeMap.clear();

        clientAPI.getMongoHandler().getModeCollection().loadModes().doOnError(Throwable::printStackTrace).subscribe(mode -> {
            modeMap.put(mode.getId().toLowerCase(), mode);
            clientAPI.getProtocolHandler().sendPacket(new ModeUpdatePacket(mode));
        });
    }
}
