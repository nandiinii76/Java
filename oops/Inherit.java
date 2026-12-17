class Box {
    double l;
    double w;
    double h;
    public Box(double l,double w,double h){
        this.l=l;
        this.w=w;
        this.h=h;
    }
    void volume(){
        System.out.println("Volume: "+l*w*h);
    }
}
public class Inherit{
    public static void main(String[] args) {
        Box a=new Box(10,20,30);
        System.out.println("Length:"+a.l+" Width:"+a.w+" Height:"+a.h);
        a.volume();
    }
}


