abstract class MagicalStructure {
    String structureName, location;
    int magicPower;
    boolean isActive;

    MagicalStructure(String name, int power, String loc, boolean active) {
        this.structureName = name;
        this.magicPower = power;
        this.location = loc;
        this.isActive = active;
    }

    // Overloaded constructor
    MagicalStructure(String name) {
        this(name, 50, "Unknown", true);
    }

    abstract void castMagicSpell();
}

// WizardTower
class WizardTower extends MagicalStructure {
    int spellCapacity;
    String[] knownSpells;

    WizardTower(String name) {
        super(name);
        this.spellCapacity = 5;
        this.knownSpells = new String[]{"Fireball"};
    }

    WizardTower(String name, int capacity, String[] spells) {
        super(name, 100, "Hilltop", true);
        this.spellCapacity = capacity;
        this.knownSpells = spells;
    }

    @Override
    void castMagicSpell() {
        System.out.println(structureName + " casts a wizard spell!");
    }
}

// EnchantedCastle
class EnchantedCastle extends MagicalStructure {
    int defenseRating;
    boolean hasDrawbridge;

    EnchantedCastle(String name, int defense, boolean drawbridge) {
        super(name, 80, "Plains", true);
        this.defenseRating = defense;
        this.hasDrawbridge = drawbridge;
    }

    @Override
    void castMagicSpell() {
        System.out.println(structureName + " activates castle defenses!");
    }
}

// MysticLibrary
class MysticLibrary extends MagicalStructure {
    int bookCount;
    String ancientLanguage;

    MysticLibrary(String name, int books, String lang) {
        super(name, 120, "Forest", true);
        this.bookCount = books;
        this.ancientLanguage = lang;
    }

    @Override
    void castMagicSpell() {
        System.out.println(structureName + " invokes knowledge magic!");
    }
}

// DragonLair
class DragonLair extends MagicalStructure {
    String dragonType;
    int treasureValue;

    DragonLair(String name, String dragon, int treasure) {
        super(name, 200, "Mountain", true);
        this.dragonType = dragon;
        this.treasureValue = treasure;
    }

    @Override
    void castMagicSpell() {
        System.out.println(structureName + " unleashes dragon fury!");
    }
}

// Manager
class KingdomManager {
    static boolean canStructuresInteract(MagicalStructure s1, MagicalStructure s2) {
        return (s1.isActive && s2.isActive);
    }

    static String performMagicBattle(MagicalStructure attacker, MagicalStructure defender) {
        return attacker.magicPower > defender.magicPower ? attacker.structureName + " wins!" : defender.structureName + " defends successfully!";
    }

    static int calculateKingdomMagicPower(MagicalStructure[] structures) {
        int total = 0;
        for (MagicalStructure s : structures) total += s.magicPower;
        return total;
    }
}

public class KingdomTest {
    public static void main(String[] args) {
        MagicalStructure t1 = new WizardTower("Tower of Flames", 10, new String[]{"Fireball", "Lightning"});
        MagicalStructure c1 = new EnchantedCastle("Castle Black", 300, true);
        MagicalStructure l1 = new MysticLibrary("Ancient Library", 1000, "Elvish");
        MagicalStructure d1 = new DragonLair("Dragon's Peak", "Fire Dragon", 5000);

        MagicalStructure[] kingdom = {t1, c1, l1, d1};

        for (MagicalStructure s : kingdom) {
            s.castMagicSpell();
        }

        System.out.println("Total Kingdom Power: " + KingdomManager.calculateKingdomMagicPower(kingdom));
        System.out.println(KingdomManager.performMagicBattle(t1, d1));
    }
}
