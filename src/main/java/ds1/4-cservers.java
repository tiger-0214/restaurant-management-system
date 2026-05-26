package ds1;

class server{
    String name;
    int numserved;
    server(String s){
        this.name=s;
        this.numserved=0;
    }
}

public class cservers {
    server[] a;
    public int find(String s){ // Find the index of a name by binary search
        int l=0,r=a.length-1,mid;
        while(l<=r){
            mid=(l+r)/2;
            if(a[mid].name.compareTo(s)==0)
                return mid;
            if(a[mid].name.compareTo(s)<0)
                l=mid+1;
            else
                r=mid-1;
        }
        return -1;
    }
    public String[] sort(){ // Use a priority queue to rank the servers by defining the number of clients served as the prioritylevel
        String[] ans=new String[a.length];
        priorityQueue serversQueue=new priorityQueue(a.length);
        for(int i=0;i<a.length;i++)
            serversQueue.append(new String[]{},a[i].name,a[i].numserved);
        for(int i=0;i<a.length;i++)
            ans[i]=serversQueue.pop().groupName;
        return ans;
    }
    cservers(String[] s){ // Initialize the structure, sorting it by the names in dictionary order
        a=new server[s.length];
        a[0]=new server(s[0]);
        int i,j,k;
        for(i=1;i<s.length;i++){
            for(j=i;j>=0;j--)
                if(a[j-1].name.compareTo(s[i])<0)
                    break;
            if(i!=j)
                for(k=i;k>j;k--)
                    a[k]=a[k-1];
            a[j]=new server(s[i]);
        }
    }
}