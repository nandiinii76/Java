package Functions.Problems;
import java.util.Scanner;
public class Amstrong_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Amstrong(n);

    }
    public static void Amstrong(int n){
        if(n==0){
            return;
        }
        int temp=n;
        int d=(int)Math.log10(n)+1;
        int sum=0;
        while(n>0){
            int a=n%10;
            int r=(int)Math.pow(a,d);
            sum=sum+r;
            n=n/10;
        }
        if(sum==temp){
            System.out.println("Amstrong number");
        }
        else{
            System.out.println("Not Amstrong number");
        }
    } 
}
