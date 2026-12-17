package Java_Fundamentals;
class Ternary_operators{
    public static void main(String[] args){
        int age=20;
        String result=(age<18) ? "Eligible" : "Not Eligible";
        System.out.println(result);

        int n=-5;
        String r=(n>0) ? "Positive" : "Negative";
        System.out.println(r);

        int b=0;
        String s=(b>0) ? "Positive" : "Negative";
        System.out.println(s);

    }
}