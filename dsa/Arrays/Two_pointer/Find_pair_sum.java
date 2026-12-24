import java.util.Scanner;
public class Find_pair_sum{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        Sum(arr,target);
    }
    public static void Sum(int[]arr,int target){
        int sum=0;
        int i=0;
        int j=arr.length-1;
        while(i<j){
            sum=arr[i]+arr[j];
            if(sum==target){
                System.out.print("Pair found");
                return;
            }
            else if(sum<target){
                i++;
            }
            else{
                j--;
            }
        }
        System.out.println("Pair not found");
    }
}