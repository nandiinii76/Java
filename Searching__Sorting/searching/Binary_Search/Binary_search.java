package Binary_Search;
import java.util.Arrays;
import java.util.Scanner;
public class Binary_search {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int target=sc.nextInt();
        int low=0;
        int high=arr.length-1;
        int index=-1;
        boolean found=false;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                found=true;
                index=mid;
                break;
            }
            else if(arr[mid]<target){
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
