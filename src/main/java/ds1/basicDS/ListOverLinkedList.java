package ds1.basicDS;

class NodeLL<T2> {
    T2 data;
    NodeLL<T2> next;
}

public class ListOverLinkedList<T> implements Sequence<T>{
        
    // implement Sequence using LinkedList
    NodeLL<T> head;
    private int length;

    public ListOverLinkedList() {
        head = null;
        length = 0;
    }

    public LinkedListIterator<T> getIterator() {
        return new LinkedListIterator<T>(head);
    }

    public T at(int i) {
        NodeLL<T> curr = head;
        for (int j = 0; j < i; j++) {
            curr = curr.next;
        }
        return curr.data;
    }
    public int findIndex(T x){
        if(head==null)
            return -1;
        NodeLL<T> cur=head;
        int cnt=0;
        while(cur!=null&&cur.data!=x){
            cur=cur.next;
            cnt++;
        }
        if(cur==null)
            return -1;
        return cnt;
    }
    public int length() {
        return length;
    }

    public void insertAt(int i, T elem) {
        if (i == 0) {
            insertFront(elem);
        } else {
            NodeLL<T> newNode = new NodeLL<T>();
            newNode.data = elem;
            NodeLL<T> prev = findPrev(i);
            newNode.next = prev.next;
            prev.next = newNode;
            length++;
        }
    }
    private NodeLL<T> findPrev(int i) {
        NodeLL<T> curr = head;
        for (int j = 0; j < i-1; j++) {
            curr = curr.next;
        }
        return curr;
    }
    public void removeAt(int i) {
        if (i == 0) {
            removeFront();
        } else {
            NodeLL<T> prev = findPrev(i);
            prev.next = prev.next.next;
            length--;
        }
    }

    public void insertFront(T elem) {
        NodeLL<T> newNode = new NodeLL<T>();
        newNode.data = elem;
        newNode.next = head;
        head = newNode;
        length++;
    }

    public void removeFront() {
        if (head != null) {
            head = head.next;
            length--;
        }
    }
    public void insertRear(T elem) {
        NodeLL<T> newNode = new NodeLL<T>();
        newNode.data = elem;
        newNode.next = null;
        if (head == null) {
            head = newNode;
        } else {
            NodeLL<T> curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = newNode;
        }
        length++;
    }
    // insert elem in sorted order
    public void insertSorted(T elem) {
        NodeLL<T> newNode = new NodeLL<T>();
        newNode.data = elem;
        if (head == null) {
            head = newNode;
        } else {
            NodeLL<T> prev = findPrev(elem);
            if (prev == null) {
                newNode.next = head;
                head = newNode;
            } else {
                newNode.next = prev.next;
                prev.next = newNode;
            }
        }
        length++;
    }
     // Method to append another ListoverLinkedList to this list
     public void append(ListOverLinkedList<T> other) {
        NodeLL<T> curr = other.head;
        while (curr != null) {
            insertRear(curr.data);
            curr = curr.next;
        }
    }
    private NodeLL<T> findPrev(T elem) {
        NodeLL<T> curr = head;
        NodeLL<T> prev = null;
        while (curr != null && (Integer) curr.data < (Integer) elem) {
            prev = curr;
            curr = curr.next;
        }
        return prev;
    }

    public static void main(String[] args) {
        ListOverLinkedList<Integer> list = new ListOverLinkedList<Integer>();
        list.insertFront(1);
        list.insertFront(2);
        list.insertFront(3);
        list.removeAt(1);
        System.out.println(list.at(0));
        System.out.println(list.at(1));
    }

}
