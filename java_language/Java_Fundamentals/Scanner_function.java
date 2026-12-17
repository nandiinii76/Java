package Java_Fundamentals;

import java.util.Scanner;
public class Scanner_function {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age=sc.nextInt();
        System.out.println("Age:"+age);


        System.out.print("Enter yoyr name: ");
        String name=sc.next();
        System.out.println("Name: "+name);
        sc.nextLine();

        System.out.print("Where is Paris: ");
        String a=sc.nextLine();
        System.out.println(a);

    }
    
}
