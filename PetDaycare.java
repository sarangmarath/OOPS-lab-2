import java.util.*;

class VirtualPet {
    final String petId; 
    String petName, species;
    int age, happiness, health;
    String stage;
    static final String[] EVOLUTION_STAGES = {"Egg", "Baby", "Child", "Teen", "Adult", "Elder"};
    static int totalPetsCreated = 0;

    VirtualPet(String name, String species, int age, int happiness, int health, String stage) {
        this.petId = generatePetId();
        this.petName = name;
        this.species = species;
        this.age = age;
        this.happiness = happiness;
        this.health = health;
        this.stage = stage;
        totalPetsCreated++;
    }

    // Default constructor → mysterious egg
    VirtualPet() {
        this("Unknown", "RandomSpecies" + new Random().nextInt(100), 0, 50, 50, EVOLUTION_STAGES[0]);
    }

    // Constructor with only name → Baby
    VirtualPet(String name) {
        this(name, "MysterySpecies", 1, 60, 60, EVOLUTION_STAGES[1]);
    }

    // Constructor with name + species → Child
    VirtualPet(String name, String species) {
        this(name, species, 3, 70, 70, EVOLUTION_STAGES[2]);
    }

    // Methods
    static String generatePetId() {
        return UUID.randomUUID().toString();
    }

    void feedPet() { health += 10; }
    void playWithPet() { happiness += 10; }
    void healPet() { health += 20; }

    void simulateDay() {
        age++;
        happiness -= new Random().nextInt(5);
        health -= new Random().nextInt(5);
        evolvePet();
        if (health <= 0) {
            stage = "Ghost";
            species = "Haunted";
        }
    }

    void evolvePet() {
        if (stage.equals("Ghost")) return; 
        if (age > 20) stage = EVOLUTION_STAGES[5];
        else if (age > 15) stage = EVOLUTION_STAGES[4];
        else if (age > 10) stage = EVOLUTION_STAGES[3];
        else if (age > 5) stage = EVOLUTION_STAGES[2];
        else if (age > 2) stage = EVOLUTION_STAGES[1];
    }

    String getPetStatus() {
        return "Pet[" + petName + " | " + species + " | Age: " + age + " | Stage: " + stage + " | Health: " + health + "]";
    }
}

public class PetDaycare {
    public static void main(String[] args) {
        VirtualPet p1 = new VirtualPet();
        VirtualPet p2 = new VirtualPet("Luna");
        VirtualPet p3 = new VirtualPet("Rex", "Dragon");
        VirtualPet p4 = new VirtualPet("Milo", "Cat", 5, 80, 80, "Teen");

        VirtualPet[] pets = {p1, p2, p3, p4};

        for (int day = 1; day <= 10; day++) {
            System.out.println("Day " + day + " 🕒");
            for (VirtualPet pet : pets) {
                pet.simulateDay();
                System.out.println(pet.getPetStatus());
            }
            System.out.println("-----");
        }
        System.out.println("Total Pets Created: " + VirtualPet.totalPetsCreated);
    }
}
