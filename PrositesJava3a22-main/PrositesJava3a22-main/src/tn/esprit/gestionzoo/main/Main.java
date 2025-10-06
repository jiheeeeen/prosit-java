package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

public class Main {
    public static void main(String[] args) {

        Animal chat = new Animal();
        Animal chien = new Animal();
        Zoo frigya = new Zoo();

        // Utilisation des setters pour accéder aux attributs privés
        chien.setFamily("chien");
        chien.setName("boby");
        chien.setAge(2);
        chien.setMammal(true);
        System.out.println("chien : " + chien);

        chat.setFamily("chat");
        chat.setName("michou");
        chat.setAge(1);
        chat.setMammal(true);
        System.out.println("michou : " + chat);

        frigya.setName("frigya");
        System.out.println("frigya : " + frigya);

        Zoo zoo = new Zoo("my tn.esprit.gestionzoo.entities.Zoo", "tunisie");

        Animal animal = new Animal("Chat", "katis", 2, true);
        Animal animal2 = new Animal("Chien", "loulou", 1, true);

        // Affichage du zoo avant ajout
        zoo.displayZoo();

        // Ajout des animaux
        zoo.addAnimal(animal);
        zoo.addAnimal(animal2);

        // Vérifier si le zoo est plein
        if (zoo.isZooFull()) {
            System.out.println("Le zoo est plein !");
        } else {
            System.out.println("Il reste de la place dans le zoo.");
        }

        // Chercher un animal existant
        int index = zoo.searchAnimal(new Animal("Chien", "loulou", 0, true));
        if (index != -1) {
            System.out.println("L'animal Chien est à l'indice : " + index);
        } else {
            System.out.println("L'animal Chien n'a pas été trouvé.");
        }

        // Chercher un animal qui n’existe pas
        int index2 = zoo.searchAnimal(new Animal("Girafe", "Mammifère", 0, true));
        System.out.println("Résultat recherche Girafe : " + index2); // doit retourner -1

        // Supprimer Tigre (ou tout autre animal)
        if (zoo.removeAnimal(new Animal("Tigre", "Mammifère", 0, true))) {
            System.out.println("Tigre supprimé avec succès !");
        } else {
            System.out.println("Tigre non trouvé dans le zoo.");
        }

        // Afficher animaux après suppression
        zoo.displayAnimals();

        // --- Partie comparaison de zoos ---
        Zoo zoo1 = new Zoo("Zoo1", "Paris");
        Zoo zoo2 = new Zoo("Zoo2", "Lyon");

        zoo1.addAnimal(new Animal("Lion", "Mammifère", 5, true));
        zoo1.addAnimal(new Animal("Tigre", "Mammifère", 4, true));

        zoo2.addAnimal(new Animal("Éléphant", "Mammifère", 10, true));

        // Comparer les deux zoos
        Zoo zooPlusGrand = Zoo.comparerZoo(zoo1, zoo2);
        System.out.println("Le zoo avec le plus d'animaux est : " + zooPlusGrand.getName()
                + " avec " + zooPlusGrand.getAnimalCount() + " animaux.");
    }


}
