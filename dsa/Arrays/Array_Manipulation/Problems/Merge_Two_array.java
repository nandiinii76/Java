package Arrays.Array_Manipulation.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Merge_Two_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums1= new int[n];
        for(int i=0;i<nums1.length;i++){
            nums1[i]=sc.nextInt();
        }
        int m=sc.nextInt();
        int[] nums2=new int[m];
        for(int j=0;j<nums2.length;j++){
            nums2[j]=sc.nextInt();
        }
        int[] ans=new int[m+n];
        for(int i=0;i<nums1.length;i++){
            ans[i]=nums1[i];
        }
        for(int j=0;j<nums2.length;j++){
            ans[n+j]=nums2[j];
        }
        System.out.println(Arrays.toString(ans));
    }
}
