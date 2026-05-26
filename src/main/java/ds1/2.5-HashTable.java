package ds1;

class Element{
    String key;
    int index;
    Element next;
    Element(String name,int x){
        this.key=name;
        this.index=x;
        this.next=null;
    }
}

public class HashTable {
    Element[] elem;
    String[] name;
    int size,maxsize;
    HashTable(int x){
        this.elem=new Element[x];
        this.name=new String[x];
        this.size=0;
        this.maxsize=x;
    }
    public int hash(String name){ // Compute the index of the current element in the hashtable
        return name.hashCode()%elem.length;
    }
    public boolean add(String name){
        Element newelem=elem[hash(name)];
        if(newelem==null){ // Set the element as the head element
            this.name[size]=name;
            elem[hash(name)]=new Element(name,size++);
            return true;
        }
        while(newelem.next!=null){ // Find the tail of the LinkedList
            if(newelem.key.compareTo(name)==0)
                return false;
            newelem=newelem.next;
        }
        if(newelem.key.compareTo(name)==0)
            return false;
        this.name[size]=name;
        newelem.next=new Element(name,size++); // Save as the tail
        return true;
    }
    public int findIndex(String name){
        Element newelem=elem[hash(name)];
        while(newelem!=null){
            if(newelem.key.compareTo(name)==0)
                return newelem.index;
            newelem=newelem.next;
        }
        return -1; // Return -1 if not exist such element
    }
    public boolean isFull(){
        return size==maxsize;
    }
}