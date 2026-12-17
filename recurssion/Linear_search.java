public class Linear_search{
    public static void main(String args[]){
        int[] arr={3,5,1,6,0,9,2,7};
        int target=9;
        System.out.println(Search(arr,target,0));
        System.out.println(SearchIndex(arr,target,0));
    }

    public static boolean Search(int[] arr,int target,int index){
        if(index==arr.length){
            return false;
        }
        return arr[index]==target || Search(arr,target,index+1);
    }

    public static int SearchIndex(int[] arr,int target,int index){
        if(index==arr.length){
            return -1;
        }
        if(arr[index]==target){
            return index;
        }
        else{
            return SearchIndex(arr,target,index+1);
        }
    }
}
        

