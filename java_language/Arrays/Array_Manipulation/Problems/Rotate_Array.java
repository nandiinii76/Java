package Arrays.Array_Manipulation.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Rotate_Array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        k=k%n;
        for(int j=0;j<k;j++){
            int temp=nums[nums.length-1];
            for(int i=nums.length-1;i>0;i--){
                     nums[i]=nums[i-1];
                }
                nums[0]=temp;
        }
        System.out.println(Arrays.toString(nums));
    }
}
