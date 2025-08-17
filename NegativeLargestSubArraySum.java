public class NegativeLargestSubArraySum {
   public static void main(String[] args) {
    int [] arr = {-1, 1, 1};
    int N = 3;
    int K = 1;
    int len=0;
    for(int i=0; i <N; i++){
        int sum = 0;
        for(int j=i; j < N; j++){
            sum += arr[i];

            if(sum == K){
                len = Math.max(len, j-1+1);
            }
        }
    }

    System.out.println("arrr" + len);
   } 
}
