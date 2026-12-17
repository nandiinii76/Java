import java.util.Arrays;
import java.util.Scanner;
public class Third_max_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int count=1;
        int max=arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--){
            if(arr[i]<max){
                count++;
                max=arr[i];
            }
            if(count==3){
                System.out.println(max);
                break;
            }
        }
    }
}
