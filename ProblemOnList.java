class Node{
    int data;
    Node next=null;

    Node(int data){
        this.data=data;
    }
}

class Solution{
    Node head;
    void initNodeAtFirst(int data){
        if(head==null){
            head=new Node(data);
        }else{
            Node temp = head;
            head = new Node(data);
            head.next=temp;
        }
    }
    void updateInitializeAtFirstMethod(int data){
        Node newNode = new Node(data);
        newNode.next=head;
        head=newNode;
    }

     void printList(){
        if(head == null) return;

       Node temp = head;
       while (temp != null) {
        System.out.println(temp.data);
        temp=temp.next;
       }
    }
    int calculateLength(){
        Node temp=head;
        int count=0;
        if(temp== null){
            return 0;
        }else{
            while(temp != null){
                temp=temp.next;
                count++;
            }
        }
        return count;
        
    }
    int getElementAtPlace(int index) {
    if (head == null) return -1;

    int count = 0;
    Node temp = head;
    while (temp != null) {
        if (count == index) {
            return temp.data;
        }
        count++;
        temp = temp.next;
    }
    return -1;
}
   int SearchInList(int val) {
    int start = 0;
    int end = calculateLength() - 1;

    while (start <= end) {
        int mid = start + (end - start) / 2;
        int midVal = getElementAtPlace(mid);

        if (midVal == val) {
            return mid;
        } else if (midVal > val) {
            end = mid - 1;
        } else {
            start = mid + 1;
        }
    }

    return -1;
}
    }
public class ProblemOnList {
    public static void main(String[] args) {
        Solution obj=new Solution();
        obj.updateInitializeAtFirstMethod(15);
        obj.printList();

        obj.updateInitializeAtFirstMethod(10);
        obj.printList();


        obj.updateInitializeAtFirstMethod(5);
        obj.printList();

       System.out.println( obj.SearchInList(15));
    }

}
