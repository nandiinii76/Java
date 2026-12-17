public class linear_search_array{
    public static void main(String[] args){
        int[] arr={10,20,30,40,50,60,70,80,90,100};
        int target=80;
        int a=linear_search(arr,target);
        System.out.println(a);
    }
        static int linear_search(int[] arr,int target){
            if(arr.length==0){
                return -1;
            }
            for(int i=0;i<arr.length;i++){
                int element=arr[i];
                if(element==target){
                    return i; 
                }
            }
            return -1;
        }
}
    
