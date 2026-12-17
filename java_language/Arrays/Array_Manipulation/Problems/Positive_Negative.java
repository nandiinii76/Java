package Arrays.Array_Manipulation.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Positive_Negative{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int[] ans=new int[arr.length];
        int pos=arr.length-1;
        int neg=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                ans[neg]=arr[i];
                neg++;
            }
            else{
                ans[pos]=arr[i];
                pos--;
            }
        }
        System.out.println(Arrays.toString(ans));
    }
}