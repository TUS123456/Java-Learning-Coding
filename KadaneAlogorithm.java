public class KadaneAlogorithm {
    public static void main(String[] args) {
        int [] arr = {-2,1,-3,4,-1,2,1,-5,4};
        int maxii = Integer.MIN_VALUE;
        int sum =0;
        for(int i = 0;  i < arr.length; i++){
            sum += arr[i];

            if(sum > maxii){
                maxii= sum;
            }

            if(sum < 0){
                sum = 0; 
            }
        }
        System.out.println(maxii);
    }   
}
