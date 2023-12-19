package fr.akiramc.shared.rank;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClientRank implements Rank {
    @SerializedName("_id")
    private String id;

    private String name;

    private String prefix;

    private int weight;

    private boolean unlimitedHosts;

    private boolean moderator;

    private boolean administrator;

    private boolean invisible;

    @Override
    public boolean isSpaceAfterPrefix() {
        return prefix.length() > 2;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientRank that = (ClientRank) o;

        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
