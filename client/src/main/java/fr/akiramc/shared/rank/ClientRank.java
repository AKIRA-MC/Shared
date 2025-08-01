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
    public String getPrefix() {
        if (weight >= RankWeight.VIP && weight <= RankWeight.CUSTOM) {
            String withoutTwoLastChars = prefix.length() > 2 ? prefix.substring(0, prefix.length() - 2) : prefix;
            String lastTwoChars = prefix.length() > 2 ? prefix.substring(prefix.length() - 2) : "";

            char character = weight == RankWeight.VIP ? '✩' : weight == RankWeight.VIP_PLUS ? '✫' : '✰';

            return withoutTwoLastChars + " §e" + character + lastTwoChars;
        }

        return prefix;
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
