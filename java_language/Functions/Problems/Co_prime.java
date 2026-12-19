import java.util.Scanner;
public class Co_prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        boolean ans=CoPrime(a,b);
        System.out.println(ans);
    }
    public static boolean  CoPrime(int a,int b){
        int gcd=1;
        for(int i=1;i<=a && i<=b;i++){
            if(a%i==0 && b%i==0){
                gcd=i;
            } 
        }
        return gcd==1;
    }
}
