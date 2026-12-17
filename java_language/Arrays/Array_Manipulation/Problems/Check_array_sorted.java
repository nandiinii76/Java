package Arrays.Array_Manipulation.Problems;
import java.util.Scanner;
public class Check_array_sorted {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        boolean sorted=true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                sorted=false;
                break;
            }
        }
        if(!sorted){
            System.out.println("UnSorted Array");
        }
        else{
            System.out.println("Sorted Array");
        }

    }
    
}
