public class scenerio2 {
    public static long power(long base, int exp){
        if(exp==0){
            return 1;
        }
        else{
            long x=base * power(base,exp-1);
            return  x;
        }
    }
    public static void main(String[] args) {
        System.out.println(power(2,4));
    }
}
