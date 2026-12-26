import java.util.Scanner;
public class Sum_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=Sum(n);
        System.out.println(ans);
    }
    static int sum=0;
    public static int Sum(int n){
        if(n==0){
            return 0;
        }
        int a=n%10;
        sum+=a;
        return Sum(n/10);

    }
    
}
