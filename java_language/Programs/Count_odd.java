import java.util.Scanner;
public class Count_odd {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        int count=0;
        long a;
        while(n>0){
            a=n%10;
            if(a%2!=0){
                count++;
            }
            n=n/10;
        }
        System.out.print(count);

    }
    
}
