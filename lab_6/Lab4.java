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
assignment
Assignment: "Lab Report 2"
Md. Imtiage Ahmed posted a new assignment: Lab Report 2
Created Oct 25Oct 25

Post by Md. Imtiage Ahmed
Md. Imtiage Ahmed
Created Oct 18Oct 18 (Edited Oct 18)
package lab4;

interface interface1{
    public void property();
}

interface interface2{
    public void property();
}

class student implements interface1, interface2{
    @Override
    public void property()
    {
        System.out.println("Properties are implemented from interfaces.");
    }
}
class parent{
    protected int age;
    public String name;
    protected int phn_no;
    parent(int age, String name, int phn)
    {
        this.age = age;
        this.name = name;
        this.phn_no = phn;
       
    }
    void property()
    {
        System.out.println("Parent's properties are inherited.");
    }
   
    void parent_display()
        {
        System.out.println("Parent Name is: " + name);
        System.out.println("Parent Age is: " + age);
        System.out.println("Parent Phn no is: " + phn_no);
        }
}

class uncle{
    void property()
    {
        System.out.println("Uncle's properties are inherited.");
    }
}

class siblings extends parent, uncle{
    void display()
    {
        System.out.println("This is Siblings Class.");
    }
}
class child extends parent{
    protected int child_age;
    public String child_name;
    child(int age, String name, int phn, int child_age, String child_name)
    {
        super(age, name, phn);
        this.child_age = child_age;
        this.child_name = child_name;
    }
    void child_display()
    {
        System.out.println("Parent Name is: " + name);
        System.out.println("Parent Age is: " + age);
        System.out.println("Parent Phn no is: " + phn_no);
        System.out.println("Child Name is: " + child_name);
        System.out.println("Child Age is: " + child_age);
       
    }
}

class grand_child extends child{
   
    public int grand_child_age;
    grand_child(int age, String name, int phn, int child_age, String child_name, int grand_child_age)
    {
        super(age, name, phn, child_age, child_name);
        this.grand_child_age = grand_child_age;
    }
    void grand_child_display()
    {
        System.out.println("Parent Name is: " + name);
        System.out.println("Parent Age is: " + age);
        System.out.println("Parent Phn no is: " + phn_no);
        System.out.println("Child Name is: " + child_name);
        System.out.println("Child Age is: " + child_age);
        System.out.println("Grand Child Age is: " + grand_child_age);
       
    }
}
public class Lab4 {

      public static void main(String[] args) { // Single Level Inheritance
       
       parent obj_par = new parent(50,"Rahim",9650526);
       child obj_child = new child(60,"Karim",9650555,22,"Abir");
       obj_child.child_display();
       obj_par.parent_display();
       obj_child.parent_display();
       
   }
   
       public static void main(String[] args) { // Multi Level Inheritance
       
       parent obj_par = new parent(50,"Rahim",9650526);
       child obj_child = new child(60,"Karim",9650555,22,"Abir");
       grand_child obj_grand_child = new grand_child(70,"Karim",9650555,27,"Abir",2);
       obj_child.child_display();
       obj_par.parent_display();
       obj_child.parent_display();
       obj_grand_child.grand_child_display();
       
       
   }
   
   
   
   
       public static void main(String[] args) { // Multiple Inheritance with classes
       
       parent obj_par = new parent(50,"Rahim",9650526);
       uncle obj_uncle = new uncle();
       siblings obj_siblings = new siblings();
       obj_siblings.display();
       obj_siblings.property();      
       
       
   }
   
   
   
    public static void main(String[] args) { // Multiple Inheritance with Interfaces
       
        student obj_student = new student();
        obj_student.property();
       
       
    }
   
}