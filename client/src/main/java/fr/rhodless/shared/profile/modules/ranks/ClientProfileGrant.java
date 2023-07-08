package fr.rhodless.shared.profile.modules.ranks;

import fr.rhodless.shared.profile.modules.rank.ProfileGrant;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClientProfileGrant implements ProfileGrant {
    private String rankId;
    private long duration;
    private long expiration;
    private long executedAt;
    private String issuer;
    private boolean active;
    private String reason;

    public ClientProfileGrant(String rankId, long duration, long expiration, String issuer, boolean active, String reason) {
        this.rankId = rankId;
        this.duration = duration;
        this.expiration = expiration;
        this.executedAt = System.currentTimeMillis();
        this.issuer = issuer;
        this.active = active;
        this.reason = reason;
    }
}
