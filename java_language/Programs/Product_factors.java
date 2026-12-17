import java.util.Scanner;
public class Product_factors {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int product=1;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                product*=i;
            }
        }
        System.out.println(product);

    }
    
}
