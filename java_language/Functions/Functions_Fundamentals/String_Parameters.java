package Functions;
import java.util.Scanner;
public class String_Parameters {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter name:");
        String name=sc.next();
        String ans=greet(name);
        System.out.println(ans);   
    }
    static String greet(String name){
        String s="Hello "+name;
        return s;
    }
}
