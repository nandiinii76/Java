 class A{
    public interface NestedInterface{
        boolean isOdd(int num);
    }
}
 class B implements A.NestedInterface{
    public boolean isOdd(int num){
        return(num & 1)==1;
    }
}
public class nested_interface {
    public static void main(String[] args) {
        B obj=new B();
        System.out.println(obj.isOdd(5));
    }
    
}
