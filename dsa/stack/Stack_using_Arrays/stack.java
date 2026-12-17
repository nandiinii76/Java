import java.util.Stack;
public class stack {
    public static void main(String[] args) {
        Stack<Integer> stack=new Stack<>();
        stack.push(12);
        stack.push(20);
        stack.push(45);
        stack.push(80);
        stack.push(67);
        System.out.println(stack.size());
        System.out.println(stack.search(20));
        stack.push(72);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop()); 
    }
}
