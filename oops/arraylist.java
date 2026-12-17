import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
public class arraylist {
    public static void main(String[] args) {
        List<Integer> list1=new ArrayList<>();
        List<Integer> list2=new LinkedList<>();
        list2.add(1);
        list2.add(2);
        list2.add(3);
        list2.add(4);
        list2.add(5);
        list2.add(6);
        System.out.println(list2);
    }
}
