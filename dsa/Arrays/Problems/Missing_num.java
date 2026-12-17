package Arrays.Problems;
import java.util.Arrays;
import java.util.Scanner;
public class Missing_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[] arr=new int[m];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int j=0;
        for(int i=1;i<=n;i++){
            if(j<m && arr[j]==i){
                j++;
            }
            else{
                System.out.print(i+" ");
            }
        }
    }
}
