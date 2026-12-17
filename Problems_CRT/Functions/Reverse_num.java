package Functions;
import java.util.Scanner;
public class Reverse_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=Rev(n);
        System.out.println(ans);
    }
    public static int Rev(int n){
        if(n==0){
            return 0;
        }
        int rev=0;
        while(n>0){
            int a=n%10;
            rev=rev*10+a;
            n=n/10;
        }
        return rev;
    }
    
}
