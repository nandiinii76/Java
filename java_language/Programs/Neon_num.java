import java.util.Scanner;
public class Neon_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int a=n*n;
        int sum=0;
        while(a>0){
            int r=a%10;
            sum+=r;
            a=a/10;
        }
        if(temp==sum){
            System.out.println("Neon Number");
        }
        else{
            System.out.println("Not Neon Number");
        }  
    }
}
