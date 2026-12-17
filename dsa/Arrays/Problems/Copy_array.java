package Arrays.Problems;
import java.util.Scanner;
public class Copy_array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int[] nums=new int[arr.length];
        for(int j=0;j<nums.length;j++){
             nums[j]=arr[j];
        }
        for(int k=0;k<nums.length;k++){
            System.out.print(nums[k]+" ");
        }
    }
}

