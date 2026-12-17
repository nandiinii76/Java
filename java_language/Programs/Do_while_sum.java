import java.util.Scanner;
public class Do_while_sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i=sc.nextInt();
        int sum=0;
        do { 
            sum+=i;
            i++;
        } while (i<=n);
        System.out.println(sum);
    }
    
}
