package fr.akiramc.shared.profile.modules.quest;

public class QuestObjective {

    private final String name;
    private final String description;

    public QuestObjective(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    String getDescription() {
        return description;
    }
}
