public class scnerio0 {
    public static int factoriel(int n){
        if(n==0) {
            return 0;
        }
        else if(n==1){
            return 1;
        }
        else {
            return n*factoriel(n-1);
        }
    }
    public static void main(String[] args){
        System.out.println(factoriel(3));
    }
}
