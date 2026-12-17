import java.util.Scanner;
public class Frequency_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long target=sc.nextLong();
        int count=0;
        while(n>0){
            long a=n%10;
            if(a==target){
                count++;
            }
            n=n/10;
        }
        System.out.println(count);
    }
}
