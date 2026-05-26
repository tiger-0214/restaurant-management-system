package ds1;

import ds1.basicDS.ListOverLinkedList;

class TNode{
    boolean word;
    char ch;
    ListOverLinkedList<TNode> childNodes;
    public TNode find(TNode x){
        if(childNodes.length()==0)
            return null;
        int cnt=1;
        TNode now=childNodes.at(0);
        while((x.word!=now.word||x.ch!=now.ch)&&cnt<childNodes.length())
            now=childNodes.at(cnt++);
        if(x.word!=now.word||x.ch!=now.ch)
            return null;
        return now;
    }
    TNode(){
        this.childNodes=new ListOverLinkedList<TNode>();
    }
}

public class Standard_Trie{
    public TNode root;
    public int size;
    public void append(String s){
        int n=s.length();
        TNode cur=root;
        for(int i=0;i<n;i++){
            TNode now=new TNode();
            now.word=(i==n-1);
            now.ch=s.charAt(i);
            if(cur.find(now)==null){
                cur.childNodes.insertRear(now);
            }
            cur=cur.find(now);
        }
        size++;
    }
    public boolean find(String s){
        int n=s.length();
        TNode cur=root;
        for(int i=0;i<n;i++){
            TNode now=new TNode();
            now.word=(i==n-1);
            now.ch=s.charAt(i);
            if(cur.find(now)==null)
                return false;
            cur=cur.find(now);
        }
        return true;
    }
    public void findStrings(ListOverLinkedList<String> list,String s,TNode t){
        if(t==null)
            return;
        if(t.word==true)
            list.insertRear(s);
        if(t.childNodes.length()>0)
            for(int i=0;i<t.childNodes.length();i++)
                findStrings(list,s+t.childNodes.at(i).ch,t.childNodes.at(i));
    }
    public void output(TNode p,String s){
        if(p.word==true){
            System.out.println(s+p.ch);
            return;
        }
        int n=p.childNodes.length();
        for(int i=0;i<n;i++)
            output(p.childNodes.at(i),s+p.ch);
    }
    public void show(){
        int n=root.childNodes.length();
        if(n==0){
            System.out.println("Nothing in the tree");
        }
        else
            for(int i=0;i<n;i++)
                output(root.childNodes.at(i),"");
    }
    public Standard_Trie(){
        this.root=new TNode();
        this.size=0;
    }
}