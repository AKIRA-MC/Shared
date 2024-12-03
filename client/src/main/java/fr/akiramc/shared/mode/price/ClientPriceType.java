package fr.akiramc.shared.mode.price;

import fr.akiramc.shared.API;
import fr.akiramc.shared.mode.Mode;
import fr.akiramc.shared.profile.Profile;
import fr.akiramc.shared.rank.RankWeight;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;

@Getter
@RequiredArgsConstructor
public enum ClientPriceType implements PriceType {
    NONE("Aucune", null, null),
    COINS("Coins", (profile, mode) -> {
        if (mode.isUnlimitedHost(profile.getUniqueId()) || profile.getRanks().hasPermission(RankWeight.ADMIN) || !mode.getPrice().isEnable()) {
            return null;
        }

        if (profile.getCoins().getCoins() < mode.getPrice().getPrice()) {
            return String.join("\n",
                    "§4┃ §cTu n'as plus de §4coins§c pour créer une partie.",
                    " §8» §fTu peux en obtenir en jouant sur notre serveur."
            );
        }
        return null;
    }, (profile, mode) -> {
        if (mode.isUnlimitedHost(profile.getUniqueId()) || profile.getRanks().hasPermission(RankWeight.ADMIN) || !mode.getPrice().isEnable()) {
            return;
        }

        profile.getCoins().setCoins(Math.max(0, profile.getCoins().getCoins() - mode.getPrice().getPrice()));
        API.getProfileHandler().saveProfile(profile);
    }),
    HOST("Host", (profile, mode) -> {
        if (mode.isUnlimitedHost(profile.getUniqueId()) || profile.getRanks().hasUnlimitedHosts() || profile.getRanks().hasPermission(RankWeight.ADMIN)) {
            return null;
        }

        if (profile.getHosts() < mode.getPrice().getPrice()) {
            return String.join("\n",
                    "§4┃ §cTu n'as plus de ticket §4d'host§c pour créer une partie.",
                    " §8» §fTu peux en obtenir en achetant des tickets sur notre boutique officielle: §bhttps://store.akiramc.fr"
            );
        }
        return null;
    }, (profile, mode) -> {
        if (mode.isUnlimitedHost(profile.getUniqueId()) || profile.getRanks().hasUnlimitedHosts() || profile.getRanks().hasPermission(RankWeight.ADMIN) || !mode.getPrice().isEnable()) {
            return;
        }

        profile.setHosts(Math.max(0, profile.getHosts() - mode.getPrice().getPrice()));
        API.getProfileHandler().saveProfile(profile);
    }),
    AS_HOST("ASHost", (profile, mode) -> {
        if (mode.isUnlimitedHost(profile.getUniqueId()) || profile.getRanks().hasPermission(1000) || !mode.getPrice().isEnable()) {
            return null;
        }

        if (profile.getAsHosts() < mode.getPrice().getPrice()) {
            return String.join("\n",
                    "§4┃ §cTu n'as pas assez de crédits §4All Stars UHC§c pour créer une partie.",
                    " §8» §fTu peux en obtenir en achetant des tickets sur le discord officiel: §bhttps://discord.gg/wdg8rVnXg4"
            );
        }
        return null;
    }, (profile, mode) -> {
        if (mode.isUnlimitedHost(profile.getUniqueId()) || profile.getRanks().hasPermission(1000) || !mode.getPrice().isEnable()) {
            return;
        }

        profile.setAsHosts(Math.max(0, profile.getAsHosts() - mode.getPrice().getPrice()));
        API.getProfileHandler().saveProfile(profile);
    });

    private final String name;
    private final BiFunction<Profile, Mode, String> hasEnoughCredit;
    private final BiConsumer<Profile, Mode> removeCredit;

    public static ClientPriceType fromName(String name) {
        ClientPriceType price = NONE;
        for (ClientPriceType type : values()) {
            if (type.getName().equalsIgnoreCase(name)) {
                price = type;
                break;
            }
        }
        return price;
    }

    @Override
    public String hasEnoughCredit(Profile profile, Mode mode) {
        if (hasEnoughCredit == null) {
            return null;
        }

        return hasEnoughCredit.apply(profile, mode);
    }

    @Override
    public void removeCredit(Profile profile, Mode mode) {
        if (removeCredit == null) {
            return;
        }

        removeCredit.accept(profile, mode);
    }
}
