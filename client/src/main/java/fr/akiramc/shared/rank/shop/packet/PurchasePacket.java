package fr.akiramc.shared.rank.shop.packet;

import fr.akiramc.shared.protocol.Packet;
import fr.akiramc.shared.rank.shop.ShopItem;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class PurchasePacket implements Packet {
    private final UUID profileId;
    private final ShopItem shopItem;
}
