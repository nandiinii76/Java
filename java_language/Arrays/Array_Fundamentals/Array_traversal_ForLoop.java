package Arrays;
import java.util.Scanner;
public class Array_traversal_ForLoop {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.print("Enter array elements: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        System.out.println("        ");
        for(int i=arr.length-1;i>=0;i--){
            System.out.println(arr[i]);
        }
    } 
}

