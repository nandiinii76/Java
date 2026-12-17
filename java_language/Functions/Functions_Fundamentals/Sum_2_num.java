package Functions;
import java.util.Scanner;
public class Sum_2_num {
    public static void main(String[] args) {
        sum();
    }
    static void sum(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first num: ");
        int a=sc.nextInt();
        System.out.print("Enter second num: ");
        int b=sc.nextInt();
        int sum=a+b;
        System.out.println("Sum: "+sum);
    }
}
