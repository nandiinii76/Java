package Recursion;
import java.util.Scanner;
public class Nth_Fibonacci_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=Fib(n);
        System.out.println(ans);
    }
    static int  Fib(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        return Fib(n-2)+Fib(n-1);
    }
}
