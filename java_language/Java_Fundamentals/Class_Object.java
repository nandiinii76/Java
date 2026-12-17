package Java_Fundamentals;
class Student{
    String name="Ram";
    int age=20;

}
public class Class_Object{
    public static void main(String[] args) {
        Student a=new Student();
        System.out.println(a.name);
        System.out.println(a.age);
    }
}
