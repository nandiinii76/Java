package Functions.Problems;
import java.util.Scanner;
public class Square_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=Square(n);
        System.out.print(ans);

    }
    public static int Square(int n){
        return n*n;
    }
}
