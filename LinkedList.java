class Node   {
    int data;
    Node next=null;

    Node(int data){
        this.data = data;
        this.next=null;
    }
}

class List {
    Node head;
    int count=0;

    public void add(int data){
        if(head==null){
            head=new Node(data);
        }else{
            Node temp=head;
            while(temp.next != null){
                temp=temp.next;
            }
            count=count+1;
            temp.next = new Node(data);
        }
    }

    public void biuldCircularList(){
        if(head==null) return;
        Node temp=head;
        while(temp.next != null){
            temp=temp.next;
        }
        temp.next=head;
    }

    public void printCircularList(){
        if(head==null) return;

        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }

    public void reverseList(){
        if(head == null) return;

        Node prev = null;
        Node current=head;

        while(current != null){
           Node next = current.next;
           current.next= prev;
           prev = current;
           current=next;
        }
        head=prev;
    }

}

public class LinkedList {
    
    public static void main(String[] args) {
        List list = new List();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);

    
    //    list.biuldCircularList();
      list.printCircularList();
      list.reverseList();
      System.out.println();
      list.printCircularList();
    }
}
