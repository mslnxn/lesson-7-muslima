package lesson7;

public class Magic extends Hero{
    public Magic(int health, int demage, String superAbilityType) {
        super(health,demage,superAbilityType);
    }
    @Override
    public void applySuperAbility(){
        System.out.println(" Harry Potter применил суперспособность : " + getSuperAbilityType());
    }
}
