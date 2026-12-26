import java.util.Scanner;
public class Binary_search{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        int ans=Search(arr,target,0,arr.length-1);
        System.out.println(ans);
    }
    static int Search(int[] arr,int target,int low,int high){
        if(low>high){
            return -1;
        }
        int mid=low+(high-low)/2;
        if(arr[mid]==target){
            return mid;
        }
        if(target<arr[mid]){
            return Search(arr,target,low,mid-1);
        }
        return Search(arr,target,mid+1,high);
    }
}