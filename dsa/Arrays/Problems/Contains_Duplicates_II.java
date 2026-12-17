import java.util.Scanner;
public class Contains_Duplicates_II {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        boolean duplicate=false;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    if(Math.abs(i-j)<=k){
                        duplicate=true;
                        break;
                    }
                }
            }
        }
        if(duplicate){
            System.out.println("True");
        }
        else{
             System.out.println("False");
        }
    }
}

