package lab_6;
import java.util.Scanner;

class student{
    private int id;
    private String name;
    private double[] cgpa = new double[5];
   
    student(int id, String name, double cgpa[])
    {
        this.id = id;
        this.cgpa = cgpa;
        this.name = name;
    }
   
    void display()
    {
        System.out.println("The ID of the student is: "+id);
        System.out.println("The Name of the student is: "+name);
        for(int i=0; i<5; i++)
        {
            System.out.println("The " + (i+1) + "th CGPA of the student is: "+cgpa[i]);
        }
       
    }
}
public class Lab_6 {

   
    public static void main(String[] args) {
        System.out.println("Enter the size of the array: ");
        int n;
        Scanner input = new Scanner(System.in);
        n = input.nextInt();
        student[] s = new student[n];
       
        for(int i=0; i<n; i++)
        {
            int id;
            double[] cgp = new double[5];
            String name;
           
            System.out.println("Enter the "+ (i+1) + " th Student's ID: ");
            id = input.nextInt();
           
            for(int j=0; j<5; j++)
            {
                System.out.println("Enter the "+ (i+1) + " th Student's" + (j+1)+"th CGPA: ");
                cgp[j] = input.nextDouble();
            }
           
           
            System.out.println("Enter the "+ (i+1) + " th Student's Name: ");
            input.nextLine();
            name = input.nextLine();
           
           
            s[i] = new student(id,name,cgp);
            //s[i].display();
        }
       
    }
   
}