package Functions.Problems;
import java.util.Scanner;
public class Even_Odd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean a=isEven(n);
        System.out.print(a);
    }
    public static boolean isEven(int n){
        if(n%2==0){
            return true;
        }
        return false;
    }
}
