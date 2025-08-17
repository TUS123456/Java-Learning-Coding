import java.util.*;

public class QuickSort {

    static int arrangeElementInArray(ArrayList<Integer> arr , int low , int high){
        int pivot = arr.get(low);
        int left = low-1;
        int right = high+1;

        while (true) {
            do{
                left++;
            }while(left < arr.size() && arr.get(left) < pivot);

            do{
                right--;
            }while(right >= 0 && pivot < arr.get(right));

            if(left >= right){
                return right;
            }
            Collections.swap(arr, left, right);
        }

    }

    static void ApplyQuickSort( ArrayList<Integer> arr , int low , int high){
        if(low < high){
            int pivotIndex = arrangeElementInArray(arr , low , high);


            ApplyQuickSort(arr , low , pivotIndex);
            ApplyQuickSort(arr, pivotIndex+1, high);

        }
    }
    public static void main(String[] args) {
          ArrayList<Integer> arr = new ArrayList<>();
        arr.add(7);
        arr.add(3);
        arr.add(1);
        arr.add(6);
        arr.add(8);
        arr.add(5);
        arr.add(2);
        System.out.println(arr.size());

        System.out.println("Original Array: " + arr);
        ApplyQuickSort(arr, 0, arr.size() - 1);
        System.out.println("Sorted Array: " + arr);
    }
}
