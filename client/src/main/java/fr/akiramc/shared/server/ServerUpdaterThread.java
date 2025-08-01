package fr.akiramc.shared.server;

import com.google.common.util.concurrent.ListenableScheduledFuture;
import fr.akiramc.shared.protocol.discord.Channel;
import fr.akiramc.shared.protocol.discord.DiscordMessagePacket;
import fr.akiramc.shared.protocol.discord.Field;
import fr.akiramc.shared.server.protocol.update.packet.ServerCreatePacket;
import fr.akiramc.shared.util.TimeUtil;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ServerUpdaterThread {
    private final ClientServerHandler serverHandler;
    private boolean first = true;

    private final ListenableScheduledFuture<?> executorService;

    public ServerUpdaterThread(ClientServerHandler serverHandler) {
        this.serverHandler = serverHandler;

        executorService = serverHandler.getClientAPI().getExecutorService().scheduleAtFixedRate(this::run, 0, 500, TimeUnit.MILLISECONDS);
    }

    public void run() {
        if (serverHandler.getServerUpdater() != null) {
            for (ServerData server : serverHandler.getServers()) {
                if (System.currentTimeMillis() - server.getLastUpdate() > 10 * 1000L) {
                    serverHandler.removeServer(server.getId());
                }
            }
        }

        if (serverHandler.isStopped()) {
            executorService.cancel(false);
            return;
        }

        if (serverHandler.getServerUpdater() != null) {
            ServerData serverData = serverHandler.getServerUpdater().updateServer();
            if (serverHandler.getCurrentFirstServerData() == null) {
                serverHandler.setCurrentFirstServerData(serverData);
            }
            serverHandler.updateServer(serverData);

            if (first) {
                first = false;
                serverHandler.getClientAPI().getProtocolHandler().sendPacket(new ServerCreatePacket((ClientServerData) serverData));
            }
        }
    }
}
