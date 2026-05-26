package ds1;

// This structure is used to hold all the guests on the table by dictionary order

class AVLNode{
    String name;
    int tableId,height;
    AVLNode left,right,next;
    AVLNode(String s,int x){
        this.name=s;
        this.tableId=x;
        this.height=0;
    }
}

class tnode{
    String name;
    tnode next;
    tnode(String x){
        this.name=x;
    }
}

class LinkedList{ // Similar to P1
    tnode head;
    public void append(String x){
        tnode newnode=new tnode(x);
        if(head==null){
            head=newnode;
            return;
        }
        tnode cur=head;
        while(cur.next!=null)
            cur=cur.next;
        cur.next=newnode;
    }
}

class AVLStack{ // A stack to save the route (of parent nodes) from the root node to the node we require
    AVLNode top;
    AVLStack(){
        top=null;
    }
    public void push(AVLNode p){
        if(top==null){
            top=p;
            p.next=null;
        }
        else{
            p.next=top;
            top=p;
        }
    }
    public AVLNode pop(){
        AVLNode x=top;
        top=top.next;
        return x;
    }
    public boolean isEmpty(){
        return top==null?true:false;
    }
}

public class AVLTree {
    AVLNode root=null;
    int cnt;
    LinkedList list=new LinkedList();
    public int retheight(AVLNode p){
        if(p==null)
            return -1;
        return p.height;
    }
    public void updateheight(AVLNode p){
        p.height=1+Math.max(retheight(p.left),retheight(p.right));
    }
    public int balancefactor(AVLNode p){
        return retheight(p.right)-retheight(p.left);
    }
    public AVLNode rotateRight(AVLNode p){
        AVLNode q=p.left;
        p.left=q.right;
        q.right=p;
        updateheight(p);
        updateheight(q);
        return q;
    }
    public AVLNode rotateLeft(AVLNode p){
        AVLNode q=p.right;
        p.right=q.left;
        q.left=p;
        updateheight(p);
        updateheight(q);
        return q;
    }
    public AVLNode rotateLeftRight(AVLNode p){
        p.left=rotateLeft(p.left);
        return rotateRight(p);
    }
    public AVLNode rotateRightLeft(AVLNode p){
        p.right=rotateRight(p.right);
        return rotateLeft(p);
    }
    public AVLNode rebalance(AVLNode p){
        if(p==null)
            return p;
        if(balancefactor(p)<-1)
            if(retheight(p.left.left)>=retheight(p.left.right))
                p=rotateRight(p);
            else
                p=rotateLeftRight(p);
        else
            if(balancefactor(p)>1)
                if(retheight(p.right.right)>=retheight(p.right.left))
                    p=rotateLeft(p);
                else
                    p=rotateRightLeft(p);
        updateheight(p);
        return p;
    }
    public void insertAVL(String s,int x){
        AVLNode newnode=new AVLNode(s,x);
        AVLNode cur=root;
        AVLStack st=new AVLStack();
        if(root==null)
            root=newnode;
        else{
            while(cur!=null){ // Determine the exact position of the node on the AVL tree by comparing the value
                st.push(cur); // Save the route in the stack
                if(newnode.name.compareTo(cur.name)<0){
                    if(cur.left==null){
                        cur.left=newnode;
                        break;
                    }
                    else{
                        cur=cur.left;
                    }
                }
                else
                    if(newnode.name.compareTo(cur.name)>0)
                    {
                        if(cur.right==null){
                            cur.right=newnode;
                            break;
                        }
                        else{
                            cur=cur.right;
                        }
                    }
                    else
                        throw new IllegalStateException("Duplicated key"); // Output error info if there exists the same key
            }
            AVLNode newNode,newNode2;
            newNode=st.pop();
            newNode=rebalance(newNode); // Balance the tree from leaf nodes to root node
            while(st.isEmpty()==false){ // Link the new root node of the subtree to its parent node
                newNode2=st.pop();
                if(newNode2.name.compareTo(newNode.name)<0)
                    newNode2.right=newNode;
                else
                    newNode2.left=newNode;
                newNode=newNode2;
                newNode=rebalance(newNode);
            }
            root=newNode; // Set new root node of the tree
        }
        cnt++;
    }
    public int deleteAVL(String x){
        AVLNode cur=root;
        if(root==null)
            throw new IllegalStateException("AVL tree is empty."); // Output error info if do deletion on empty tree
        AVLStack st=new AVLStack();
        while(cur!=null&&cur.name.compareTo(x)!=0){ // Find the target node and save the route in the stack
            st.push(cur);
            if(cur.name.compareTo(x)>0)
                cur=cur.left;
            else
                cur=cur.right;
        }
        if(cur==null)
            throw new IllegalStateException(x+" not found"); // Output error info if the target node is not found
        int id=cur.tableId;
        AVLNode newnode,newNode; // Delete the node and link its parent node and its leaf nodes
        if(cur==root){
            if(root.left==null)
                if(root.right==null){
                    root=null;
                    return id;
                }
                else
                    root=root.right;
            else
                if(root.right==null)
                    root=root.left;
                else{
                    AVLNode now=root.left;
                    while(now.right!=null)
                        now=now.right;
                    now.right=root.right;
                    root=root.left;
                }
            newnode=root;
        }
        else{
            newnode=st.pop();
            if(newnode.left!=null&&cur.name.compareTo(newnode.left.name)==0){ // Determine whether the target node is in the left subtree or the right one of the parent node
                if(cur.left==null&&cur.right==null)
                    newnode.left=null;
                else
                    if(cur.left!=null)
                        if(cur.right==null)
                            newnode.left=cur.left;
                        else{
                            newnode.left=cur.left;
                            AVLNode now=cur.left;
                            while(now.right!=null)
                                now=now.right;
                            now.right=cur.right;
                        }
                    else
                        newnode.left=cur.right;
            }
            else{
                if(cur.left==null&&cur.right==null)
                    newnode.right=null;
                else
                    if(cur.left!=null)
                        if(cur.right==null)
                            newnode.right=cur.left;
                        else{
                            newnode.right=cur.left;
                            AVLNode now=cur.left;
                            while(now.right!=null)
                                now=now.right;
                            now.right=cur.right;
                        }
                    else
                        newnode.right=cur.right;
            }
        }
        cur=null;
        newnode=rebalance(newnode); // Balance the tree from the bottom to the root node
        while(st.isEmpty()==false){
            newNode=st.pop();
            if(newNode.name.compareTo(newnode.name)<=0)
                newNode.right=newnode;
            else
                newNode.left=newnode;
            newnode=newNode;
            newnode=rebalance(newnode);
        }
        root=newnode;
        cnt--;
        return id;
    }
    public void show(AVLNode cur){
        if(cur==null)
            return;
        show(cur.left);
        list.append(cur.name);
        show(cur.right);
    }
    public String[] ret(){
        String[] ans=new String[cnt];
        show(root);
        tnode cur=list.head;
        int now=0;
        while(cur!=null){
            ans[now]=cur.name;
            now++;
            cur=cur.next;
        }
        return ans;
    }
    AVLTree(){
        this.root=null;
        this.cnt=0;
    }
}
