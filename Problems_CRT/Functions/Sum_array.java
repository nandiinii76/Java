package Functions;
import java.util.Scanner;
public class Sum_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int ans=Sum(arr,0);
        System.err.println(ans);

    }
    public static int Sum(int[] arr,int i){
        int sum=0;
        for(int j=0;j<arr.length;j++){
            sum+=arr[j];
        }
        return sum;
    }
}
