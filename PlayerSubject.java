package Observer;

import java.util.ArrayList;
import java.util.List;

public class PlayerSubject implements Subject {

    private final List<Observer> observers = new ArrayList<>();

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String eventType, Object data) {
        for (Observer obs : observers) {
            obs.update(eventType, data);
        }
    }

    public void onBuy(Object item) {
        notifyObservers("BUY", item);
    }

    public void onSell(Object item) {
        notifyObservers("SELL", item);
    }

    public void onDamage(int amount) {
        notifyObservers("DAMAGE", amount);
    }

    public void onLevelUp(int newLevel) {
        notifyObservers("LEVEL_UP", newLevel);
    }
}
