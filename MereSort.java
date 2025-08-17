import java.util.ArrayList;

public class MereSort {
    public void merge(int [] arr , int low , int mid , int high){
        ArrayList<Integer> temp = new ArrayList<>();
        int left = low ;
        int right = mid+1;

        while(left <= mid && right <= high){
            if(arr[left] <= arr[right]){
                temp.add(arr[left]);
                left++;
            }else{
                temp.add(arr[right]);
                right++;
            }
        }

        while (left <= mid) {
            temp.add(arr[left]);
            left++;
        }

        while (right <= high) {
            temp.add(arr[right]);
            right++;
        }

        for(int i=low ; i <= high; i++){
             arr[i] = temp.get(i - low);
        }

    }

    public void mergeSort(int[] arr, int low, int high) {
        if(low < high){
                int mid = low + (high - low) / 2;
                mergeSort(arr, low, mid);
                mergeSort(arr, mid + 1, high);
                merge(arr, low, mid, high);
        }
    }
    public static void main(String[] args) {
        int n = 6;

        int [] arr = {4,2,1,6,7,5};
        MereSort sorter = new MereSort();
        sorter.mergeSort(arr , 0 , n-1);

        for(int val : arr){
            System.out.println(val);
        }
    }
}
