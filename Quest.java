package Builder;

public class Quest {
    private final String description;
    private final Dungeon dungeon;

    public Quest(String desc, Dungeon dungeon) {
        this.description = desc;
        this.dungeon = dungeon;
    }
}
