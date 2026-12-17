class Numbers{
    int sum(int a,int b){
        return a+b;
    }
    int sum(int a,int b,int c){
        return a+b+c;
    }
}
public class overloading {
    public static void main(String[] args) {
        Numbers a=new Numbers();
        System.out.println(a.sum(5,5));
        System.out.println(a.sum(5,5,10));
    }
    
}
