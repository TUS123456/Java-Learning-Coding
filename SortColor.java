import java.util.ArrayList;

public class SortColor {


    public ArrayList<Integer> applyMergeSort(int[] arr, int left, int right) {
        if (left == right) {
            ArrayList<Integer> singleElement = new ArrayList<>();
            singleElement.add(arr[left]);
            return singleElement;
        }

        int mid = left + (right - left) / 2;
        ArrayList<Integer> leftPart = applyMergeSort(arr, left, mid);
        ArrayList<Integer> rightPart = applyMergeSort(arr, mid + 1, right);

        return mergeTwoLists(leftPart, rightPart);
    }
    public ArrayList<Integer> mergeTwoLists(ArrayList<Integer> left, ArrayList<Integer> right) {
        ArrayList<Integer> merged = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i) <= right.get(j)) {
                merged.add(left.get(i));
                i++;
            } else {
                merged.add(right.get(j));
                j++;
            }
        }

        while (i < left.size()) {
            merged.add(left.get(i));
            i++;
        }

        while (j < right.size()) {
            merged.add(right.get(j));
            j++;
        }

        return merged;
    }
    public ArrayList<Integer> sortColor(int[] arr) {
        return applyMergeSort(arr, 0, arr.length - 1);
    }
    public static void main(String[] args) {
        int[] arr = {2, 0, 2, 1, 1, 0};
        SortColor sorter = new SortColor();
        ArrayList<Integer> sortedArray = sorter.sortColor(arr);

        System.out.println("Sorted Array: " + sortedArray);
    }
}
