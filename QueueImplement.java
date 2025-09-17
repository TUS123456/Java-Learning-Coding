import java.util.ArrayList;
import java.util.List;

class Queue {
    private List<Integer> que = new ArrayList<>();
    private int capacity;

    public Queue(int capacity) {
        this.capacity = capacity;
    }

    // Enqueue
    void push(int ele) {
        if (que.size() < capacity) {
            que.add(ele);
        } else {
            System.out.println("Queue Overflow...");
        }
    }

    // Dequeue
    int pop() {
        if (!que.isEmpty()) {
            return que.remove(0);
        } else {
            System.out.println("Queue Underflow...");
            return -1;
        }
    }

    int peek() {
        if (!que.isEmpty()) {
            return que.get(0);
        } else {
            System.out.println("Queue is empty...");
            return -1;
        }
    }

    // Optional: show current size
    int size() {
        return que.size();
    }
}

public class QueueImplement {
    public static void main(String[] args) {
        Queue que = new Queue(5);

        que.push(45);
        que.push(30);
        que.push(15);

        System.out.println(que.pop()); 
        System.out.println(que.pop()); 
        System.out.println(que.pop()); 
        System.out.println(que.pop()); 
    }
}
