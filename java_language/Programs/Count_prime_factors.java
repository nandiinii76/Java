import java.util.Scanner;
public class Count_prime_factors {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        for(int i=2;i<=n;i++){
            while(n%i==0){
                count++;
                n=n/i;
            }
        }
        System.out.println(count);
    }
    
}
