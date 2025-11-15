package Facade.Items;

import Builder.Dungeon;

public class DungeonFactory {

    public Dungeon createDungeon(String type) {
        Dungeon.Builder builder = new Dungeon.Builder();
        return switch (type.toLowerCase()) {
            case "goblin cave" -> builder
                    .setName("Goblin Cave")
                    .setFloors(3)
                    .setMonsters(25)
                    .setBoss("Goblin King")
                    .setReward("Goblin Crown")
                    .SetEXP(150)
                    .build();
            case "forgotten crypt" -> builder
                    .setName("Forgotten Crypt")
                    .setFloors(5)
                    .setMonsters(40)
                    .setBoss("Lich")
                    .setReward("Ancient Staff")
                    .SetEXP(300)
                    .build();
            case "dragon lair" -> builder
                    .setName("Dragon’s Lair")
                    .setFloors(7)
                    .setMonsters(60)
                    .setBoss("Fire Dragon")
                    .setReward("Dragon Heart")
                    .SetEXP(600)
                    .build();
            default -> throw new IllegalArgumentException("Unknown dungeon: " + type);
        };
    }
}
