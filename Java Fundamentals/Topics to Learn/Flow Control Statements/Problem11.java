public class Problem11 {
    public static void main(String[] args){
        for(int i=23;i<=57;i++){if(isEven(i)) System.out.print(i+" ");}    
    }    
    public static boolean isEven(int n){
        if(n%2==0) return true;
        else return false;
    }
}
