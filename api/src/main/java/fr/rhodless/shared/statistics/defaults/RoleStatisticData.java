package fr.rhodless.shared.statistics.defaults;

import fr.rhodless.shared.statistics.StatisticData;

import java.util.Collection;

public interface RoleStatisticData extends StatisticData {
    Collection<String> getRoles();

    void addRole(String role);
}
