import java.util.Scanner;
public class Reverse_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int r=Rev(arr,0);
        System.out.println(r);
    }
    public static void Rev(int[] arr,int index){
        if(index<0){
            return;
        }
        index=arr.length-1;
        arr[0]=arr[index];
        index--;


    }
    
}
