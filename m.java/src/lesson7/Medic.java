package lesson7;

public class Medic extends Hero {
    private int healPoints;

    public  Medic(int health, int demage, String superAbilityType, int healPoints){
        super(health,demage,superAbilityType);
        this.healPoints=healPoints;
    }

    public int getHealPoints() {
        return healPoints;
    }
    public void increaseExperience() {

        healPoints+= healPoints * 0.1;
        System.out.println(" Опыт лечения медика увеличен.  Жизнь: " + healPoints);
    }

    @Override
    public void applySuperAbility(){
        System.out.println(" Dr.Meddie применил суперспособноть " + getSuperAbilityType());
    }
}
