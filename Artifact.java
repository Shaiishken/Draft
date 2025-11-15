package Builder;

import Facade.Sellable;

public class Artifact implements Sellable {
    private final String name;
    private final String effect;
    private final int power;
    private final double cooldown;
    private final String rarity;
    private final int value;

    public Artifact(Builder builder) {
        this.name = builder.name;
        this.effect = builder.effect;
        this.power = builder.power;
        this.cooldown = builder.cooldown;
        this.rarity = builder.rarity;
        this.value = builder.value;

    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getValue() {
        return value;
    }

    public static class Builder {
        private String name;
        private String effect;
        private int power;
        private double cooldown;
        private String rarity;
        private int value;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setEffect(String effect) {
            this.effect = effect;
            return this;
        }

        public Builder setPower(int power) {
            this.power = power;
            return this;
        }

        public Builder setCooldown(double cooldown) {
            this.cooldown = cooldown;
            return this;
        }

        public Builder setRarity(String rarity) {
            this.rarity = rarity;
            return this;
        }

        public Builder setValue(int value){
            this.value=value;
            return this;
        }

        public Artifact build() {
            return new Artifact(this);
        }
    }
}
