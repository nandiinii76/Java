package Recursion;
import java.util.Scanner;
public class Sum_digits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=Sum(n);
        System.out.println(a);
    }
    public static int Sum(int n){
        if(n==0){
            return 0;
        }
        return n%10 + Sum(n/10);
    }
}
