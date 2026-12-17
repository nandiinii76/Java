package Arrays.Array_Manipulation.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Intersectio_Two_arrays {
    public static void main(String[] args){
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
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int[] ans=new int[Math.min(n,m)];
        int i=0;
        int j=0;
        int k=0;
        while(i<nums1.length && j<nums2.length){
            if(nums1[i]==nums2[j]){
                if(k==0 || ans[k-1]!=nums1[i]){
                    ans[k]=nums1[i];
                    k++;
                }
                i++;
                j++;
            }
            else if(nums1[i]<nums2[j]){
                i++;
            }
            else{
                j++;
            }
        }
        int[] result=Arrays.copyOf(ans, k);
        System.out.println(Arrays.toString(result));
    }
}
