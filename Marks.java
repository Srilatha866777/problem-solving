import java.util.Scanner;

public class Marks {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter maths marks");
        int maths=sc.nextInt();
         System.out.println("enter Physics marks");
        int  Physics=sc.nextInt();
         System.out.println("enter chemistry marks");
        int Chemistry=sc.nextInt();
        int totalmarks=maths+Physics+Chemistry;
        int averagemarks=totalmarks/3;
        System.out.println("totalMarks:"+totalmarks);
        System.out.println("averageMarks:"+averagemarks);
    }
}
