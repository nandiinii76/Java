package Arrays.Array_Manipulation.Problems;
import java.util.Scanner;
public class Remove_element {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int val=sc.nextInt();
        int j=0;
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=val){
                arr[j]=arr[i];
                j++;
                count++;
            }
        }
        System.out.println(count);
    }
}
