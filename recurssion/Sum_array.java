import java.util.Scanner;
public class Sum_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int r=Sum(arr,0);
        System.out.print(r);
    }
    static int sum=0;
    static int Sum(int[]arr,int index){
        if(index==arr.length){
            return 0;
        }
        return arr[index]+Sum(arr,index+1);
    }
}
