package Facade;

import Facade.Sellable;
import java.util.ArrayList;
import java.util.List;

public class Player {

    private int gold;
    private final List<Sellable> inventory = new ArrayList<>();

    public Player(int gold) {
        this.gold = gold;
    }

    public int getGold() {
        return gold;
    }

    public void addGold(int amount) {
        gold += amount;
    }

    public boolean spendGold(int amount) {
        if (gold >= amount) {
            gold -= amount;
            return true;
        }
        return false;
    }

    public void addItem(Sellable item) {
        inventory.add(item);
        System.out.println("Added to inventory: " + item.getName());
    }

    public void removeItem(Sellable item) {
        inventory.remove(item);
        System.out.println("Removed from inventory: " + item.getName());
    }

    public List<Sellable> getInventory() {
        return inventory;
    }

    public void showInventory() {
        System.out.println("=== Inventory ===");
        for (Sellable i : inventory) {
            System.out.println("- " + i.getName() + " (" + i.getValue() + " gold)");
        }
    }
}
