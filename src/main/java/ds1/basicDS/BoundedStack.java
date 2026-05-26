package ds1.basicDS;

public class BoundedStack implements Stack{
    private int size;
    String[] slots;
    public BoundedStack(int N) {
        slots = new String[N];
        size = 0;
    }
    public void push(String elem) {
        if (size == slots.length) {
            throw new RuntimeException("Stack is full");
        }
        slots[size] = elem;
        size++;
    }
    public String pop() {
        if (size == 0) {
            throw new RuntimeException("Stack is empty");
        }
        String elem = slots[size-1];
        size--;
        return elem;
    }

    public int size() {
        return size;
    }

    public int getCapacity(){
        return slots.length;
    }

    public boolean isEmpty(){
        return size == 0;
    }
}
