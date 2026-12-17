package Functions.Problems;
import java.util.Scanner;
public class Factorial_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=Fact(n);
        System.out.println(ans);
    }
    public static int Fact(int n){
        if(n<=1){
            return 1;
        }
        int fact=1;
        for(int i=n;i>=1;i--){
            fact*=i;
        }
        return fact;
    }
}
