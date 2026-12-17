public class InnerClass_static{
    static class Test{
        String name;
        public Test(String name){
            this.name=name;
        }

    }
    public static void main(String args[]){
        Test a=new Test("Kunal");
        Test b=new Test("Neha");
        Test c=new Test("Raj");
        System.out.println(a.name);
        System.out.println(b.name);
        System.out.println(c.name);
    }
    
}
