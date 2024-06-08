package fr.akiramc.shared.server.bukkit.impl.uhc;

import fr.akiramc.shared.API;
import fr.akiramc.shared.profile.Profile;
import fr.akiramc.shared.rank.RankWeight;

/**
 * The different UHC game modes.
 */
public enum UHCGameMode {
    /**
     * Represents the Jujutsu Kaisen UHC game mode.
     */
    JJK("JJK UHC", "Jujutsu Kaisen", "JJK"),
    /**
     * Represents the Loup-Garou UHC game mode.
     */
    LG("LG UHC", "Loup Garou", "LG"),
    /**
     * Represents the Wano UHC game mode.
     */
    WANO("Wano", "Wano", "Wano"),
    /**
     * Represents the All Stars UHC game mode.
     */
    ALL_STARS("All Stars UHC", "AllStars", "AllStars", true, new UHCCustomCurrency() {
        @Override
        public String hasEnoughCredit(Profile profile) {
            if (profile.getRanks().hasPermission(RankWeight.RESP)) {
                return null;
            }

            if (profile.getAsHosts() < 1) {
                return String.join("\n",
                        "§4┃ §cVous n'avez pas assez de crédits §4All Stars UHC§c pour créer une partie.",
                        " §8» §fVous pouvez acheter des crédits sur notre boutique officielle: §bhttps://store.akiramc.fr"
                );
            }
            return null;
        }

        @Override
        public void removeCredit(Profile profile) {
            if (profile.getRanks().hasPermission(RankWeight.RESP)) {
                return;
            }

            profile.setAsHosts(profile.getAsHosts() - 1);
            API.getProfileHandler().saveProfile(profile);
        }
    });

    private final String quickName;
    private final String customName;
    private final String serviceName;
    private final UHCCustomCurrency customHostCurrency;
    private final boolean onlyPrivate;

    /**
     * @param quickName   The quick name of the game mode.
     * @param customName  The custom name of the game mode.
     * @param serviceName The service name of the game mode.
     */
    UHCGameMode(String quickName, String customName, String serviceName) {
        this.quickName = quickName;
        this.customName = customName;
        this.serviceName = serviceName;
        onlyPrivate = false;
        this.customHostCurrency = new UHCCustomCurrency() {
            @Override
            public String hasEnoughCredit(Profile profile) {
                if (!profile.getRanks().hasPermission(RankWeight.VIP)) {
                    return String.join("\n",
                            "§4┃ §cVotre grade ne vous permet de pas de créer une partie.",
                            " §8» §fVous pouvez acheter un grade sur notre boutique officielle: §bhttps://store.akiramc.fr"
                    );
                }

                if (profile.getHosts() < 1 && !profile.getRanks().hasUnlimitedHosts()) {
                    return String.join("\n",
                            "§4┃ §cVous n'avez plus d'hosts disponibles.",
                            " §8» §fVous pouvez en obtenir en achetant des tickets sur notre boutique officielle: §bhttps://store.akiramc.fr"
                    );
                }
                return null;
            }

            @Override
            public void removeCredit(Profile profile) {
                if (profile.getRanks().hasUnlimitedHosts()) {
                    return;
                }

                profile.setHosts(profile.getHosts() - 1);
                API.getProfileHandler().saveProfile(profile);
            }
        };
    }

    /**
     * @param quickName          The quick name of the game mode.
     * @param customName         The custom name of the game mode.
     * @param serviceName        The service name of the game mode.
     * @param onlyPrivate        If the game mode is only available for private games.
     * @param customHostCurrency The custom host currency of the game mode.
     */
    UHCGameMode(String quickName, String customName, String serviceName, boolean onlyPrivate, UHCCustomCurrency customHostCurrency) {
        this.quickName = quickName;
        this.customName = customName;
        this.serviceName = serviceName;
        this.onlyPrivate = onlyPrivate;
        this.customHostCurrency = customHostCurrency;
    }

    /**
     * Returns the quick name of the game mode.
     *
     * @return The quick name of the game mode.
     */
    public String getQuickName() {
        return quickName;
    }

    /**
     * Returns the custom name of the game mode.
     *
     * @return The custom name of the game mode.
     */
    public String getCustomName() {
        return customName;
    }

    /**
     * Returns the service name of the game mode.
     *
     * @return The service name of the game mode.
     */
    public String getServiceName() {
        return serviceName;
    }

    /**
     * Returns if the game mode is only available for private games.
     *
     * @return If the game mode is only available for private games.
     */
    public boolean isOnlyPrivate() {
        return onlyPrivate;
    }

    /**
     * Returns the custom host currency of the game mode.
     *
     * @return The custom host currency of the game mode.
     */
    public UHCCustomCurrency getCustomHostCurrency() {
        return customHostCurrency;
    }
}
