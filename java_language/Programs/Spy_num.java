import java.util.Scanner;
public class Spy_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int product=1;
        while(n>0){
            int r=n%10;
            sum+=r;
            product*=r;
            n=n/10;
        }
        if(sum==product){
            System.out.println("Spy Number");
        }
        else{
            System.out.println("Not Spy Number");
        }
    }
    
}
