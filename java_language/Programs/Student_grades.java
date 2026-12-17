import java.util.Scanner;
public class Student_grades {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks=sc.nextInt();
        char grade;
        if(marks<0 || marks>100){
            System.out.println("Invalid marks ");
        }
        else {
            if(marks>=90 && marks<=100){
                grade='A';
            
        }
            else if(marks>=80 && marks<=89){
                grade='B';
            
        }
            else if(marks>=70 && marks<=79){
                grade='C';
        }
            else if(marks>=40 && marks<=69){
                grade='D';
        }
            else{
                grade='F';      
        }
        System.out.println("Grade: "+grade);
        }
    }
}
