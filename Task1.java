class Student {
    protected String name;
    protected int roll;

    Student(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
    }
}

class Result extends Student {
    private double marks;

    Result(String name, int roll, double marks) {
        super(name, roll);
        this.marks = marks;
    }

   
    void display() {
        super.display();
        System.out.println("Marks: " + marks);
    }
}

public class Task1 {
    public static void main(String[] args) {
        Result r = new Result("Koushik", 2205, 88.5);
        r.display();
    }
}