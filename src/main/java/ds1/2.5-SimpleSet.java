package ds1;

class NodeLL<T> {
    T data;
    NodeLL<T> next;
}

public class SimpleSet<K extends Comparable<K>> implements Set<K> {
    int size;
    NodeLL<K> head;
    SimpleSet(){
        this.size=0;
        this.head=null;
    }
    public void add(K element){
        NodeLL<K> newNode = new NodeLL<K>();
        newNode.data = element;
        newNode.next = null;
        if (head == null) {
            head = newNode;
        } else {
            NodeLL<K> curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = newNode;
        }
        size++;
    }
    public boolean exists(K element){
        NodeLL<K> cur=head;
        while(cur!=null){
            if(cur.data==element)
                return true;
            cur=cur.next;
        }
        return false;
    }
    public int size(){
        return size;
    }
}
