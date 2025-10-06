package tn.esprit.gestionzoo.entities;

public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private final int nbrCages; // constante
    private int animalCount;

    // Constructeur par défaut
    public Zoo() {
        this.nbrCages = 25;
        this.animals = new Animal[nbrCages];
        this.animalCount = 0;
    }

    // Constructeur avec nom et ville
    public Zoo(String name, String city) {
        this.nbrCages = 25;
        this.animals = new Animal[nbrCages];
        this.animalCount = 0;
        setName(name);
        setCity(city);
    }

    // Getter et Setter pour le nom
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Le nom du zoo ne peut pas être vide !");
        }
    }

    // Getter et Setter pour la ville
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        if (city != null && !city.trim().isEmpty()) {
            this.city = city;
        } else {
            System.out.println("La ville du zoo ne peut pas être vide !");
        }
    }

    // Getter pour nbrCages
    public int getNbrCages() {
        return nbrCages;
    }

    // Getter pour le nombre d'animaux
    public int getAnimalCount() {
        return animalCount;
    }

    // Ajouter un animal
    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Impossible d'ajouter " + animal.getName() + " : zoo plein !");
            return false;
        }

        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equalsIgnoreCase(animal.getName())) {
                System.out.println("Impossible d'ajouter " + animal.getName() + " : animal déjà présent !");
                return false;
            }
        }

        animals[animalCount] = animal;
        animalCount++;
        return true;
    }

    // Supprimer un animal
    public boolean removeAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equalsIgnoreCase(animal.getName())) {
                for (int j = i; j < animalCount - 1; j++) {
                    animals[j] = animals[j + 1];
                }
                animals[animalCount - 1] = null;
                animalCount--;
                return true;
            }
        }
        return false;
    }

    // Chercher un animal
    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equalsIgnoreCase(animal.getName())) {
                return i;
            }
        }
        return -1;
    }

    // Afficher les animaux
    public void displayAnimals() {
        if (animalCount == 0) {
            System.out.println("Aucun animal dans le zoo.");
        } else {
            System.out.println("Animaux présents dans le zoo :");
            for (int i = 0; i < animalCount; i++) {
                System.out.println((i + 1) + ". " + animals[i]);
            }
        }
    }

    // Afficher le zoo
    public void displayZoo() {
        System.out.println("tn.esprit.gestionzoo.entities.Zoo name: " + name + ", city: " + city + ", nbrCages: " + nbrCages);
        System.out.println("Nombre d'animaux : " + animalCount);
    }

    // Vérifier si le zoo est plein
    public boolean isZooFull() {
        return animalCount >= nbrCages;
    }

    // Comparer deux zoos et renvoyer celui avec le plus d'animaux
    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.getAnimalCount() >= z2.getAnimalCount()) {
            return z1;
        } else {
            return z2;
        }
    }

    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.Zoo name: " + name + ", city: " + city + ", nbrCages: " + nbrCages;
    }
}
