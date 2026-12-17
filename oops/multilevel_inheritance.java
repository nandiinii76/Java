class Box{
    double l,w,h;
    Box(double l,double w,double h){
        this.l=l;
        this.w=w;
        this.h=h;
    }
    void volume(){
        System.out.println("volume="+l*w*h);
    }
}
class Boxweight extends Box{
    double weight;
    Boxweight(double l,double w,double h,double weight){
        super(l,w,h);
        this.weight=weight;
    }
    void show(){
        System.out.println("Lenght "+l+ "Width "+w+ "Height "+h+ "Weight "+weight);
    }
}
class Boxprice extends Boxweight{
    double p;
    Boxprice(double l,double w,double h,double weight,double p){
    super(l,w,h,weight);
    this.p=p;
    }
    void display(){
        System.out.println("Lenght: "+l+ " Width: " +w+  " Height: " +h+ " Weight: "+ weight+ " Price: " +p);
    }
}
public class multilevel_inheritance{
    public static void main(String[] args) {
        Boxprice A=new Boxprice(20,40, 60, 100, 500);
        A.display();
        A.volume();
        A.show();


    }
}