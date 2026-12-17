interface Engine {
    void start();
    void stop();
}
interface Brake{
    void brake();
}
interface Media{
    void accelerate();
}
class Car implements Engine,Brake,Media{
    public void start(){
        System.out.println("I start the car");
    }
     public void stop(){
        System.out.println("I stop the car");
    }
     public void brake(){
        System.out.println("I brake the car");
    }
     public void accelerate(){
        System.out.println("I accelerate the car");
    }
}
class Bike implements Engine{
    public void start(){
        System.out.println("Bike is ready for the start");
    }
}
public class engine_interface{
    public static void main(String[] args) {
        Car car=new Car();
        car.start();
        car.stop();
        car.brake();
        car.accelerate();
        Brake a=new Car();
        a.brake();
        Bike b =new Bike();
        b.start();
    }
}
