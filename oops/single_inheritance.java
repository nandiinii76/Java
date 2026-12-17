class Box{
    double l,b,h;
    Box(double l,double b,double h){
        this.l=l;
        this.b=b;
        this.h=h;
    }
    void volume(){
        System.out.println("volume="+l*b*h);
    }
}
class BoxWeight extends Box{
    double weight;
    BoxWeight(double l,double b,double h,double weight){
        super(l,b,h);
        this.weight=weight;
    }
    void display(){
        System.out.println("Lenght "+l+ "Breadth "+b+ "Height "+h+ "Weight "+weight);
    }
}
public class single_inheritance{
    public static void main(String[] args){
        Box A=new Box(10,10, 10);
        BoxWeight S=new BoxWeight(30, 30, 30, 30);
        A.volume();
        S.display();
    }
}