import java.util.Scanner;
public class Do_while_factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i=sc.nextInt();
        int fact=1;
        do { 
            fact*=i;
            i++;
        } while (i<=n);
        System.out.println(fact);
    }
    
}
