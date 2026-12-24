import java.util.Scanner;
public class First_Last_element {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int i=0;
        int j=arr.length-1;
        System.out.print(arr[i]+" ");
        System.out.print(arr[j]);
    }
}
