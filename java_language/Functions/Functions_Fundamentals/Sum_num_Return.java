package Functions;
import java.util.Scanner;
public class Sum_num_Return {
    public static void main(String[] args) {
        int ans=sum();
        System.out.println(ans);
    }
    public static int sum(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first num:");
        int a=sc.nextInt();
        System.out.print("Enter second num:");
        int b=sc.nextInt();
        int sum=a+b;
        return sum;
    }
    
}
