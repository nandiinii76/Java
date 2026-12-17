package Arrays.Array_Manipulation.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Sort_Array_Parity {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i]=sc.nextInt();
        }
        int[] ans=new int[nums.length];
        int even=0;
        int odd=nums.length-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                ans[even]=nums[i];
                even++;
            }
            else{
                ans[odd]=nums[i];
                odd--;
            }
        }
        System.out.println(Arrays.toString(ans));
    }
}
