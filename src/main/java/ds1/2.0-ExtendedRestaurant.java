package ds1;

public class ExtendedRestaurant implements ExtendedRestaurantManagementSystem {
    int[] tables,now_on_tables,servers_on_tables;
    /*
     * tables[i]: The total number of seats of the i-th table
     * now_on_tables[i]: The current number of clients on the i-th table
     * servers_on_tables[i]: The index of the server serving at the i-th table
     */
    int maxdirtydish;
    int totaldish;
    int dirtydish=0,total_seats=0;
    cservers servers;
    AVLTree names_on_tables=new AVLTree(); // The AVLtree of clients currently on the tables
    queue client=new queue(); // regular clients
    priorityQueue celebrityClient=new priorityQueue(); // celebrity clients
    public ExtendedRestaurant (int[] tables, String[] servers, int dishStackCapacity, int totalDishes) {
        this.tables=tables;
        this.maxdirtydish=dishStackCapacity;
        this.totaldish=totalDishes;
        this.now_on_tables=new int[tables.length];
        this.servers_on_tables=new int[tables.length];
        this.servers=new cservers(servers);
        for(int i=0;i<tables.length;i++){
            now_on_tables[i]=0;
            servers_on_tables[i]=-1;
            total_seats+=tables[i];
        }
    }

    @Override
    public void regularClientArrives(String clientName) {
        if(clientName==null||"".equals(clientName))
            throw new IllegalArgumentException("Guest name cannot be empty");
        client.append(clientName);
    }

    @Override
    public void celebrityArrives(String clientName, int priorityLevel) {
        if(clientName==null||"".equals(clientName))
            throw new IllegalArgumentException("Guest name cannot be empty");
        celebrityClient.append(clientName, priorityLevel);
    }

    @Override
    public String seatClient(int tableId) {
        String name;
        if(servers_on_tables[tableId]==-1)
            throw new IllegalStateException("Table has no server");
        if(client.len_of_queue==0&&celebrityClient.len_of_priorityQueue==0)
            throw new IllegalStateException("No clients available");
        if(now_on_tables[tableId]==tables[tableId])
            throw new IllegalStateException("Table is full");
        if(dirtydish+names_on_tables.cnt==totaldish)
            throw new IllegalStateException("No clean dishes available");
        if(celebrityClient.len_of_priorityQueue!=0) // Get the name of the client
            name=celebrityClient.pop();
        else
            name=client.pop();
        now_on_tables[tableId]++;
        names_on_tables.insertAVL(name,tableId); // Insert the name to the AVLtree
        servers.a[servers_on_tables[tableId]].numserved++; // Update the number of clients that the corresponding server served
        return name;
    }

    @Override
    public void clientLeaves(String clientName) {
        if(dirtydish==maxdirtydish)
            throw new IllegalStateException("Dish stack is full");
        int id=names_on_tables.deleteAVL(clientName); // Get the tableId of the leaving client
        now_on_tables[id]--;
        dirtydish++;
    }

    @Override
    public int numberOfClientsWaiting() {
        return client.len_of_queue+celebrityClient.len_of_priorityQueue;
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
        if(servers.find(serverName)==-1)
            throw new IllegalStateException("ServerName invalid");
        return servers.a[servers.find(serverName)].numserved;
    }

    @Override
    public String[] rankingServer() {
        return servers.sort();
    }

    @Override
    public boolean isTableAvailable(int tableId) {
        return (now_on_tables[tableId]<tables[tableId]);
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
        priorityQueue pQ=new priorityQueue(); // Use a priority queue to sort the tableIds by defining the number of free seats as prioritylevel
        for(int i=0;i<tables.length;i++)
            if(isTableAvailable(i))
                pQ.append(""+i, getTableFreeSeats(i));
        int[] ans=new int[pQ.len_of_priorityQueue];
        int n=pQ.len_of_priorityQueue;
        for(int i=0;i<n;i++)
            ans[i]=Integer.parseInt(pQ.pop());
        return ans;
    }

    @Override
    public int getTableCount() {
        return tables.length;
    }

    @Override
    public int getSeats() {
        return total_seats-names_on_tables.cnt;
    }

    @Override
    public boolean cleanTopDish() {
        if(dirtydish==0)
            return false;
        dirtydish--;
        return true;
    }
    // public static void main(String[] args) {
    //     int[] tables = {2, 4, 4, 6};
    //     String[] servers = {"server1", "server2", "server3", "server4"};
    //     ExtendedRestaurant restaurant = new ExtendedRestaurant(tables, servers, 10, 30);
    //     restaurant.regularClientArrives("client1");
    //     restaurant.assignServerToTable(0, "server1");
    //     restaurant.seatClient(0);
    //     restaurant.clientLeaves("client1");
    //     // assertTrue(restaurant.cleanTopDish());
    // }
}