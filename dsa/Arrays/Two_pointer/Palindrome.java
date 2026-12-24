import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        Palindrome(arr);
    }
    public static void Palindrome(int[] arr){
        int i=0;
        int j=arr.length-1;
        boolean found=true;
        while(i<j){
            if(arr[i]!=arr[j]){
                found=false;
                break;
            }
            i++;
            j--;
        }
        if(!found){
            System.out.println("Not Palindrome");
        }
        else{
            System.out.println("Palindrome");
        }
    }
}
