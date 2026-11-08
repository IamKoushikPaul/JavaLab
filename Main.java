
import java.util.Scanner;

class Rectangle {
    int l, w;

    Rectangle(int l, int w) {
        this.l = l;
        this.w = w;
    }

    int area() {
        return l * w;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectangle[] R = new Rectangle[4];

        for (int i = 0; i < 4; i++) {
            System.out.print("Enter l and w for R" + (i + 1) + ": ");
            int l = sc.nextInt();
            int w = sc.nextInt();
            R[i] = new Rectangle(l, w);
        }

        for (int i = 0; i < 4; i++) {
            System.out.println("Area of R" + (i + 1) + " = " + R[i].area());
        }

        sc.close();
    }
}
