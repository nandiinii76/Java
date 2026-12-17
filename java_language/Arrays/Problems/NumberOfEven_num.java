import java.util.Scanner;
public class NumberOfEven_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int count=0;
        for(int i=0;i<arr.length;i++){
            String s=String.valueOf(arr[i]);
            if(s.length()%2==0){
                count++;
            }
        }
         System.out.println(count);
    }
}
    
