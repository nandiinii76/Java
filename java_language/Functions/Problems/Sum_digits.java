package Functions.Problems;
import java.util.Scanner;
public class Sum_digits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=Sum(n);
        System.out.println(ans);
    }
    public static int Sum(int n){
        int sum=0;
        while(n>0){
            int a=n%10;
            sum+=a;
            n=n/10;
        }
        return sum;
    } 
}
