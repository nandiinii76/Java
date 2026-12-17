package Binary_Search.Problems;
import java.util.Scanner;
public class Floor_of_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        int index=-1;
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]<=target){
                index=arr[mid];
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        System.out.println(index);
    }
}
