package fr.akiramc.shared.server;

import fr.akiramc.shared.API;
import fr.akiramc.shared.protocol.packets.discord.Channel;
import fr.akiramc.shared.protocol.packets.discord.DiscordMessagePacket;
import fr.akiramc.shared.protocol.packets.discord.Field;
import fr.akiramc.shared.util.TimeUtil;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ServerUpdaterThread extends Thread {
    private final ClientServerHandler serverHandler;
    private boolean first = true;

    public ServerUpdaterThread(ClientServerHandler serverHandler) {
        super("ServerUpdaterThread");
        this.serverHandler = serverHandler;

        this.start();
    }

    // start the thread 3 seconds later
    @Override
    public void run() {
        while (true) {
            if (serverHandler.getServerUpdater() != null) {
                for (ServerData server : serverHandler.getServers()) {
                    if (System.currentTimeMillis() - server.getLastUpdate() > 10 * 1000L) {
                        serverHandler.removeServer(server.getId());
                    }
                }
            }

            if (serverHandler.isStopped()) {
                break;
            }

            if (serverHandler.getServerUpdater() != null) {
                ServerData serverData = serverHandler.getServerUpdater().updateServer();
                serverHandler.updateServer(serverData);

                if (first) {
                    first = false;

                    List<Field> fields = new ArrayList<>();
                    fields.add(new Field("ID", serverData.getId(), true));
                    fields.add(new Field("Date", TimeUtil.formatDate(serverData.getFirstUpdate()), true));
                    fields.add(new Field("Type", serverData.getServerType().getName(), true));
                    fields.add(new Field("Nom", serverData.getName(), true));

                    DiscordMessagePacket packet = new DiscordMessagePacket(
                            Channel.SERVERS,
                            "Nouveau Serveur",
                            "Un nouveau serveur vient de se lancer. Voici les informations sur le serveur.",
                            "",
                            fields,
                            Color.GREEN
                    );
                    API.getProtocolHandler().sendPacket(packet);
                }
            }
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
