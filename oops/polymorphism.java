class Shape{
    void area(){
        System.out.println("Area: area of a shape");
    }

}
class Rectangle extends Shape{
    void area(){
        System.out.println("Area: l*b");
    }
}
class Circle extends Shape{
    void area(){
        System.out.println("Area: pie*r*r");
    }
}
class Triangle extends Shape{
    void area(){
        System.out.println("Area: 0.5*b*h");
    }
}
public class polymorphism {
    public static void main(String[] args){
        Shape a =new Shape();
        Rectangle b=new Rectangle();
        Circle c=new Circle();
        Triangle d=new Triangle();
        a.area();
        b.area();
        c.area();
        d.area();
    }
}
