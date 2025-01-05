package fr.akiramc.shared.match.profile;

import com.hazelcast.nio.serialization.DataSerializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public abstract class ClientMatchProfile implements MatchProfile, DataSerializable {
    protected UUID uniqueId;
}
