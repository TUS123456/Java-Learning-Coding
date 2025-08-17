public class LargestSubArray {
    public int findgreatesSubArray(int[] arr, int N, int K) {
        int len = 0;
        for(int i=0 ; i <N; i++){
            int sum=0;
            for(int j=i; j < N; j++){
                sum += arr[j];
                if(sum == K){
                    len = Math.max(len , j-i+1);
                }
            }
        }
        return len;
    }

    public static void main(String[] args) {
        int[] arr = {2,3,5,1,9};
        int N = 5;
        int K = 10;

        LargestSubArray obj = new LargestSubArray();
        int len = obj.findgreatesSubArray(arr, N, K);
        System.out.println("Length: " + len);
    }
}