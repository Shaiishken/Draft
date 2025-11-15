package Observer;

import Builder.Dungeon;

public class DungeonObserver implements Observer{

    public void update(String eventType, Object data) {
        if (eventType.equals("ENTER_DUNGEON")) {
            Dungeon d = (Dungeon) data;
            System.out.println("[DungeonLogger] Player entered: " + d.getName());
        }
    }

}
