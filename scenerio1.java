public class scenerio1 {
    public static int sumDigits(int n){

        if (n<0){
            n= n*(-1);
            int sum=(n%10)+sumDigits(n/10);
            return sum;
        }
        else if(n<10){
            return n;
        }
        else {
            int sum=(n%10)+sumDigits(n/10);
            return sum ;
        }
    }
    public static void main(String[] args) {
        System.out.println(sumDigits(-615));
    }
}
