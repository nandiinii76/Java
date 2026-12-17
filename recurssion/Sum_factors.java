public class Sum_factors {
    public static void main(String[] args) {
        Sum_Fact(12);
        System.out.println(sum);
    }
    static int sum=0;
    public static void Sum_Fact(int n){
        if(n==0){
            return;
        }
        for(int i=1;i<=n;i++){
            if(n%i==0){
                sum=sum+i;
            }
        }
    }
}
    

