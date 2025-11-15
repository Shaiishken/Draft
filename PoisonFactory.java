package Facade.Items;

import Builder.Poison;

public class PoisonFactory {

    public Poison createPoison(String type) {
        Poison.Builder builder = new Poison.Builder();

        return switch (type.toLowerCase()) {
            case "neurotoxin" -> builder
                    .setName("Neurotoxin")
                    .setDamage(10)
                    .setDuration(6)
                    .setRarity("Rare")
                    .setArmorDamage(5)
                    .setValue(10)
                    .setEffectType("Slows movement by 30% and reduces accuracy for 6 seconds.")
                    .build();
            case "acid" -> builder
                    .setName("Acid Poison")
                    .setDamage(5)
                    .setDuration(10)
                    .setArmorDamage(2)
                    .setRarity("Common")
                    .setValue(10)
                    .setEffectType("Targets suffer 5 acid damage per second and lose 2 armor for 10 seconds.")
                    .build();
            case "paralytic" -> builder
                    .setName("Paralytic Toxin")
                    .setDamage(4)
                    .setDuration(5)
                    .setArmorDamage(0)
                    .setRarity("Rare")
                    .setValue(15)
                    .setEffectType("Paralyzes the target for 1 second and applies 4 DPS poison for 5 seconds.")
                    .build();
            case "bile" -> builder
                    .setName("Corrosive Bile")
                    .setDamage(4)
                    .setDuration(5)
                    .setArmorDamage(8)
                    .setRarity("Rare")
                    .setValue(20)
                    .setEffectType("Highly corrosive fluid that melts armor rapidly, reducing defense by 8.")
                    .build();
            default -> throw new IllegalArgumentException("Unknown poison: " + type);
        };
    }
}
