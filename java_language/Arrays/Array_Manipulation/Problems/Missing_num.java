package Arrays.Array_Manipulation.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Missing_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        boolean found=false;
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=i){
                found=true;
                System.out.print(i);
                break;
            }
        }
        if(!found){
            System.out.println(arr.length);
        }
    }
}

