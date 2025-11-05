package tn.esprit.gestionzoo.entities;

import java.util.Arrays;

public class Zoo {

    private String name;
    private String city;
    private static final int NBR_CAGES = 25;
    private int nbAnimals = 0;
    private Animal[] animals = new Animal[NBR_CAGES];

    private Aquatic[] aquaticAnimals = new Aquatic[10];
    private int nbAq=0;
    public Zoo(String name, String city) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("tn.esprit.gestionzoo.entities.Zoo name cannot be empty!");
        }
        this.name = name;
        this.city = city;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("tn.esprit.gestionzoo.entities.Zoo name cannot be empty!");
            return;
        }
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getNbAnimals() {
        return nbAnimals;
    }

    public static int getNbrCages() {
        return NBR_CAGES;
    }


    public void displayZoo() {
        System.out.println("tn.esprit.gestionzoo.entities.Zoo { " +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", number of cages=" + NBR_CAGES +
                ", number of animals=" + nbAnimals +
                " }");
    }

    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.Zoo{" +
                "animals=" + Arrays.toString(animals) +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", number of cages=" + NBR_CAGES +
                '}';
    }

    public boolean addAnimal(Animal animal) {
        if (animal == null) {
            System.out.println("Invalid animal!");
            return false;
        }

        if (animal.getAge() < 0) {
            System.out.println("tn.esprit.gestionzoo.entities.Animal age must be positive!");
            return false;
        } else if (animal.getName() == null || animal.getName().isEmpty()) {
            System.out.println("tn.esprit.gestionzoo.entities.Animal name cannot be empty!");
            return false;
        } else if (isZooFull()) {
            System.out.println("tn.esprit.gestionzoo.entities.Zoo is full!");
            return false;
        } else if (searchAnimal(animal) != -1) {
            System.out.println("tn.esprit.gestionzoo.entities.Animal already exists in the zoo!");
            return false;
        }

        animals[nbAnimals] = animal;
        nbAnimals++;
        return true;
    }

    public void showAnimals() {
        System.out.println("Animals in the zoo: {");
        for (int i = 0; i < nbAnimals; i++) {
            if (animals[i] != null) {
                System.out.println("  - " + animals[i]);
            }
        }
        System.out.println("}");
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < nbAnimals; i++) {
            if (animals[i] != null && animal.getName().equals(animals[i].getName())) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index != -1) {
            animals[index] = null;
            for (int i = index; i < nbAnimals - 1; i++) {
                animals[i] = animals[i + 1];
            }
            animals[nbAnimals - 1] = null;
            nbAnimals--;
            return true;
        }
        return false;
    }

    public boolean isZooFull() {
        return nbAnimals >= NBR_CAGES;
    }

    public Zoo compareZoo(Zoo z1, Zoo z2) {
        if (z1.nbAnimals > z2.nbAnimals) {
            return z1;
        } else if (z2.nbAnimals > z1.nbAnimals) {
            return z2;
        } else {
            return null;
        }
    }


    public void addAquaticAnimal(Aquatic a) {
        if (nbAq < aquaticAnimals.length) {
            aquaticAnimals[nbAq] = a;
            nbAq++;
            System.out.println(a.getName() + " ajouté au zoo !");
        } else {
            System.out.println("Le zoo est plein !");
        }
    }

    public void showAquaticAnimals() {
        for (int i = 0; i < nbAq ; i++) {
            aquaticAnimals[i].swim();
        }
    }
    public float maxPenguinSwimmingDepth(){
        float s =0;
        for (int i = 0; i < nbAq; i++) {
            if (aquaticAnimals[i] != null) {
                if (aquaticAnimals[i] instanceof Penguin p) {
                    s+=p.swimmingDepth;
                }
            }
        }
        return s;

    }


    public void displayNumberOfAquaticByType(){
        int nbP = 0;
        int nbd = 0;
        for (int i = 0; i < nbAq; i++) {
            Aquatic a = aquaticAnimals[i];

            if (a != null) {
                if (a instanceof Penguin ) {
                    nbP++;
                }else if (a instanceof Dolphin ){
                    nbd++;
                }
            }
        }
        System.out.println("le nombre des dauphins dans un zoo est : "+nbd +"\nle nombre des pingouins dans un zoo est :  " + nbP);
    }


}
