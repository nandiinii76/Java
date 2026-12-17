import java.util.Scanner;
public class Strong_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int sum=0;
        while(n>0){
            int a=n%10;
            int fact=1;
            for(int i=1;i<=a;i++){
                fact=fact*i;
            }
            sum=sum+fact;
            n=n/10;
        }
        if(temp==sum){
            System.out.println("Strong Number");
        }
        else{
            System.out.println("Not Strong Number");
        }
    }
}

