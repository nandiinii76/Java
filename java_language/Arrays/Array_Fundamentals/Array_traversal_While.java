package Arrays;
import java.util.Scanner;
public class Array_traversal_While {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int i=0;
        while(i<arr.length){
            System.out.println(arr[i]);
            i++;
        }
    } 
}
