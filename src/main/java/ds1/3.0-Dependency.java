package ds1;

class Dnode{ // Record a dependency
    String prerequisite;
    String dependent;
    Dnode next;
    Dnode(String p,String d){
        this.prerequisite=p;
        this.dependent=d;
    }
}

public class Dependency {
    Dnode top;
    Dependency(){
        this.top=null;
    }
    public boolean add(String p,String d){
        Dnode cur=top;
        while(cur!=null){
            if(cur.prerequisite==p&&cur.dependent==d)
                return false; // Return false if dependency already exists
            cur=cur.next;
        }
        Dnode newnode=new Dnode(p,d);
        newnode.next=top;
        top=newnode;
        return true;
    }
    public boolean isExist(String p,String d){
        Dnode cur=top;
        while(cur!=null)
            if(cur.prerequisite==p&&cur.dependent==d)
                return true;
        return false;
    }
    public boolean remove(String p,String d){
        Dnode cur=top;
        if(cur==null)
            return false;
        if(cur.prerequisite==p&&cur.dependent==d){
            top=top.next;
            return true;
        }
        while(cur.next!=null){
            if(cur.next.prerequisite==p&&cur.next.dependent==d){
                cur.next=cur.next.next;
                return true;
            }
        }
        return false; // Return false if not exists such dependency
    }
}