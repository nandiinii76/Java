package Programs;
import java.util.Scanner;
public class Basic_prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name=sc.nextLine();
        System.out.println("Name: "+name);
        System.out.print("Enter your age: ");
        int age=sc.nextInt();
        System.out.println("Age: "+age);
        System.out.print("Enter your CGPA: ");
        double CGPA=sc.nextDouble();
        System.out.println("CGPA: "+CGPA);
    }
    
}