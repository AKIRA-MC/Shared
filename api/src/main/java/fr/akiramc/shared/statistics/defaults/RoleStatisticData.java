package fr.akiramc.shared.statistics.defaults;

import fr.akiramc.shared.statistics.StatisticData;

import java.util.Collection;

public interface RoleStatisticData extends StatisticData {
    Collection<String> getRoles();

    void addRole(String role);
}
