package ds1;

public class SimpleRestaurant implements RestaurantManagementSystem {

    // Class attributes
    // To Do
    static class node{
        String name;
        node next;
        node(String s){
            this.name=s;
            this.next=null;
        }
    }
    node head=null,tail=null; // To save the info of the first guest and the last guest in the waiting queue
    public void append(String s){
        node newnode=new node(s);
        if(head==null)
            head=tail=newnode;
        else{
            tail.next=newnode;
            tail=newnode;
        }
        guest_wait++;
    }
    public void pop(){ // Equivalent to deleting the head element
        head=head.next;
        guest_wait--;
    }
    String[] guest_on_table; // The names of the guests currently on the table
    int table; // The number of the seats on the table
    int maxdirtydish; // The max height of the dirty dish stack
    int totaldish;
    int now_on_table=0,dirtydish=0,guest_wait=0; // The number of the guests currently on the table, dirty dishes and the length of the waiting queue
    int[] seats_available; // The index of the available seats

    // Methods
    public SimpleRestaurant(int tableCapacity, int dishStackCapacity, int totalDishes) {
        table=tableCapacity;
        maxdirtydish=dishStackCapacity;
        totaldish=totalDishes;
        guest_on_table=new String[tableCapacity];
        seats_available=new int[tableCapacity];
        for(int i=0;i<tableCapacity;i++){
            guest_on_table[i]="";
            seats_available[i]=tableCapacity-i-1;
        }

    }

    @Override
    public void guestArrives(String guestName) {
        if(guestName==null||"".equals(guestName))
            throw new IllegalArgumentException("Guest name cannot be empty");
        append(guestName);
    }

    @Override
    public void guestToTable() {
        if(guest_wait==0)
            throw new IllegalArgumentException("No guests in the waiting list");
        if(!areCleanDishesAvailable())
            throw new IllegalStateException("There's no clean dishes available");
        if(now_on_table==table)
            throw new IllegalStateException("Table is full");
        guest_on_table[seats_available[table-now_on_table-1]]=head.name; // Seat the first guest in the waiting queue to an available seat in O(1), which is of the last index in the array seats_available
        now_on_table++;
        pop(); // Delete the first guest in the waiting queue in O(1)
    }

    @Override
    public String[] getWaitingListNames() {
        String[] guest_waitStrings=new String[guest_wait];
        node cur=head;
        for(int i=0;i<guest_wait;i++){ // Do a linear search on the queue in O(n)
            guest_waitStrings[i]=cur.name;
            cur=cur.next;
        }
        return guest_waitStrings;
    }

    @Override
    public boolean isTableFull() {
        return now_on_table==table; // Clearly O(1)
    }

    @Override
    public void guestLeavesTable(int s) {
        if(s<0||s>=table)
            throw new IllegalArgumentException("Invalid table spot");
        if(dirtydish==maxdirtydish)
            throw new IllegalStateException("Dish stack is full");
        guest_on_table[s]=""; // Set the name of the guest in index s into empty string
        seats_available[table-now_on_table]=s; // Put the index s to the end of front part of the array in O(1), which ensures all index of available seats is in the front part
        now_on_table--;
        addDirtyDish(); // Add 1 to the counter of dirty dishes in O(1)
    }

    @Override
    public boolean cleanTopDish() {
        if(dirtydish>0){
            dirtydish--; // The counter minus 1 since one dirty dish is cleaned
            return true;
        }
        return false; // Clearly in O(1)
    }

    @Override
    public String[] getTable() {
        return guest_on_table; // Clearly in O(1)
    }

    // New internal operations
    public void addDirtyDish() {
        dirtydish++; // Add 1 to the counter
    }

    public boolean areCleanDishesAvailable() {
        return totaldish!=now_on_table+dirtydish; // Check the number of the dishes on the table and the dirty dishes
    }

    public int getQueueLength() {
        return guest_wait;
    }

    // Helper methods for internal states (for testing/debugging)
    public int getDirtyDishCount() {
        return dirtydish;
    }

    public int getCleanDishCount() {
        return totaldish-dirtydish-now_on_table;
    }
}