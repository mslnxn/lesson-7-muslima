package lesson7;

public class Warrior extends Hero {
    public Warrior (int health, int demage, String superAbilityType) {
        super(health, demage, superAbilityType);
    }
    @Override
    public void applySuperAbility(){
        System.out.println(" Warrior применил суперспособность: " + getSuperAbilityType());
    }
}
