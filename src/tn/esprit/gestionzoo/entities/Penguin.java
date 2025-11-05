package tn.esprit.gestionzoo.entities;

public class Penguin extends Aquatic{

    protected float swimmingDepth;


    public Penguin(String name, String family, int age, boolean isMammal, String habitat, float swimmingDepth) {
        super(name, family, age, isMammal, habitat);
        this.swimmingDepth = swimmingDepth;
    }

    @Override
    public String toString() {
        return "Penguin{" +
                "swimmingDepth=" + swimmingDepth +
                ", habitat='" + habitat + '\'' +
                ", name='" + name + '\'' +
                ", family='" + family + '\'' +
                ", age=" + age +
                ", isMammal=" + isMammal +
                '}';
    }

    @Override
    public void swim() {
        System.out.println("This Penguin  is swimming.\n");

    }
}
