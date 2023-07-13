package fr.rhodless.shared.server;

import fr.rhodless.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class ClientServerData implements ServerData {
    protected String id;
    protected String name;
    protected ServerType serverType;
    protected int port;
    protected int onlinePlayers;
    protected int maxPlayers;
    protected long lastUpdate;
    protected long firstUpdate;
}
