package Facade;

import Facade.Items.*;



public class Shop {

    private final WeaponFactory weaponFactory = new WeaponFactory();
    private final ArmorFactory armorFactory = new ArmorFactory();
    private final PoisonFactory poisonFactory = new PoisonFactory();
    private final ArtifactFactory artifactFactory = new ArtifactFactory();


    public Sellable buy(Player player, String type) {

        Sellable item = createItem(type);

        if (item == null) {
            System.out.println("Item type unknown: " + type);
            return null;
        }

        if (player.spendGold(item.getValue())) {
            player.addItem(item);
            System.out.println("Player BUY: " + item.getName() +
                    " for " + item.getValue() + " gold");
            return item;
        } else {
            System.out.println("Not enough gold!");
            return null;
        }
    }

    private Sellable createItem(String type) {
        return switch (type.toLowerCase()) {
            case "sword", "spear", "staff", "bow", "shuriken" -> weaponFactory.createWeapon(type);
            case "nightingale", "shadowleaf", "windrunner", "titansteel", "dragonscale", "ironclad", "rangerset",
                 "stormforge", "obsidian" -> armorFactory.createArmor(type);
            case "acid", "bile", "neurotoxic", "paralytic" -> poisonFactory.createPoison(type);
            case "ring of strength", "amulet of speed", "crystal of focus", "shieldstone of protection" ->
                    artifactFactory.createArtifact(type);
            default -> null;
        };
    }


    public void sell(Player player, Sellable item) {
        int shopBuyPrice = item.getValue() / 2;

        player.addGold(shopBuyPrice);
        player.removeItem(item);

        System.out.println("Player SOLD " + item.getName() +
                " for " + shopBuyPrice + " gold.");
    }
}
