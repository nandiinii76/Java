import java.util.Scanner;
public class Square_root {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=Sqrt(n);
        System.out.println(ans);
    }
    public static int Sqrt(int n){
        int low=1;
        int high=n;
        while(low<=high){
            int mid=low+(high-low)/2;
            if((long)mid*mid==n){
                return mid;
            }
            else if((long)mid*mid<n){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return high;
    }
}
