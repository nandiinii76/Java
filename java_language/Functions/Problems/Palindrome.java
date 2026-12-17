package Functions.Problems;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean ans=Palindrome(n);
        System.out.println(ans);
    }
    public static boolean Palindrome(int n){
        int temp=n;
        int rev=0;
        while(n>0){
            int a=n%10;
            rev=rev*10+a;
            n=n/10;
        }
        if(rev==temp){
            return true;
        }
        return false;
    }
}
