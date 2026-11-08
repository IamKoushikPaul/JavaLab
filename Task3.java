public class Task3 {

    // Nested classes: they live inside Task3, so they can't clash with
    // any other Shape/Circle/Rectangle/Triangle class in your project.
    static class Shape {
        void draw() {
            System.out.println("Drawing a shape");
        }
    }

    static class Circle extends Shape {
        @Override
        void draw() {
            System.out.println("Drawing a Circle");
        }
    }

    static class Rectangle extends Shape {
        @Override
        void draw() {
            System.out.println("Drawing a Rectangle");
        }
    }

    static class Triangle extends Shape {
        @Override
        void draw() {
            System.out.println("Drawing a Triangle");
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = { new Circle(), new Rectangle(), new Triangle() };
        for (Shape s : shapes) {
            s.draw();
        }
    }
}