import java.util.Scanner;
public class TwoSum_II {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        int[] ans=new int[2];
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                int sum=arr[i]+arr[j];
                if(sum==target){
                    ans[0]=i+1;
                    ans[1]=j+1;
                    break;
                }
            }
        }
        System.out.println(ans[0] + " " + ans[1]);
    }
    
}
