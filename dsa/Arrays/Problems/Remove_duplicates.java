package Arrays.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Remove_duplicates {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int j=1;
        for(int i=1;i<arr.length;i++){
            if(arr[i]!=arr[i-1]){
                arr[j]=arr[i];
                j++;
            }
        } 
        for(int i=0;i<j;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
