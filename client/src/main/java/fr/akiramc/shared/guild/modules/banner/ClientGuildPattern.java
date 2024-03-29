package fr.akiramc.shared.guild.modules.banner;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ClientGuildPattern implements GuildPattern {
    private byte dyeData;
    private String pattern;
}
