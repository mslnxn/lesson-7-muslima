package lesson7;

public  abstract class Hero implements HavingSuperAbility {
private int health;
private  int demage;
private String superAbilityType;

public Hero(int health, int demage, String superAbilityType) {
    this.health=health;
    this.demage=demage;
    this.superAbilityType=superAbilityType;
}

    public int getHealth() {
        return health;
    }

    public int getDemage() {
        return demage;
    }
    public String getSuperAbilityType(){
    return superAbilityType;
    }
}
