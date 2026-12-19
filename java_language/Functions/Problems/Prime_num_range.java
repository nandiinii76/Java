import java.util.Scanner;
public class Prime_num_range {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt(); 
        int b=sc.nextInt();
        PrintPrime(a,b);
    }
    public static void PrintPrime(int a,int b){
        for(int i=a;i<=b;i++){
            if(Prime(i)){
                System.out.print(i+" ");
            }
        }
    }
    public static boolean Prime(int n){
        if(n<2){
            return false;
        }
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
