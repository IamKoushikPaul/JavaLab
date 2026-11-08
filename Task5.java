import java.util.Scanner;

public class Task5 {
        static class Person {
        protected String name;
        protected int age;
        protected String address;

        Person(String name, int age, String address) {
            this.name = name;
            this.age = age;
            this.address = address;
        }

        void displayInfo() {
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Address: " + address);
        }
    }

    static class Student extends Person {
        private int roll;
        private String department;
        private double marks;

        Student(String name, int age, String address, int roll, String department, double marks) {
            super(name, age, address);
            this.roll = roll;
            this.department = department;
            this.marks = marks;
        }

        String calculateGrade() {
            if (marks >= 80) return "A+";
            else if (marks >= 70) return "A";
            else if (marks >= 60) return "B";
            else if (marks >= 50) return "C";
            else if (marks >= 40) return "D";
            else return "F";
        }
               void displayInfo() {
            super.displayInfo();
            System.out.println("Roll: " + roll);
            System.out.println("Department: " + department);
            System.out.println("Marks: " + marks);
            System.out.println("Grade: " + calculateGrade());
        }
    }

    static class Teacher extends Person {
        private int teacherId;
        private String subject;
        private double salary;

        Teacher(String name, int age, String address, int teacherId, String subject, double salary) {
            super(name, age, address);
            this.teacherId = teacherId;
            this.subject = subject;
            this.salary = salary;
        }

        
        double calculateSalary() {
            return salary ;
        }
               void displayInfo() {
            super.displayInfo();
            System.out.println("Teacher ID: " + teacherId);
            System.out.println("Subject: " + subject);
            System.out.println("Total Salary: " + calculateSalary());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter Student details ");
        System.out.print("Name: ");       String sName = sc.nextLine();
        System.out.print("Age: ");        int sAge = sc.nextInt(); sc.nextLine();
        System.out.print("Address: ");    String sAddr = sc.nextLine();
        System.out.print("Roll: ");       int roll = sc.nextInt(); sc.nextLine();
        System.out.print("Department: "); String dept = sc.nextLine();
        System.out.print("Marks: ");      double marks = sc.nextDouble(); sc.nextLine();

        System.out.println("\n Enter Teacher details ");
        System.out.print("Name: ");       String tName = sc.nextLine();
        System.out.print("Age: ");        int tAge = sc.nextInt(); sc.nextLine();
        System.out.print("Address: ");    String tAddr = sc.nextLine();
        System.out.print("Teacher ID: "); int tid = sc.nextInt(); sc.nextLine();
        System.out.print("Subject: ");    String subject = sc.nextLine();
        System.out.print("Salary: ");     double salary = sc.nextDouble();

        Student s = new Student(sName, sAge, sAddr, roll, dept, marks);
        Teacher t = new Teacher(tName, tAge, tAddr, tid, subject, salary);

        System.out.println("\n Student ");
        s.displayInfo();
        System.out.println("\n Teacher ");
        t.displayInfo();

        sc.close();
    }
}