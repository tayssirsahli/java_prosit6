package tn.esprit.gestionzoo.entities;

public class Terrestrial extends Animal{

    protected int nbrLegs;

    public Terrestrial(String name, String family, int age, boolean isMammal, int nbrLegs) {
        super(name, family, age, isMammal);
        this.nbrLegs = nbrLegs;
    }

    @Override
    public String toString() {
        return "Terrestrial{" +
                "nbrLegs=" + nbrLegs +
                ", name='" + name + '\'' +
                ", family='" + family + '\'' +
                ", age=" + age +
                ", isMammal=" + isMammal +
                '}';
    }
}
