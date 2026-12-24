import java.util.Scanner;
public class Count_element {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int ans=Count(arr);
        System.out.println(ans);
    }
    public static int Count(int[] arr){
        int count=0;
        for(int i=0;i<arr.length-1;i++){
            int j=i+1;
            if(arr[i]==arr[j]){
                count++;
            }
        }
        return count;
    }
}
