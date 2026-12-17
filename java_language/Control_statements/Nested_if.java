import java.util.Scanner;
public class Nested_if {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter age: ");
        int age=sc.nextInt();
        boolean Id=true;
        if(age>=18){
            if(Id){
                System.out.println("Entry allowed");
            }
        }
    }
    
}
