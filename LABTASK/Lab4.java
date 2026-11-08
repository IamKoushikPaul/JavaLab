
package LABTASK;

import java.util.Scanner;

class Rectangle {
    int length, width;

    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    void area() {
        System.out.println("Area = " + (length * width));
    }
}

public class Lab4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of objects: ");
        int numberOfObjects = sc.nextInt();

        Rectangle[] rectangles = new Rectangle[numberOfObjects];

        for (int i = 0; i < numberOfObjects; i++) {
            System.out.println("\nRectangle " + (i + 1));

            System.out.print("Enter length: ");
            int length = sc.nextInt();

            System.out.print("Enter width: ");
            int width = sc.nextInt();

            rectangles[i] = new Rectangle(length, width);
        }

        System.out.println("\n--- Rectangle Areas ---");

        for (int i = 0; i < numberOfObjects; i++) {
            System.out.println("Rectangle " + (i + 1));
            rectangles[i].area();
        }

        sc.close();
    }
}
