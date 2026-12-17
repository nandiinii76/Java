public class Reverse_a_num {
    static int sum = 0;
    public static void main(String[] args) {
        Reverse(1342);
        System.out.println(sum);
    }
    public static void Reverse(int n) {
        if (n == 0) {
            return;
        }
        int rem=n%10;
        sum = sum*10+rem;
        Reverse(n/10);
    }
}
    

