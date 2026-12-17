package Recursion;
import java.util.Scanner;
public class Palindrome_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=Palindrome(n,0);
         if(ans==n){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }

    }
    public static int Palindrome(int n,int rev){
        if(n==0){
            return rev;
        }
        int a=n%10;
        rev=rev*10+a;
        return Palindrome(n/10,rev);
    }
    
}
