package ds1;

public interface ExtendedRestaurantManagementSystem {
    // Client-related operations
    // Add a regular client to the queue: O(1).  
    void regularClientArrives(String clientName);
    // Add a celebrity to the priority queue: O(log CL).   
    void celebrityArrives(String clientName, int priorityLevel); 
    // Seat a client (based on the priority) at a given table if the table if available -  O(log CL)  or O(log T)
    String  seatClient(int tableId);
    // Remove a client from a table: O(log T)
    void clientLeaves(String clientName);
    // Returns the total number of clients waiting in the queue (including both regular and celebrity clients) -  O(1)
    int numberOfClientsWaiting();                

    // Server management operations
    // Assign a server to each table: O(log T):
    void assignServerToTable(int tableId, String serverName);
    // Retrieve the server assigned to a specific table: O(log T).
    String getAssignedServer(int tableId); 
    // Compute the total number of people served by a given server - O(log W). 
    int serviceTrack(String serverName); 
    // Ranking of servers, based on the total number of clients they have attended - O(W log W). 
    String[] rankingServer(); 

    // Table management operations
    // Check if a table is available - O(log T)
    boolean isTableAvailable(int tableId);   
    // Get the capacity of a table - O(log T)
    int getTableCapacity(int tableId);       
    //Get the number of available seats in a table - O(log T)
    int getTableFreeSeats(int tableId);
    // Get the ids of the available tables – O(T log T) (2 points bonus for O(T))
    int[] getFreeTableIDs();              
    // Get the number of tables in the restaurant -  O(1)
    int getTableCount();                     
    // // Return the number of available seats, considering all the tables - O(1)
    int getSeats();                                 
    
    // Dishes management
    // Cleans the dish at the top of the stack and makes it available - O(1)
    boolean cleanTopDish();                 
}

