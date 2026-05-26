package ds1;

class pnode{
    String name;
    int priorityLevel;
    pnode(String s,int x){
        this.name=s;
        this.priorityLevel=x;
    }
}

public class priorityQueue { // A normal priority queue to hold the sequence as a tree
    pnode[] a;
    int len_of_priorityQueue;
    public void shiftDown(int parent){ // To find the right position in the subtree
        int child=2*parent+1;
        while(child<len_of_priorityQueue){
            if(child+1<len_of_priorityQueue&&a[child].priorityLevel<a[child+1].priorityLevel)
                child++; // Select the child with higher prioritylevel
            if(a[parent].priorityLevel>=a[child].priorityLevel)
                break; // The situation that satisfying the priorityQueue
            else{
                pnode tmp=a[parent]; // Swap the parent node and the child node
                a[parent]=a[child];
                a[child]=tmp;
                parent=child; // Continue trying
                child=2*child+1;
            }
        }
    }
    public void shiftUp(int child){ // To find the right position in the tree
        int parent=(child-1)/2;
        while(child>0){
            if(a[parent].priorityLevel>=a[child].priorityLevel)
                break;
            else{
                pnode tmp=a[parent];
                a[parent]=a[child];
                a[child]=tmp;
                child=parent;
                parent=(parent-1)/2;
            }
        }
    }
    public void append(String s,int x){ // Add a new node into the priorityQueue
        a[len_of_priorityQueue++]=new pnode(s,x);
        shiftUp(len_of_priorityQueue-1);
    }
    public String pop(){ // Delete the root node of the priorityQueue
        String s=a[0].name;
        a[0]=a[--len_of_priorityQueue];
        shiftDown(0);
        return s;
    }
    priorityQueue(){
        this.a=new pnode[1000];
        this.len_of_priorityQueue=0;
    }
}