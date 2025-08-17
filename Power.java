public class Power {

    public static double  solution(double x ,double n){
        if(n==0){
            return 1;
        }
        System.out.println(x + " "+ n);
        return x * solution(x, n-1);
    }
    public static void main(String[] args) {
        double x =2.0000;
       double n = -200000000;
        if(n < 0){
          double result = solution(x , -1 * n);
          System.out.println(1/result);
        }
        // System.out.println(solution(x,n));
    }
}
