package fr.rhodless.shared.server;

public class ServerUpdaterThread extends Thread {
    private final ClientServerHandler serverHandler;

    public ServerUpdaterThread(ClientServerHandler serverHandler) {
        super("ServerUpdaterThread");
        this.serverHandler = serverHandler;

        this.start();
    }

    // start the thread 3 seconds later
    @Override
    public void run() {
        try {
            Thread.sleep(3 * 1000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (serverHandler.getServerUpdater() != null) {
            for (ServerData server : serverHandler.getServers()) {
                if (System.currentTimeMillis() - server.getLastUpdate() > 10 * 1000L) {
                    serverHandler.removeServer(server.getId());
                }
            }
        }

        while (true) {
            try {
                if (serverHandler.getServerUpdater() != null) {
                    serverHandler.updateServer(serverHandler.getServerUpdater().updateServer());
                }

                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
