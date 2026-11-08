package lab_evulation;

import java.util.Scanner;

class Rectangle{
        int length;
        int weidth;
        
        public Rectangle(int length,int weidth){
            this.length = length;
            this.weidth = weidth;
        }

        public void Area(){
            int result = length*weidth;
            System.out.println("The area of Rectangle is:" +result);
        }
    }


public class Task_1 {
    public static void main(String[] args) {
        Scanner Input = new Scanner(System.in);
         int n = Input.nextByte();
        Rectangle[] rec = new Rectangle[n];

        for(int i=0; i<n; i++){
            int l;
            int w;
            System.out.println("Enter the length :"+);
        }

    
   
    }
    
}
