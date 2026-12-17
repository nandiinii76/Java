import java.util.Scanner;
public class Count_digits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        int count=0;
        long a;
        while(n>0){
            a=n%10;
            n=n/10;
            count++;
        }
        System.out.println(count);

    }
    
}
