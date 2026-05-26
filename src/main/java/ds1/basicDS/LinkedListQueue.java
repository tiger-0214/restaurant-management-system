package ds1.basicDS;

class Node {
    String data;
    Node next;
    Node(String data) {
        this.data = data;
    }
}
public class LinkedListQueue implements Queue{
    Node head;
    Node tail;
    int size;
    public LinkedListQueue() {
        head = null;
        tail = null;
        size = 0;
    }

    public void enqueue(String elem) {
        Node newNode = new Node(elem);
        if (head == null) {
            head = newNode;
            tail = newNode;
        }
        else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }
    public String dequeue() {
        if (head == null) {
            throw new RuntimeException("Queue is empty");
        }
        String elem = head.data;
        head = head.next;
        size--;
        return elem;
    }
    public String front() {
        if (head == null) {
            throw new RuntimeException("Queue is empty");
        }
        return head.data;
    }
    public String rear() {
        if (head == null) {
            throw new RuntimeException("Queue is empty");
        }
        return tail.data;
    }
    public boolean isEmpty() {
        return head == null;
    }
    public boolean isFull() {
        return false;
    }

    public int size() {
        return size;
    }

    public String[] toArray(){
        String[] queueAsArray = new String[size];
        int i = 0;
        Node currNode = head;
        while(currNode != null){
            queueAsArray[i] = currNode.data;
            currNode = currNode.next;
            i++;
        }
        return queueAsArray;
    }

}
