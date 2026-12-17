public class Print_n_1 {
    public static void main(String[] args) {
        Print(5);
    }
    public static int Print(int n){
        if(n==0){
            return 0;
        }
        System.out.println(n);
        return Print(n-1);
    }
}
