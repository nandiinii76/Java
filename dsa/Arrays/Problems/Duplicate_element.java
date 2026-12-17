package Arrays.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Duplicate_element{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        for(int i=1;i<arr.length;i++){
            if(arr[i]==arr[i-1]){
                if(i==1 || arr[i]!=arr[i-2]){
                    System.out.println(arr[i]);
                }
            }
        }
    }
}