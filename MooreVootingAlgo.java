public class MooreVootingAlgo {
    public static void main(String[] args) {
        int arr [] = {2,2,1,1,1,2,2};
        int count = 0;
        int candidate = 0;

        for(int i=0; i< arr.length ; i++){
            if(count == 0){
                candidate= arr[i];
            }

            count += (candidate == arr[i]) ? 1 : -1;
        }
        System.out.println(count + " "+ candidate);
    }
}
