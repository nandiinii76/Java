import java.util.ArrayDeque;
import java.util.Deque;
public class deque {
    public static void main(String[] args) {
        Deque<Integer> deque=new ArrayDeque<>();
        deque.add(12);
        deque.add(14);
        deque.add(16);
        deque.addLast(89);
        deque.remove(16);
        deque.removeLast();
        System.out.println(deque);
    }
}
