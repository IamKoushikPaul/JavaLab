package Lab_3Problem;

abstract class GameCharacter {
    abstract void attack();
    abstract void displayStatus();
}

class Warrior extends GameCharacter {
    int power = 50;
    double damage = power * 2;

    void attack() {
        System.out.println("Warrior attacks using brute strength.");
    }

    void displayStatus() {
        System.out.println("Power: " + power);
        System.out.println("Damage: " + damage);
    }
}

class Mage extends GameCharacter {
    int power = 40;
    double damage = power * 3;

    void attack() {
        System.out.println("Mage attacks using magic.");
    }

    void displayStatus() {
        System.out.println("Power: " + power);
        System.out.println("Damage: " + damage);
    }
}

class Archer extends GameCharacter {
    int power = 35;
    double damage = power * 1.5;

    void attack() {
        System.out.println("Archer attacks using ranged weapons.");
    }

    void displayStatus() {
        System.out.println("Power: " + power);
        System.out.println("Damage: " + damage);
    }
}

public class Problem7 {
    public static void main(String[] args) {
        GameCharacter c;

        c = new Warrior();
        c.attack();
        c.displayStatus();

        System.out.println();

        c = new Mage();
        c.attack();
        c.displayStatus();

        System.out.println();

        c = new Archer();
        c.attack();
        c.displayStatus();
    }
}
