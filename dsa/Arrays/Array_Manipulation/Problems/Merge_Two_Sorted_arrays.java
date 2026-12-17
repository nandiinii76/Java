package Arrays.Array_Manipulation.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Merge_Two_Sorted_arrays{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums1=new int[n];
        for(int i=0;i<nums1.length;i++){
            nums1[i]=sc.nextInt();
        }
        int m=sc.nextInt();
        int[] nums2=new int[m];
        for(int i=0;i<nums2.length;i++){
            nums2[i]=sc.nextInt();
        }
        int i=n-1;
        int j=m-1;
        int k=m+n-1;
        int[] ans=new int[n+m];
        while(i>=0 && j>=0){
            if(nums1[i]>nums2[j]){
                ans[k]=nums1[i];
                i--;
            }
            else{
                ans[k]=nums2[j];
                j--;
            }
            k--;
        }
        while(j>=0){
            ans[k]=nums2[j];
            j--;
            k--;
        }
        while(i>=0){
            ans[k]=nums1[i];
            i--;
            k--;
        }
        System.out.println(Arrays.toString(ans));
    }
}