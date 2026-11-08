public class Rectangle {
    private int length;
    private int width;

    // Default constructor
    Rectangle() {
        length = 1;
        width = 1;
        System.out.println("Rectangle created: " + length + " x " + width);
    }

    // Parameterized constructor
    Rectangle(int l, int w) {
        length = l;
        width = w;
        System.out.println("Rectangle created: " + length + " x " + width);
    }

    // Copy constructor with 1 unit increase
    Rectangle(Rectangle r) {
        length = r.length + 1;
        width = r.width + 1;
        System.out.println("New Rectangle created: " + length + " x " + width);
    }

    // Area method
    void area() {
        System.out.println("Area = " + (length * width));
    }

    // Destroy method
    void destroy() {
        System.out.println("Rectangle object destroyed");
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        r1.area();

        Rectangle r2 = new Rectangle(5, 10);
        r2.area();

        Rectangle r3 = new Rectangle(r2);
        r3.area();

        Rectangle r4 = new Rectangle(r3);
        r4.area();

        // Destroy all objects
        r1.destroy();
        r2.destroy();
        r3.destroy();
        r4.destroy();

        r1 = null;
        r2 = null;
        r3 = null;
        r4 = null;
    }
}