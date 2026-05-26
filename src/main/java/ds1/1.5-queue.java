package ds1;

class node{
    String name;
    node next;
    node(String s){
        this.name=s;
    }
}

public class queue {
    node head,tail;
    int len_of_queue;
    public void append(String s){
        node newnode=new node(s);
        if(head==null)
            head=tail=newnode;
        else{
            tail.next=newnode;
            tail=newnode;
        }
        len_of_queue++;
    }
    public String pop(){
        String s=head.name;
        head=head.next;
        len_of_queue--;
        return s;
    }
    queue(){
        this.head=this.tail=null;
        this.len_of_queue=0;
    }
}
