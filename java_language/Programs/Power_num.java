import java.util.Scanner;
public class Power_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=sc.nextInt();
        int s=1;
        for(int i=1;i<=a;i++){
            s=s*n;
        }
        System.out.println(s);

    }
    
}
