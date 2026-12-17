import java.util.Arrays;
public class bubble_sort{
    public static void main(String[] args){
        int[] arr={2,56,34,89,23,90,49,9};
        bubble_sort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void bubble_sort(int[] arr){
        int temp;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]=temp;
            }
            }
            } 
        }
    }
