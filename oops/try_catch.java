public class try_catch {
    public static void main(String[] args) {
        int a=0;
        int b=10;
        try {
            int c=b/a;
        } catch (ArithmeticException e) {
            System.out.println(e);
        }
        finally{
            System.out.println("Next code execution");
        }
    }
    
}
