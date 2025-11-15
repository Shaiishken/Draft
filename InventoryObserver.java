package Observer;

public class InventoryObserver implements Observer {

    @Override
    public void update(String eventType, Object data) {
        switch (eventType) {
            case "BUY":
                System.out.println("[InventoryObserver] Item added: " + data);
                break;
            case "SELL":
                System.out.println("[InventoryObserver] Item removed: " + data);
                break;
        }
    }
}
