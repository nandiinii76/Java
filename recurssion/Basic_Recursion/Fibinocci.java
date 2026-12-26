public class Fibinocci{
    public static void main(String[] args) {
        int ans=Fib(7);
        System.out.print(ans);
    }
    public static int Fib(int n){
        if(n<2){
            return n;
        }
        return Fib(n-1)+Fib(n-2);
    }
}