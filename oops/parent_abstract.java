public abstract class parent_abstract{
    int age;
    abstract void car();
    abstract void bike();
    static void hello(){
        System.out.println("Hola");
    }
    void city(){
        System.out.println("New york");
    }
}
class Son extends parent_abstract{
    Son(int age){
        this.age=age;
        System.out.println("Son age is "+age);
    }
    void car(){
        System.out.println("MY FAVOURITE CAR IS BMW");
    }
    void bike(){
        System.out.println("MY FAVOURITE BIKE IS ROYAL ENFEILD");
    }
    void city(){
        super.city();
    }
}
class Daughter extends parent_abstract{
    Daughter(int age){
        this.age=age;
        System.out.println("Daughter age is "+age);
    }
    void car(){
        System.out.println("MY FAVOURITE CAR IS AUDI");
    }
    void bike(){
        System.out.println("MY FAVOURITE BIKE IS HARLEY DAVIDSON");
    }
}
class abstract_class{
    public static void main(String[] args) {
        Son son=new Son(20);
        son.car();
        son.bike();
        son.city();
        Daughter daughter=new Daughter(23);
        daughter.car();
        daughter.bike();
        parent_abstract.hello();
    }
}
