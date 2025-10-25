package lesson7;

public class Main {
    public static  void main (String[] args) {
    Hero[] heroes= {
      new Warrior(300,40,"ПОВЫШЕННЫЙ УРОН"),
      new Medic(300,10, "ИСЦЕЛЕНИЕ", 50 ),
      new Magic(250,35,"ТЕНЕВАЯ АТАКА")
    };
    for (Hero hero : heroes) {
        hero.applySuperAbility();
        if (hero instanceof  Medic){
            Medic medic = (Medic)  hero;
            medic.increaseExperience();
        }
    }
    }
}
