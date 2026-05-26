package ds1;

import ds1.basicDS.ListOverLinkedList;

class groupNode{
    String groupName;
    int tableId,num;
    groupNode next;
    groupNode(String s,int x,int y){
        this.groupName=s;
        this.tableId=x;
        this.num=y;
    }
}

class TableOrder implements Order {
    ListOverLinkedList<String> dishNames;
    ListOverLinkedList<Integer> nums;
    int total=0,maxn=0,fav=-1;

    public TableOrder() {
        dishNames=new ListOverLinkedList<>();
        nums=new ListOverLinkedList<>();
    }
 
    public void insert(String string) {
        if(dishNames.findIndex(string)==-1){
            dishNames.insertRear(string);
            nums.insertRear(1);
            if(maxn<1){
                maxn=1;
                fav=dishNames.length()-1;
            }
        }
        else{
            int index=dishNames.findIndex(string);
            int val=nums.at(index);
            nums.removeAt(index);
            nums.insertAt(index,val+1);
            if(maxn<val+1){
                maxn=val+1;
                fav=index;
            }
        }
        total++;
    }

    @Override
    public int getNumberOfDishesOrdered(String dishName) {
        return nums.at(dishNames.findIndex(dishName));
    }

    @Override
    public int size() {
        return total;
    }
}

public class ExtendedRestaurant implements ExtendedRestaurantManagementSystem {
    int[] tables,now_on_tables,servers_on_tables;
    int maxdirtydish;
    int totaldish;
    int now_total_clients=0,dirtydish=0,total_seats=0,menu_num=0;
    cservers servers;
    priorityQueue celebrityGroups;
    queue clientGroups=new queue();
    Standard_Trie dishTrie=new Standard_Trie();
    ListOverLinkedList<groupNode> groups_on_tables=new ListOverLinkedList<>();
    TableOrder[] orders;
    public ExtendedRestaurant(int tables[], String servers[], int dishStackCapacity, int totalDishes, int maxCelebrityGroups) {
        this.tables=tables;
        this.maxdirtydish=dishStackCapacity;
        this.totaldish=totalDishes;
        this.now_on_tables=new int[tables.length];
        this.servers_on_tables=new int[tables.length];
        this.celebrityGroups=new priorityQueue(maxCelebrityGroups);
        this.servers=new cservers(servers);
        this.orders=new TableOrder[tables.length+1];
        this.orders[0]=new TableOrder();
        for(int i=0;i<tables.length;i++){
            now_on_tables[i]=0;
            servers_on_tables[i]=-1;
            total_seats+=tables[i];
            orders[i+1]=new TableOrder();
        }
    }

    @Override
    public void addDish(String dishName) {
        dishTrie.append(dishName);
        menu_num++;
    }

    @Override
    public String[] recommendDishesByPrefix(String prefix) {
        ListOverLinkedList<String> ans=new ListOverLinkedList<>();
        if(menu_num==0)
            return new String[]{};
        TNode now=dishTrie.root;
        for(int i=0;i<prefix.length();i++){
            TNode cur=new TNode();
            cur.ch=prefix.charAt(i);
            cur.word=false;
            now=now.find(cur);
        }
        dishTrie.findStrings(ans,prefix,now);
        now=dishTrie.root;
        for(int i=0;i<prefix.length()-1;i++){
            TNode cur=new TNode();
            cur.ch=prefix.charAt(i);
            cur.word=false;
            now=now.find(cur);
        }
        TNode cur=new TNode();
        cur.ch=prefix.charAt(prefix.length()-1);
        cur.word=true;
        now=now.find(cur);
        if(now!=null)
            ans.insertRear(prefix);
        String[] a=new String[ans.length()];
        for(int i=0;i<ans.length();i++)
            a[i]=ans.at(i);
        return a;
    }

    @Override
    // requires that the dishes have been added to the menu
    public void orderDishes(String[] dishNames, int tableId) {
        int n=dishNames.length;
        for(int i=0;i<n;i++)
            if(dishTrie.find(dishNames[i])==false)
                throw new IllegalStateException("Dish not in menu");
        for(int i=0;i<n;i++){
            orders[tableId+1].insert(dishNames[i]);
            orders[0].insert(dishNames[i]);
        }
    }

    @Override
    public TableOrder getOrder(int tableId) {
        return orders[tableId+1];
    }

    @Override
    public String getFavoriteDish() {
        return orders[0].dishNames.at(orders[0].fav);
    }

    @Override
    public void createGroup(String[] clients, String groupName) {
        clientGroups.append(clients, groupName);
    }
    @Override
    public void createCelebrityGroup(String[] clients, String groupName, int priorityLevel) {
        celebrityGroups.append(clients, groupName, priorityLevel);
    }

    @Override
    public int assignGroupToTable(){
        if(total_seats==now_total_clients)
            throw new IllegalStateException("No tables available");
        queue newclients=new queue();
        priorityQueue newcelebrity=new priorityQueue(celebrityGroups.a.length);
        pnode node;
        int maxn=0,index=-1;
        boolean flag;
        while(clientGroups.len_of_queue!=0||celebrityGroups.len_of_priorityQueue!=0){
            if(celebrityGroups.len_of_priorityQueue>0){
                node=celebrityGroups.pop();
                flag=true;
            }
            else{
                node=clientGroups.pop();
                flag=false;
            }
            maxn=0;
            index=-1;
            for(int i=0;i<tables.length;i++){
                if(node.name.length<=getTableFreeSeats(i)){
                    if((index==-1||servers_on_tables[i]>-1)&&getTableFreeSeats(i)>=maxn){
                        maxn=getTableFreeSeats(i);
                        index=i;
                    }
                }
            }
            if(index>-1){
                pnode cur=node;
                if(servers_on_tables[index]==-1){
                    if(flag)
                        newcelebrity.append(node.name,node.groupName,node.priorityLevel);
                    else
                        newclients.append(node.name,node.groupName);
                }
                while(celebrityGroups.len_of_priorityQueue>0){
                    node=celebrityGroups.pop();
                    newcelebrity.append(node.name,node.groupName,node.priorityLevel);
                }
                while(clientGroups.len_of_queue>0){
                    node=clientGroups.pop();
                    newclients.append(node.name,node.groupName);
                }
                clientGroups=newclients;
                celebrityGroups=newcelebrity;
                if(servers_on_tables[index]==-1){
                    throw new IllegalStateException("Table has no server");
                }
                now_on_tables[index]+=cur.name.length;
                groupNode newnode=new groupNode(cur.groupName,index,cur.name.length);
                groups_on_tables.insertRear(newnode);
                now_total_clients+=cur.name.length;
                servers.a[servers_on_tables[index]].numserved+=cur.name.length;
                return index;
            }
            if(flag)
                newcelebrity.append(node.name,node.groupName,node.priorityLevel);
            else
                newclients.append(node.name,node.groupName);
        }
        clientGroups=newclients;
        celebrityGroups=newcelebrity;
        throw new IllegalStateException("No groups available");
    }

    @Override
    public void releaseGroupFromTable(String groupName) {
        int i;
        for(i=0;i<groups_on_tables.length();i++)
            if(groupName==groups_on_tables.at(i).groupName)
                break;
        if(i>=groups_on_tables.length())
            throw new IllegalStateException("No group with that name");
        groupNode g=groups_on_tables.at(i);
        if(g.num+dirtydish>maxdirtydish)
            throw new IllegalStateException("Dish stack is full");
        dirtydish+=g.num;
        now_on_tables[g.tableId]-=g.num;
        now_total_clients-=g.num;
        groups_on_tables.removeAt(i);
    }

    @Override
    public void assignServerToTable(int tableId, String serverName) {
        if(servers.find(serverName)==-1)
            throw new IllegalStateException("ServerName invalid");
        if(servers_on_tables[tableId]!=-1)
            throw new IllegalStateException("No server at table"+tableId);
        servers_on_tables[tableId]=servers.find(serverName);
    }

    @Override
    public String getAssignedServer(int tableId) {
        if(servers_on_tables[tableId]==-1)
            throw new IllegalStateException("There's no server serving at the target table.");
        return servers.a[servers_on_tables[tableId]].name;
    }

    @Override
    public int serviceTrack(String serverName) {
        return servers.a[servers.find(serverName)].numserved;
    }

    @Override
    public String[] rankingServer() {
        return servers.sort();
    }

    @Override
    public boolean isTableAvailable(int tableId) {
        return !(now_on_tables[tableId]==tables[tableId]);
    }   

    @Override
    public int getTableCapacity(int tableId) {
        return tables[tableId];
    }

    @Override
    public int getTableFreeSeats(int tableId) {
        return tables[tableId]-now_on_tables[tableId];
    }

    @Override
    public int[] getFreeTableIDs() {
        priorityQueue pQ=new priorityQueue(tables.length); // Use a priority queue to sort the tableIds by defining the number of free seats as prioritylevel
        for(int i=0;i<tables.length;i++)
            if(isTableAvailable(i))
                pQ.append(new String[]{},""+i, getTableFreeSeats(i));
        int[] ans=new int[pQ.len_of_priorityQueue];
        int n=pQ.len_of_priorityQueue;
        for(int i=0;i<n;i++)
            ans[i]=Integer.parseInt(pQ.pop().groupName);
        return ans;
    }

    @Override
    public int getTableCount() {
        return tables.length;
    }

    @Override
    public int getSeats() {
        return total_seats-now_total_clients;
    }

    @Override
    public boolean cleanTopDish() {
        if(dirtydish==0)
            return false;
        dirtydish--;
        return true;
    }
}