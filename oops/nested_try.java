public class nested_try {
    public static void main(String[] args) {
        int a=10;
        int b=0;
        int d[]={1,2};
        try{
            try{
                 int c=a/b;
        }
        catch(Exception e){
            System.out.println("Arithmetic Exception:Divides by zero");
        }
        d[4]=80;
    }
    catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Array index out of the bound");
    }
        finally{
            System.out.println("Next code execution");
        }
    }
}
