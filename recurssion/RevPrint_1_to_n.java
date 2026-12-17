public class RevPrint_1_to_n {
    public static void main(String[] args) {
        RevPrint(5);
    }
    public static void RevPrint(int n){
        if(n==0){
            return;
        }
        RevPrint(n-1);
        System.out.println(n);
        
    }
}
