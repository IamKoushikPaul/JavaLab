class Person {
    Person() {
        System.out.println("Person created");
    }
}

class Teacher extends Person {
    Teacher() {
        // super() is inserted here automatically by the compiler
        System.out.println("Teacher created");
    }
}

public class Task2 {
    public static void main(String[] args) {
        Teacher t = new Teacher();
    }
}

