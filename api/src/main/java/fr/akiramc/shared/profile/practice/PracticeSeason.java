package fr.akiramc.shared.profile.practice;

import lombok.Getter;

import java.util.List;

@Getter
public enum PracticeSeason {
    ONE(1, "I", List.of(
            "UHC",
            "BuildUHC",
            "CaveUHC",
            "HG-Simulator",
            "NoDebuff",
            "SkyWars",
            "Random"
    ), List.of(
            "SkyWars",
            "Random"
    ), 1755705600000L,  	1759939200000L);

    private final int id;
    private final String name;
    private final List<String> ladders;
    private final List<String> unrankedLadders;

    private final long startDate;
    private final long endDate;

    PracticeSeason(int id, String name, List<String> ladders, List<String> unrankedLadders, long startDate, long endDate) {
        this.id = id;
        this.name = name;
        this.ladders = ladders;
        this.unrankedLadders = unrankedLadders;
        this.startDate = startDate;
        this.endDate = endDate;
    }
}
