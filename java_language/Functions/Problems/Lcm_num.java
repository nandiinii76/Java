package Functions.Problems;
import java.util.Scanner;
public class Lcm_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int ans=Lcm(a,b);
        System.out.println(ans);

    }
    public static int Lcm(int a,int b){
        int i=Math.max(a,b);
        while (true){ 
            if(i%a==0 && i%b==0){
                return i;
            }
            i++;
        }
    }
}
