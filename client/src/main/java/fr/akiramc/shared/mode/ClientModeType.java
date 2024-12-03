package fr.akiramc.shared.mode;

import fr.akiramc.shared.mode.impl.ClientMiniGameMode;
import fr.akiramc.shared.mode.impl.ClientUHCMode;
import fr.akiramc.shared.server.bukkit.impl.mode.ModeServerData;
import fr.akiramc.shared.server.bukkit.impl.mode.game.GameServerData;
import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCServerData;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Getter
@RequiredArgsConstructor
public enum ClientModeType implements ModeType {
    NONE("Aucun", null, null),
    UHC("UHC", ClientUHCMode.class, UHCServerData.class),
    MINI_GAME("Mini Jeu", ClientMiniGameMode.class, GameServerData.class);

    private final String name;
    private final Class<? extends ClientMode> clientModeClass;
    private final Class<? extends ModeServerData> serverDataClass;

    public static ClientModeType fromName(String type) {
        for (ClientModeType modeType : ClientModeType.values()) {
            if (modeType.name.equalsIgnoreCase(type)) {
                return modeType;
            }
        }
        return NONE;
    }

    @SneakyThrows
    public ClientMode createClientMode(String id, String name) {
        try {
            return clientModeClass.getConstructor(String.class, String.class, String.class).newInstance(id, name, this.name);
        } catch (InstantiationException | IllegalAccessException e) {
            e.printStackTrace();
        }
        return null;
    }
}
