package fr.rhodless.shared.rank;

public interface Rank {
    String getId();

    String getName();

    String getPrefix();

    void setPrefix(String prefix);

    void setName(String name);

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
