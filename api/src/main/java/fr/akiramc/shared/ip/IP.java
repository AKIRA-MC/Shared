package fr.akiramc.shared.ip;

import java.util.UUID;

public interface IP {
    UUID getId();

    UUID getOwner();

    String getIp();

    String getIsp();

    String getCountry();

    String getRegion();

    String getCity();

    String getZip();

    long getDate();
}
