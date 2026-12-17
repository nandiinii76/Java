package Arrays.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Concatination_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int[] ans=new int[2*arr.length];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            ans[i]=arr[i];
            ans[i+arr.length]=arr[i];
        }
        System.out.println(Arrays.toString(ans));

    }
}
