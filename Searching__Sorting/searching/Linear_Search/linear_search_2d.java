import java.util.Arrays;

public class Linear_search_2d{
    public static void main(String[] args){
        int[][] arr={{10,20,30},
        {40,50,60},
        {70,80,90,},
        {100,110,120}
         };
        int target=80;
        int[] a=linear_search(arr,target);
        System.out.println(Arrays.toString(a));
    }
        static int[] linear_search(int[][] arr,int target){
            if(arr.length==0){
                return new int[]{-1,-1};
            }
            for(int i=0;i<arr.length;i++){
                for(int j=0;j<arr[i].length;j++){
                    if(arr[i][j]==target)
                        return new int[]{i,j};
                } 
            }
            return new int[]{-1,-1};
        }
}
    
