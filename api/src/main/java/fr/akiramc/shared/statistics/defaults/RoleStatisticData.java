package fr.akiramc.shared.statistics.defaults;

import fr.akiramc.shared.statistics.StatisticData;

import java.io.DataOutput;
import java.util.Collection;

public interface RoleStatisticData extends StatisticData {
    Collection<RoleInfo> getRoles();

    void addRole(RoleInfo role);

    class RoleInfo {
        private String campName;
        private String roleName;

        public RoleInfo() {
        }

        public RoleInfo(String campName, String roleName) {
            this.campName = campName;
            this.roleName = roleName;
        }

        public String getCampName() {
            return campName;
        }

        public String getRoleName() {
            return roleName;
        }

        public void setCampName(String campName) {
            this.campName = campName;
        }

        public void setRoleName(String roleName) {
            this.roleName = roleName;
        }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof RoleInfo roleInfo)) {
                return false;
            }

            return roleInfo.getRoleName().equals(this.roleName);
        }
    }
}
