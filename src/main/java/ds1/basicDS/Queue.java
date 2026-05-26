package ds1.basicDS;

public interface Queue {
    // Inserts methods for queues
    void enqueue(String elem);
    String dequeue();
    String front();
    String rear();
    boolean isEmpty();
    boolean isFull();
    String[] toArray();
}
