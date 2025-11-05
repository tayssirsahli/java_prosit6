package tn.esprit.gestionzoo.entities;

public class Animal {
    protected String name;
    protected String family;
    protected int age;
    protected boolean isMammal;

    public Animal(String name, String family, int age, boolean isMammal) {
        if (age < 0) {
            throw new IllegalArgumentException("tn.esprit.gestionzoo.entities.Animal age must be positive!");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("tn.esprit.gestionzoo.entities.Animal name cannot be empty!");
        }
        this.name = name;
        this.family = family;
        this.age = age;
        this.isMammal = isMammal;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("tn.esprit.gestionzoo.entities.Animal name cannot be empty!");
            return;
        }
        this.name = name;
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("tn.esprit.gestionzoo.entities.Animal age must be positive!");
            return;
        }
        this.age = age;
    }

    public boolean isMammal() {
        return isMammal;
    }

    public void setMammal(boolean mammal) {
        isMammal = mammal;
    }

    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.Animal{name='" + name + '\'' +
                ", family='" + family + '\'' +
                ", age=" + age +
                ", isMammal=" + isMammal +
                '}';
    }
}
