import java.util.Scanner;
public class Largest_digits {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long max=0;
        while(n>0){
            long b=n%10;
            if(b>max){
                max=b;
            }
            n=n/10;
        }
        System.out.println(max);

    }
    
}
