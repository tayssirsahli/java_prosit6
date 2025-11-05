package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== 🦁 Welcome to the tn.esprit.gestionzoo.entities.Zoo Management System =====");

        System.out.println("\n--- Creating animals ---");

        Animal lion = new Animal("Lion", "Felidae", 10, true);
        Animal cat = new Animal("Cat", "Felidae", 2, true);
        Animal eagle = new Animal("Eagle", "Birds", 5, false);
        Animal invalidAnimal = new Animal("Dog", "Canidae", 3, true);


        System.out.println("\n--- Creating zoos ---");
        Zoo zoo1 = new Zoo("Safari Park", "New York");
        Zoo zoo2 = new Zoo("Wild World", "Los Angeles");


        System.out.println("\n--- Adding animals to tn.esprit.gestionzoo.entities.Zoo 1 ---");
        zoo1.addAnimal(lion);
        zoo1.addAnimal(cat);
        zoo1.addAnimal(eagle);
        zoo1.addAnimal(lion); // duplicate (should print warning)
        zoo1.addAnimal(invalidAnimal);

        System.out.println("\nDetails of tn.esprit.gestionzoo.entities.Zoo 1:");
        zoo1.displayZoo();
        zoo1.showAnimals();


        System.out.println("\n--- Searching for animals ---");
        int searchIndex = zoo1.searchAnimal(lion);
        if (searchIndex != -1) {
            System.out.println("Lion found at position " + searchIndex);
        } else {
            System.out.println("Lion not found!");
        }

        Animal panda = new Animal("Panda", "Ursidae", 4, true);
        if (zoo1.searchAnimal(panda) == -1) {
            System.out.println("Panda not found (as expected).");
        }


        System.out.println("\n--- Removing an animal ---");
        boolean removed = zoo1.removeAnimal(cat);
        if (removed) {
            System.out.println("Cat removed successfully!");
        } else {
            System.out.println("Cat not found!");
        }
        zoo1.showAnimals();


        System.out.println("\n--- Checking if zoo is full ---");
        System.out.println("Is tn.esprit.gestionzoo.entities.Zoo 1 full? " + zoo1.isZooFull());

        // Fill tn.esprit.gestionzoo.entities.Zoo 2 to test limit
        System.out.println("\n--- Filling tn.esprit.gestionzoo.entities.Zoo 2 to capacity ---");
        for (int i = 0; i < Zoo.getNbrCages(); i++) {
            zoo2.addAnimal(new Animal("tn.esprit.gestionzoo.entities.Animal" + i, "Family" + i, 2, true));
        }
        System.out.println("Is tn.esprit.gestionzoo.entities.Zoo 2 full? " + zoo2.isZooFull());


        System.out.println("\n--- Comparing tn.esprit.gestionzoo.entities.Zoo 1 and tn.esprit.gestionzoo.entities.Zoo 2 ---");
        Zoo biggerZoo = zoo1.compareZoo(zoo1, zoo2);
        if (biggerZoo != null) {
            System.out.println("The zoo with more animals is: " + biggerZoo.getName());
        } else {
            System.out.println("Both zoos have the same number of animals.");
        }


        System.out.println("\n--- Testing validations ---");

        try {
            Animal badAge = new Animal("Wolf", "Canidae", -5, true);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        try {
            Zoo emptyZoo = new Zoo("", "Paris");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }



        //prosit 5

        //Aquatic a1 = new Aquatic("Poisson clown", "Poisson", 2, false, "bassin");
        Terrestrial t1 = new Terrestrial("Lion", "Félin", 5, true, 4);
        Dolphin d1 = new Dolphin("Flipper", "Cétacé", 8, true, "océan", 45.5f);
        Penguin p1 = new Penguin("Pingou", "Oiseau", 3, false, "banquise", 30.2f);

        System.out.println("\n===== afficher les nouveaux aninmaux =====");

        //System.out.println(a1.toString());
        System.out.println(t1.toString());
        System.out.println(d1.toString());
        System.out.println(p1.toString());
        System.out.println("\n===== Override =====");

        //a1.swim();
        d1.swim();
        p1.swim();


        Dolphin d = new Dolphin("Dolly", "Delphinidae", 8, true, "Bassin des dauphins", 25.5f);
        Penguin p = new Penguin("Pingo", "Spheniscidae", 5, false, "Espace antarctique", 12.3f);
        Penguin p2 = new Penguin("Lolo", "Spheniscidae", 3, false, "Espace antarctique", 20.8f);
        Penguin p3 = new Penguin("Lolo", "Spheniscidae", 3, false, "Espace antarctique", 20.8f);

        // Ajout au zoo
        zoo1.addAquaticAnimal(d);
        zoo1.addAquaticAnimal(p);
        zoo1.addAquaticAnimal(p2);
        zoo1.addAquaticAnimal(p3);


        zoo1.showAquaticAnimals();
        System.out.println("la profondeur maximale des  pingouins dans  zoo : " + zoo1.maxPenguinSwimmingDepth());
        System.out.println(p3.equals(p1));
        System.out.println(p3.equals(p2));

        zoo1.displayNumberOfAquaticByType();
        System.out.println("\n===== ✅ END OF TESTS =====");
        //System.out.println(a1.toString());
    }
    }


