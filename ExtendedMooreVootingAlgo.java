public class ExtendedMooreVootingAlgo {
    public static void main(String[] args) {
        int arr [] = {3,2,3};
        int count1=0 , count2=0;
        Integer candidate1=Integer.MIN_VALUE, candidate2=Integer.MIN_VALUE;

        for(int val: arr){
            if(val == candidate1){
                count1++;
            }else if(val==candidate2){
                count2++;
            }else if(count1==0){
                candidate1=val;
                count1=1;
            }else if(count2==0){
                candidate2=val;
                count2=1;
            }else{
                count1--;
                count2--;
            }
        }

        System.out.println("Candidate 1: " + candidate1 + ", Count1: " + count1);
        System.out.println("Candidate 2: " + candidate2 + ", Count2: " + count2);

     }    
}
