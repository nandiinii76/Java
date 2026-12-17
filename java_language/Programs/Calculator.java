import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the first value: ");
        int a=sc.nextInt();
        System.out.print("Enter the second value: ");
        int b=sc.nextInt();
        System.out.print("Enter operator: ");
        String operator=sc.next();
        switch(operator){
            case "+":
                System.out.println("Addition: "+(a+b));
                break;
            case "-":
                System.out.println("Subtraction: "+(a-b));
                break;
            case "*":
                System.out.println("Multiplication: "+(a*b));
                break;
            case "%":
                System.out.println("Remainder: "+(a%b));
                break;
            case "/":
                if(b!=0){
                    System.out.println("Division: "+(a/b));
                }
                else{
                    System.out.println("Cannot calculate with zero");
                }
                break;
            default:
                System.out.print("Invalid");
            
        } 
        sc.close();
    }
}
