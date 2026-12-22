import java.util.Scanner;
public class Selection_sort_desc {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n]; 
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int[] ans=Selection(arr);
        for(int i=0;i<ans.length;i++){
            System.err.print(ans[i]+" ");
        }
    }
        public static int[] Selection(int[] arr){
            for(int i=0;i<arr.length-1;i++){
                int maxIndex=i;
                for(int j=i+1;j<arr.length;j++){
                    if(arr[j]>arr[maxIndex]){
                        maxIndex=j;
                    }
                }
                int temp=arr[i];
                arr[i]=arr[maxIndex];
                arr[maxIndex]=temp;
            }
            return arr;
        }
}