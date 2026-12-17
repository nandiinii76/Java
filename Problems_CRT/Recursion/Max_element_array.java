package Recursion;
import java.util.Scanner;
public class Max_element_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int ans=Max(arr,arr[0],0);
        System.out.println(ans);
    }
    public static int Max(int[] arr,int max,int i){
        if(i==arr.length){
            return max;
        }
        if(arr[i]>max){
            return arr[i];
        }
        return Max(arr,max,i+1);
    }
}
