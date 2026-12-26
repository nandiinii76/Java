public class Print_n_to_one{
    public static void main(String[] args) {
        Print(5);
    }
    public static void Print(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.println(n);
        Print(n-1);
    }
} 