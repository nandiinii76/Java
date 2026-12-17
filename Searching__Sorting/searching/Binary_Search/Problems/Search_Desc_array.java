package Binary_Search.Problems;
import java.util.Scanner;
public class Search_Desc_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        int low=0;
        int high=arr.length-1;
        int index=-1;
        boolean found=false;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                index=mid;
                found=true;
                break;
            }
            else if(arr[mid]>target){
                low=mid+1;
            }
            else{
                high=mid-1;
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
