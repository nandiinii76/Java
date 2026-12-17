package Arrays;
import java.util.Scanner;
public class Array_traversal_For_each {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i:arr){
            System.out.println(i);
        }
    }
    
}
