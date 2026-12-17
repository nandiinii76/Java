public class Linear_search_string{
    public static void main(String[] args){
        String str="ISHANT";
        char target='H';
        boolean a=linear_search(str,target);
        System.out.println(a);
    }
        static boolean linear_search(String str,char target){
            if(str.length()==0){
                return false;
            }
        for(int i=0;i<str.length();i++){
             if(target==str.charAt(i)){
                return true;
                }
        }
            return false;
        }
}
    
