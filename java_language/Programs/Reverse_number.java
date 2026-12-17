import java.util.Scanner;
public class Reverse_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long a;
        long rev=0;
        while(n>0){
            a=n%10;
            rev=rev*10+a;
            n=n/10;
        }
        System.out.println(rev);
    }
    
}
