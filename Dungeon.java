package Builder;

public class Dungeon {
    private final String name;
    private final int floors;
    private final int monsters;
    private final String boss;
    private final String reward;
    private final int exp;


    public Dungeon(Builder builder){
        this.name = builder.name;
        this.floors = builder.floors;
        this.monsters = builder.monsters;
        this.boss = builder.boss;
        this.reward = builder.reward;
        this.exp = builder.exp;
    }



    public static class Builder{
        private String name;
        private int floors;
        private  int monsters;
        private  String boss;
        private String reward;
        private int exp;


        public Builder setName(String name){
            this.name = name;
            return this;
        }

        public Builder setFloors(int floors){
            this.floors = floors;
            return this;
        }

        public Builder setMonsters(int monsters) {
            this.monsters = monsters;
            return this;
        }

        public Builder setBoss(String boss){
            this.boss = boss;
            return this;
        }

        public Builder setReward(String reward){
            this.reward= reward;
            return this;
        }
        public Builder SetEXP(int exp){
            this.exp= exp;
            return this;
        }
        public Dungeon build(){
            return new Dungeon(this);
        }

    }
}
