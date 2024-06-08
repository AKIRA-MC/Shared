package fr.akiramc.shared.statistics.defaults;

import fr.akiramc.shared.statistics.StatisticData;

import java.util.Collection;

/**
 * Represents the role statistic data for a player.
 */
public interface RoleStatisticData extends StatisticData {
    /**
     * This method returns an unmodifiable collection of the roles of the player.
     * Use {@link #addRole(RoleInfo)} to add a role.
     *
     * @return The total roles of the player
     */
    Collection<RoleInfo> getRoles();

    /**
     * Adds a role to the role statistic data
     *
     * @param role The role to add
     */
    void addRole(RoleInfo role);

    class RoleInfo {
        private String campName;
        private String roleName;

        /**
         * Default constructor (mostly used for deserialization)
         */
        public RoleInfo() {
        }

        /**
         * @param campName The camp name
         * @param roleName The role name
         */
        public RoleInfo(String campName, String roleName) {
            this.campName = campName;
            this.roleName = roleName;
        }

        /**
         * Returns the camp name
         *
         * @return The camp name
         */
        public String getCampName() {
            return campName;
        }

        /**
         * Sets the camp name
         *
         * @param campName The camp name
         */
        public void setCampName(String campName) {
            this.campName = campName;
        }

        /**
         * Returns the role name
         *
         * @return The role name
         */
        public String getRoleName() {
            return roleName;
        }

        /**
         * Sets the role name
         *
         * @param roleName The role name
         */
        public void setRoleName(String roleName) {
            this.roleName = roleName;
        }

        /**
         * Returns the hash code of the object
         *
         * @param obj The object to compare
         * @return If the object is equal to this object
         */
        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof RoleInfo roleInfo)) {
                return false;
            }

            return roleInfo.getRoleName().equals(this.roleName);
        }
    }
}
