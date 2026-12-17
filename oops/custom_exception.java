public class custom_exception extends Exception{
    custom_exception(String name){
        super(name);
    }
}
 class custom_exceptione_example {
    public static void main(String[] args) {
        int a=0;
        int b=10;
        try {
            String name="Kunal";
            if(name.equals("Kunal")){
                throw new custom_exception("Name is Kunal");
            }
        } catch (custom_exception e){
            System.out.println(e);
        }
        finally{
            System.out.println("Next code execution");
        }
    }
    
}

