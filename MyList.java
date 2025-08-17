class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

class myNodeList {
    Node head;

    void addNode(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    void printList() {
        if (head == null)
            return;
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
        System.out.println();
    }

    int getTotalLength() {
        int len = 0;
        if (head == null) {
            return 0;
        } else {
            Node temp = head;
            while (temp != null) {
                len++;
                temp = temp.next;

            }
        }
        return len;
    }

    Node getNode(int index) {
        Node temp = head;
        int count = 0;

        while (temp != null) {
            if (count == index) {
                return temp;
            }
            temp = temp.next;
            count++;
        }

        return null;
    }

    int findPivotIndex(int low, int high) {
        Node pivot = getNode(low);
        int left = low - 1;
        int right = high + 1;

        while (true) {
            Node leftNode, rightNode;

            do {
                left++;
                leftNode = getNode(left);
            } while (leftNode != null && leftNode.data < pivot.data);

            do {
                right--;
                rightNode = getNode(right);
            } while (rightNode != null && rightNode.data > pivot.data);

            if (left >= right) {
                return right;
            }
            int temp = leftNode.data;
            leftNode.data = rightNode.data;
            rightNode.data = temp;
        }
    }

    void ApplyQuickSortInList(int low, int high) {
        if (low < high) {
            int pivotIndex = findPivotIndex(low, high);
            ApplyQuickSortInList(low, pivotIndex);
            ApplyQuickSortInList(pivotIndex + 1, high);
        }
    }

    void SortList() {
        int low = 0;
        int high = getTotalLength() - 1;
        ApplyQuickSortInList(low, high);
    }

}

public class MyList {
    public static void main(String[] args) {
        myNodeList lst = new myNodeList();
        lst.addNode(2);
        lst.addNode(9);
        lst.addNode(5);
        lst.addNode(7);
        lst.addNode(1);
        lst.addNode(4);
        lst.printList();
        lst.SortList();
        lst.printList();

    }
}
