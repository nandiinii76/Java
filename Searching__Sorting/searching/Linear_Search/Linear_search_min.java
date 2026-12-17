public class Linear_search_min{
    public static void main(String[] args){
        int[] arr={10,20,30,40,50,60,70,80,90,100};
        int a=linear_search(arr);
        System.out.println(a);
    }
        static int linear_search(int[] arr){
            if(arr.length==0){
                return -1;
            }
            int min=arr[0];
            for(int i=0;i<arr.length;i++){
                if(arr[i]<min){
                    min=arr[i];
                }
            }
            return min;
        }
}
    
