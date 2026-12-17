public class Student_constructor {
    int roll_no;
    double marks;
    String name;

    public Student_constructor(int roll_no,double marks,String name) {
        this.roll_no=roll_no;
        this.marks=marks;
        this.name=name;

    }
    public static void main(String[] args) {
        Student_constructor a=new Student_constructor(1,19,"Riya");
        Student_constructor b=new Student_constructor(2,17,"Shreya");
        System.out.println(" Roll_no:"+a.roll_no+" Marks:"+a.marks+" Name:"+a.name);
        System.out.println(" Roll_no:"+b.roll_no+" Marks:"+b.marks+" Name:"+b.name);
        

    }
    
    
}
