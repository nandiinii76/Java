import java.util.Arrays;
import java.util.Scanner;
public class Second_smallest_element {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        boolean found=false;
        int i=arr[0];
        for(int j=1;j<arr.length;j++){
            if(arr[j]>i){
                found=true;
                i=arr[j];
                break;
            }
        }
    if(found){
        System.out.println(i);
    }
    else{
        System.out.println("Second Smallest element not found");
    }
    }
}
