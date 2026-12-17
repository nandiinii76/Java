package Java_Fundamentals;

public class Type_casting {
    public static void main(String args[]){
        System.out.println((int) 9.8);
        System.out.println((int) 4.2);
        System.out.println((double) 10);


        int a = 5;
        double b = 2;
        int result = (int) (a / b);
        System.out.println(result);

        int x = 9;
        int y = 2;
        System.out.println((double) (x / y)); //operatin first then conversion
        System.out.println((double) x / y);   //conversion first and then operation
    }
}
