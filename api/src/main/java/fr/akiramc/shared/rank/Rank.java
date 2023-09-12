package fr.akiramc.shared.rank;

public interface Rank {
    String getId();

    String getName();

    void setName(String name);

    String getPrefix();

    void setPrefix(String prefix);

    int getWeight();

    void setWeight(int weight);

    boolean isUnlimitedHosts();

    void setUnlimitedHosts(boolean unlimitedHosts);

    boolean isModerator();

    void setModerator(boolean moderator);

    boolean isAdministrator();

    void setAdministrator(boolean administrator);

    boolean isInvisible();

    void setInvisible(boolean invisible);

    boolean isSpaceAfterPrefix();
}
