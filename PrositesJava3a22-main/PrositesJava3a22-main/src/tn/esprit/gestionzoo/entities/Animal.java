package tn.esprit.gestionzoo.entities;

public class Animal {
    private String family;
    private String name;
    private int age;
    private boolean isMammal;

    public Animal() {}

    public Animal(String family, String name, int age, boolean isMammal) {
        setFamily(family);
        setName(name);
        setAge(age);
        this.isMammal = isMammal;
    }

    // Getter et setter family
    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        if (family != null && !family.trim().isEmpty()) {
            this.family = family;
        } else {
            System.out.println("La famille de l'animal ne peut pas être vide !");
        }
    }

    // Getter et setter name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Le nom de l'animal ne peut pas être vide !");
        }
    }

    // Getter et setter age
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("L'âge de l'animal ne peut pas être négatif !");
        }
    }

    public boolean isMammal() {
        return isMammal;
    }

    public void setMammal(boolean mammal) {
        isMammal = mammal;
    }

    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.Animal [family=" + family + ", name=" + name + ", age=" + age + "]";
    }
}
