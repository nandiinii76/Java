package Binary_Search.Problems;
import java.util.Scanner;
public class Search_insert_positon {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        boolean found=false;
        int low=0;
        int high=arr.length-1;
        int index=-1;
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
            index=low;
            System.out.println(index);
        }
        else{
            System.out.println("Element found at:"+index);
        }
    }
}
