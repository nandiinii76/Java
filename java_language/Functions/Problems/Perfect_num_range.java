import java.util.Scanner;
public class Perfect_num_range {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        isPerfect(a,b);
    }
    public static void isPerfect(int a,int b){
        for(int i=a;i<=b;i++){
            if(Perfect(i)){
                System.out.print(i+" ");
            }
        }
    } 
    public static boolean Perfect(int n){
        int temp=n;
        int sum=0;
        for (int i=1;i<n;i++){
            if(n%i==0){
                sum=sum+i;
            }
        }
        if(sum==temp){
            return true;
        }
        return false;
    }
}
