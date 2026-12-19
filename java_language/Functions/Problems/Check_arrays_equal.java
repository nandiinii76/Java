import java.util.Scanner;
public class Check_arrays_equal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int[] arr1=new int[n1];
        for (int i=0;i<arr1.length;i++) {
            arr1[i] = sc.nextInt();
        }
        int n2=sc.nextInt();
        int[] arr2=new int[n2];
        for (int i=0; i<arr2.length;i++) {
            arr2[i]=sc.nextInt();
        }
        boolean ans =areEqual(arr1,arr2);
        System.out.println(ans);
    }
    public static boolean areEqual(int[] arr1,int[] arr2) {
        if (arr1.length!=arr2.length) {
            return false;
        }
        for (int i=0; i<arr1.length;i++) {
            if (arr1[i]!=arr2[i]) {
                return false;
            }
        }
        return true;
    }
}
