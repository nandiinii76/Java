import java.util.Scanner;
public class Perfect_square {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean square=false;
        for(int i=1;i<n;i++){
            if(i*i==n){
                square=true;
                break;
            }
        }
        if(square){
            System.out.println("Perfect Square");
        }
        else{
            System.out.println("Not Perfect Square");
        }
    }
}
