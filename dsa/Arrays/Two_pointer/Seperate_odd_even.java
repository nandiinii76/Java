import java.util.Scanner;
public class Seperate_odd_even {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int[] abc=Even_Odd(arr);
        for(int i=0;i<arr.length;i++){
             System.out.print(abc[i]+" ");
        }
    }
        public static int[] Even_Odd(int[] arr){
            int[] ans=new int[arr.length];
            int even=0;
            int odd=arr.length-1;
            for(int i=0;i<arr.length;i++){
                if(arr[i]%2==0){
                    ans[even]=arr[i];
                    even++;
                }
                else{
                    ans[odd]=arr[i];
                    odd--;
                }
            }
            return ans;
        }
}
