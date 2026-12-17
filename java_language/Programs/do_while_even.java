import java.util.Scanner;
public class do_while_even {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i=sc.nextInt();
        do { 
            System.out.println(i);
            i+=2;
        } while (i<=n);
    }
    
}
