import java.util.Scanner;
public class Do_while {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i=sc.nextInt();
        do { 
            System.out.println(i);
            i++;
        } while(i<=n);
    }
    
}
