package tn.esprit.gestionzoo.entities;

public class Dolphin extends Aquatic{


    protected float swimmingSpeed;

    public Dolphin(String name, String family, int age, boolean isMammal, String habitat, float swimmingSpeed) {
        super(name, family, age, isMammal, habitat);
        this.swimmingSpeed = swimmingSpeed;
    }


    @Override
    public String toString() {
        return "Dolphin{" +
                "swimmingSpeed=" + swimmingSpeed +
                ", habitat='" + habitat + '\'' +
                ", name='" + name + '\'' +
                ", family='" + family + '\'' +
                ", age=" + age +
                ", isMammal=" + isMammal +
                '}';
    }

    @Override
    public void swim() {
        System.out.println("This dolphin animal is swimming.\n");
    }
}
