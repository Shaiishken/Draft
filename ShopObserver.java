package Observer;

public class ShopObserver implements Observer {

    @Override
    public void update(String eventType, Object data) {
        if (eventType.equals("SELL")) {
            System.out.println("[ShopObserver] Player sold item: " + data);
        }
    }
}
