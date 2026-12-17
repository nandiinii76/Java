public class Product_of_digits {
    public static void main(String[] args) {
        System.out.println(Product(234));
        
    }
    public static int Product(int n){
        if(n==0){
            return 1;
        }
        return (n%10)*Product(n/10);
    }
}
