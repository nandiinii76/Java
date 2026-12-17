package Arrays.Array_Manipulation.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Squares_Sorted_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int[] ans=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            ans[i]=arr[i]*arr[i];
        }
        Arrays.sort(ans);
        System.out.println(Arrays.toString(ans));
    }
    
}
