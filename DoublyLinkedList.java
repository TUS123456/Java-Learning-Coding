class Node  {
    int data;
    Node prev;
    Node next;

    Node(int data){
        this.data=data;
        this.prev=null;
        this.next=null;
    }
}

class DoublyList {
    Node head;
    
    void addNode(int data){
        if(head == null){
            head=new Node(data);
        }else{
            Node temp=head;
            while(temp.next != null){
                temp=temp.next;
            }
            temp.next = new Node(data);
        }
    }
    void printList(){
        if(head == null) return;

        System.out.println(head.data);
        head=head.next;
        printList();
    }

    void ReverSeList(){
        if(head==null) return;


        Node current = head;
        Node prev=null;

        while(current != null){
            Node next = current.next;
            

        }
    }
    
}
public class DoublyLinkedList {
   public static void main(String[] args) {
    DoublyList lst = new DoublyList();
    lst.addNode(1);
    lst.addNode(2);
    lst.addNode(5);
    lst.printList();

   }

}
