package Arrays.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Running_sum_1dArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int[] ans=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            ans[i]=sum;
        }
        System.out.print(Arrays.toString(ans));
    }
    
}
