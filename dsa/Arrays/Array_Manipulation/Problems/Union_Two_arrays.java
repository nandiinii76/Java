package Arrays.Array_Manipulation.Problems;
import  java.util.Arrays;
import  java.util.Scanner;
public class Union_Two_arrays {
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
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int[] ans=new int[n+m];
        int j=0;
        for(int i=0;i<nums1.length;i++){
            if(j==0 || ans[j-1]!=nums1[i]){
                ans[j]=nums1[i];
                j++;
            }
        }
        for(int k=0;k<nums2.length;k++){
            boolean found=false;
            for(int p=0;p<j;p++){
                if(ans[p]==nums2[k]){
                    found=true;
                    break;
                }
            }
            if(!found){
                ans[j]=nums2[k];
                j++;
            }
        }
        int[] result=Arrays.copyOf(ans,j);
        Arrays.sort(result);
        System.out.println(Arrays.toString(result));
    }
}
