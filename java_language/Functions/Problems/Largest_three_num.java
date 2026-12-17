package Functions.Problems;
import java.util.Scanner;
public class Largest_three_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int ans=Larger_num(a,b,c);
        System.out.println(ans);
    }
    public static int Larger_num(int a,int b,int c){
        if(a>=b && a>=c){
            return a;
        }
        else if(b>=a && b>=c){
            return b;
        }
        return c;
    }
}
