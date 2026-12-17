import java.util.Arrays;
import java.util.Scanner;
public class Difference_TwoArrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums1=new int[n];
        for(int i=0;i<nums1.length;i++){
            nums1[i]=sc.nextInt();
        }
        int m=sc.nextInt();
        int[] nums2=new int[n];
        for(int i=0;i<nums2.length;i++){
            nums2[i]=sc.nextInt();
        }
        int[] ans=new int[m+n];
        int k=0;
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]!=nums2[j]){
                    ans[k]=nums1[i];
                    k++;
                }
            }
        }
        int[] result=Arrays.copyOf(ans,k);
        System.out.println(Arrays.toString(result));
    }
    
}
