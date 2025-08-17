import java.util.ArrayList;

public class Union {

    public static ArrayList<Integer> findUnion(int[] arr1, int[] arr2, int n, int m) {
        ArrayList<Integer> union = new ArrayList<>();
        int start1 = 0, start2 = 0;

        while (start1 < n && start2 < m) {
            if (arr1[start1] < arr2[start2]) {
                if (union.size() == 0 || union.get(union.size() - 1) != arr1[start1]) {
                    union.add(arr1[start1]);
                }
                start1++; 
            } else if (arr1[start1] > arr2[start2]) {
                if (union.size() == 0 || union.get(union.size() - 1) != arr2[start2]) {
                    union.add(arr2[start2]);
                }
                start2++; 
            } else {
                if (union.size() == 0 || union.get(union.size() - 1) != arr1[start1]) {
                    union.add(arr1[start1]);
                }
                start1++;
                start2++;
            }
        }

        while (start1 < n) {
            if (union.get(union.size() - 1) != arr1[start1]) {
                union.add(arr1[start1]);
            }
            start1++;
        }

        while (start2 < m) {
            if (union.get(union.size() - 1) != arr2[start2]) {
                union.add(arr2[start2]);
            }
            start2++;
        }

        return union;
    }

    public static void main(String[] args) {
        int n = 10, m = 7;
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] arr2 = {2, 3, 4, 4, 5, 11, 12};
        ArrayList<Integer> union = findUnion(arr1, arr2, n, m);

        for (int val : union) {
            System.out.println("val: " + val);
        }
    }
}
