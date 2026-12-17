import java.util.Scanner;
public class Automorphic_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=n*n;
        int temp=n;
        boolean automorphic=true;
        while(temp>0){
            int s=temp%10;
            int r=a%10;
            if(s!=r){
                automorphic=false;
                break;
            }
            temp=temp/10;
            a=a/10;

        }
        if(automorphic){
            System.out.println("Automorphic Number");
        }
        else{
            System.out.println("Not Automorphic Number");
        }
    }
}
