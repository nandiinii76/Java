public class throw_exception{
    public static void main(String[] args) {
        int a=5;
        int b=0;
        try {
            divide(a,b);
        } 
        catch (ArithmeticException e){
            System.out.println(e);
        }
        finally{
            System.out.println("Next code execution");
        }
    }
        static int divide(int a,int b) throws ArithmeticException{
            if(b==0){
                throw new ArithmeticException("Do not divide by zero");
            }
            return a/b;
        }
}
