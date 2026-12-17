import java.util.Scanner;
public class Smallest_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Long n=sc.nextLong();
        long min=9;
        while(n>0){
            long a=n%10;
            if(a<min){
                min=a;
            }
            n=n/10;
        }
        System.out.println(min);
    }
}
