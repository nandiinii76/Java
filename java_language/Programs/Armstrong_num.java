import java.util.Scanner;
public class Armstrong_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int d=(int)(Math.log10(n))+1;
        int sum=0;
        while(n>0){
            int a=n%10;
            int r=(int)Math.pow(a,d);
            sum=sum+r;
            n=n/10;
        }
        if(temp==sum){
            System.out.println("Amstrong Number");
        }
        else{
            System.out.println("Not Amstrong Number");
        }

    }
}
