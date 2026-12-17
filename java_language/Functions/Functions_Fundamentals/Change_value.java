package Functions;
import java.util.Arrays;
public class Change_value {
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10,12};
        Change(arr);
        System.out.println(Arrays.toString(arr));
    
}
public static void Change(int[] nums){
    nums[0]=99;
}
}
