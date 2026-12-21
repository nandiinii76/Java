import java.util.Scanner;
public class Linear_search{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        Linear(arr,target);
    }
    public static void Linear(int[] arr,int target){
        int index=-1;
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                index=i;
                found=true;
                break;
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