public class static_block{
    static int a=4;
    static int b;
    static {
        System.out.println("I am static block");
        b=a*5;
    }
    public static void main(String[] args) {
        static_block s=new static_block();
        System.out.println(static_block.a+" "+static_block.b);

    }   
}
