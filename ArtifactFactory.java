package Facade.Items;

import Builder.Artifact;

public class ArtifactFactory {

    public Artifact createArtifact(String type) {
        Artifact.Builder builder = new Artifact.Builder();

        return switch (type.toLowerCase()) {
            case "ring of strength" -> builder
                    .setName("Ring of Strength")
                    .setRarity("Epic")
                    .setPower(30)
                    .setEffect("slightly increase the wearer's strength.")
                    .setCooldown(60.0)
                    .setValue(40)
                    .build();
            case "amulet of speed" ->builder
                    .setName("Amulet of Speed")
                    .setRarity("Rare")
                    .setPower(15)
                    .setEffect("slightly increase the wearer's speed")
                    .setCooldown(30.0)
                    .setValue(15)
                    .build();
            case "crystal of focus" -> builder
                    .setName("Crystal of Focus")
                    .setRarity("Uncommon")
                    .setPower(10)
                    .setEffect("slightly increase the wearer's focus")
                    .setCooldown(60.0)
                    .setValue(10)
                    .build();
            case "shieldstone of protection" -> builder
                    .setName("Shieldstone of Protection")
                    .setRarity("Common")
                    .setPower(12)
                    .setEffect("strengthens the wearer's armor and reduces incoming damage.")
                    .setCooldown(40.0)
                    .setValue(30)
                    .build();
            default -> throw new IllegalArgumentException("Unknown artifact: " + type);
        };
    }
}