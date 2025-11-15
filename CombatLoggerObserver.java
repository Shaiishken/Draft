package Observer;

public class CombatLoggerObserver implements Observer {

    @Override
    public void update(String eventType, Object data) {
        if (eventType.equals("DAMAGE")) {
            System.out.println("[CombatLogger] Player took " + data + " damage.");
        }
    }
}
