package Builder;

import Facade.Sellable;

public class Poison implements Sellable {
    private final String name;
    private final int damage;
    private final double duration;
    private final String effectType;
    private final String rarity;
    private final int armorDamage;
    private final int value;

    public Poison(Builder builder) {
        this.name = builder.name;
        this.damage = builder.damage;
        this.duration = builder.duration;
        this.effectType = builder.effectType;
        this.rarity = builder.rarity;
        this.armorDamage = builder.damage;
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
        private int damage;
        private double duration;
        private String effectType;
        private String rarity;
        private int armorDamage;
        private int value;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setDamage(int damage) {
            this.damage = damage;
            return this;
        }

        public Builder setDuration(double duration) {
            this.duration = duration;
            return this;
        }


        public Builder setEffectType(String effectType) {
            this.effectType = effectType;
            return this;
        }

        public Builder setRarity(String rarity) {
            this.rarity = rarity;
            return this;
        }

        public Builder setArmorDamage(int armorDamage){
            this.armorDamage=armorDamage;
            return this;
        }

        public Builder setValue(int value){
            this.value=value;
            return this;
        }


        public Poison build() {
            return new Poison(this);
        }
    }
}
