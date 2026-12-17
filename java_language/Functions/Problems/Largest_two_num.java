package Functions.Problems;
import java.util.Scanner;
public class Largest_two_num{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int ans=Larger_num(a,b);
        System.out.println(ans);
    }
    public static int Larger_num(int a,int b){
        if(a>b){
            return a;
        }
        return b;
    }
}