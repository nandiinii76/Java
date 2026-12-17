package Arrays.Problems;
import java.util.Scanner;
public class Count_pos_neg_zero {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int positive=0;
        int negative=0;
        int zero=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                zero++;
            }
            else if(arr[i]>0){
                positive++;
            }
            else{
                negative++;
            }
        }
        System.out.println("Zeros: "+zero);
        System.out.println("Positive: "+positive);
        System.out.println("Negative: "+negative);

    }
}

