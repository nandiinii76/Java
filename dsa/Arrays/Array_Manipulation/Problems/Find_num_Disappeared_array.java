package Arrays.Array_Manipulation.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Find_num_Disappeared_array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int[] ans=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=i){
                ans[i]=i;
            }
        }
        System.out.println(Arrays.toString(ans));
    }
}