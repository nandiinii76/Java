package Arrays.Problems;
import java.util.Scanner;
public class Linear_search {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        boolean flag=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                flag=true;
                System.out.println("Index found: "+i);
                break;
            }
        }
        if(!flag){
            System.out.println("Index not found.");
        }
    }
}



        


    

