public class Human_static {
    int age;
    String name;
    int salary;
    Boolean marriage;
    static long population;

    public Human_static(int age, String name,int salary,Boolean marriage){
        this.age=age;
        this.name=name;
        this.salary=salary;
        this.marriage=marriage;
        Human_static.population+=1;
    }

    public static void main(String[] args) {
        Human_static a=new Human_static(26, "Vaahin", 90000, false);
        Human_static b=new Human_static(29, "Rihaan", 70000, true);
        Human_static c=new Human_static(22, "Shreyas", 100000, false);
        Human_static d=new Human_static(34, "Raj", 200000, true);
        Human_static e=new Human_static(20, "Nikhil", 10000, false);
        System.out.println(Human_static.population);
        
    }

}


    
