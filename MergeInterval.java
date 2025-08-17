import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeInterval {
    public static void main(String[] args) {
        int[][] intervals = {{8,10}, {1,3}, {15,18}, {2,6}};
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(intervals,(a,b)->Integer.compare(a[0], b[0]));

        for(int []currentInterval : intervals){
            if(result.isEmpty()){
                result.add(new ArrayList<>(List.of(currentInterval[0], currentInterval[1])));
            }else{
                List<Integer> LastResultInterval = result.get(result.size()-1);
                int lastEndEle = LastResultInterval.get(1);

                if(currentInterval[0] < lastEndEle){
                    LastResultInterval.set(1, Math.max(currentInterval[1], lastEndEle));
                }else{
                    result.add(new ArrayList<>(List.of(currentInterval[0], currentInterval[1])));
                }
            }
        }
        
    }
}
