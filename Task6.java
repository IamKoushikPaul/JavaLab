public class Task6 {

    // Nested classes: no clash with Person/Student/Teacher in other files.
    static class Person {
        protected String name;
        protected int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        void Disp() {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }

    static class Student extends Person {
        private int grade;   // numeric score

        Student(String name, int age, int grade) {
            super(name, age);
            this.grade = grade;
        }

        void performance() {
            if (grade >= 90) System.out.println("Performance: Excellent");
            else if (grade >= 75) System.out.println("Performance: Good");
            else System.out.println("Performance: Needs improvement");
        }

        @Override
        void Disp() {
            super.Disp();
            System.out.println("Grade: " + grade);
            performance();
        }
    }

    static class Teacher extends Person {
        private String[] subject;

        Teacher(String name, int age, String[] subject) {
            super(name, age);
            this.subject = subject;
        }

        void classesTaught() {
            System.out.println("Classes taught (" + subject.length + "):");
            for (String s : subject) {
                System.out.println("  - " + s);
            }
        }

        @Override
        void Disp() {
            super.Disp();
            classesTaught();
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student("Rahim", 16, 95);
        Student s2 = new Student("Karim", 17, 80);
        Student s3 = new Student("Mitu", 16, 60);

        Teacher t1 = new Teacher("Mr. Hasan", 40,
                new String[]{"Math", "Physics", "Chemistry", "Biology", "English"});
        Teacher t2 = new Teacher("Ms. Salma", 35,
                new String[]{"Bangla", "History"});

        Person[] all = { s1, s2, s3, t1, t2 };
        for (Person p : all) {
            System.out.println("-----------------------");
            p.Disp();
        }
    }
}