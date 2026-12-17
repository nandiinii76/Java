package Binary_Search.Problems;
import java.util.Scanner;
public class Search_Rotated_SortedArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        int index=-1;
        boolean found=false;
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                found=true;
                index=mid;
                break;
            }
            if(arr[low]<=arr[mid]){
                if(target>=arr[low] && target<arr[mid]){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            else{
                if(target>arr[mid] && target<=arr[high]){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
        }
        if(!found){
            System.out.println("Element not found");
        }
        else{
            System.out.println("Element found at:"+index);
        }
    }
    
}
