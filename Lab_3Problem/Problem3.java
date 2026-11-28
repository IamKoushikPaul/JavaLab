package Lab_3Problem;

abstract class Exam {
    abstract void startExam();
    abstract void evaluate();
    abstract void showResult();
}

class ProgrammingExam extends Exam {
    int marks = 85;

    void startExam() {
        System.out.println("Programming Exam Started.");
    }

    void evaluate() {
        System.out.println("Evaluating code using test cases.");
    }

    void showResult() {
        System.out.println("Programming Exam Marks: " + marks);
    }
}

class TheoryExam extends Exam {
    int marks = 78;

    void startExam() {
        System.out.println("Theory Exam Started.");
    }

    void evaluate() {
        System.out.println("Evaluating written answers.");
    }

    void showResult() {
        System.out.println("Theory Exam Marks: " + marks);
    }
}

class VivaExam extends Exam {
    int marks = 90;

    void startExam() {
        System.out.println("Viva Exam Started.");
    }

    void evaluate() {
        System.out.println("Evaluating oral performance.");
    }

    void showResult() {
        System.out.println("Viva Exam Marks: " + marks);
    }
}

public class Problem3 {
    public static void main(String[] args) {
        Exam e;

        e = new ProgrammingExam();
        e.startExam();
        e.evaluate();
        e.showResult();

        System.out.println();

        e = new TheoryExam();
        e.startExam();
        e.evaluate();
        e.showResult();

        System.out.println();

        e = new VivaExam();
        e.startExam();
        e.evaluate();
        e.showResult();
    }
}
