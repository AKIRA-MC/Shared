package fr.akiramc.shared.mode.impl.uhc;

public enum WorldType {
    ROOFED("roofed", "world", 0, 2000/*, worldConfig -> {
        worldConfig.spawnRadius = 300;
        worldConfig.spawnBiome = BiomeBase.FOREST;
        worldConfig.removeSpawnRivers = true;

        worldConfig.spawnRadius2 = 500;
        worldConfig.spawnBiome2 = BiomeBase.PLAINS;
        worldConfig.removeSpawnRivers2 = true;
    }*/),
    PLAINS("plains", "world", 0, 2000/*, worldConfig -> {
        worldConfig.spawnRadius = 100;
        worldConfig.spawnBiome = BiomeBase.PLAINS;
        worldConfig.removeSpawnRivers = true;

        worldConfig.spawnRadius2 = 300;
        worldConfig.spawnBiome2 = BiomeBase.FOREST;
        worldConfig.removeSpawnRivers2 = true;
    }*/),
    NETHER("nether", "world_nether", 1, 500 /*, worldConfig -> {}*/);

    private final String identifier;
    private final int worldId;
    private final String worldName;
    private final int size;

    WorldType(String identifier, String worldName, int worldId, int size) {
        this.worldName = worldName;
        this.identifier = identifier;
        this.worldId = worldId;
        this.size = size;
    }

    public String getWorldName() {
        return worldName;
    }

    public String getIdentifier() {
        return identifier;
    }

    public int getWorldId() {
        return worldId;
    }

    public int getSize() {
        return size;
    }

    public static WorldType getWorldType(String identifier) {
        for (WorldType worldType : values()) {
            if (worldType.getIdentifier().equalsIgnoreCase(identifier)) {
                return worldType;
            }
        }
        return null;
    }
}
