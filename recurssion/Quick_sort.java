public class Quick_sort{
    public static void main(String[] args) {
        in
    }
    static void quickSort(int[] arr, int low, int high) {
        if(low>high){
            return;
        }
        int s=low;
        int e=high;
        int m=s+(e-s)/2;
        int pivit=arr[m];

        while(s<=e){
            while(arr[s]<pivit){
                s++; 

            }
            while(arr[e]>pivit){
                e-- ; 

            }
        }

    
}
}