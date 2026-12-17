public class Sorted_array {
    public static void main(String[] args) {
        int[] arr={2,4,5,7,9,10,13,16,20};
        System.out.println(Sort(arr,0));
    }

    public static boolean Sort(int[] arr,int index){
        if(index==arr.length-1){
            return true;
        }
        return arr[index]<arr[index+1] && Sort(arr,index+1);

    }
}
