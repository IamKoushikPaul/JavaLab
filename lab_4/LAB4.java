package lab_4;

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
public class LAB4 {

   //    public static void main(String[] args) { // Single Level Inheritance
//        
//        parent obj_par = new parent(50,"Rahim",9650526);
//        child obj_child = new child(60,"Karim",9650555,22,"Abir");
//        obj_child.child_display();
//        obj_par.parent_display();
//        obj_child.parent_display();
//        
//    }
   
//        public static void main(String[] args) { // Multi Level Inheritance
//        
//        parent obj_par = new parent(50,"Rahim",9650526);
//        child obj_child = new child(60,"Karim",9650555,22,"Abir");
//        grand_child obj_grand_child = new grand_child(70,"Karim",9650555,27,"Abir",2);
//        obj_child.child_display();
//        obj_par.parent_display();
//        obj_child.parent_display();
//        obj_grand_child.grand_child_display();
//        
//        
//    }
   
   
   
   
//        public static void main(String[] args) { // Multiple Inheritance with classes
//        
//        parent obj_par = new parent(50,"Rahim",9650526);
//        uncle obj_uncle = new uncle();
//        siblings obj_siblings = new siblings();
//        obj_siblings.display();
//        obj_siblings.property();      
//        
//        
//    }
   
   
   
    public static void main(String[] args) { // Multiple Inheritance with Interfaces
       
        student obj_student = new student();
        obj_student.property();
       
       
    }
   
}