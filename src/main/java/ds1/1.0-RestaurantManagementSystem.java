package ds1;
 
public interface RestaurantManagementSystem {
    
    // Customer-related operations
    void guestArrives(String guestName);    // Adds a guest to the waiting list
                                            // Guest name cannot be empty
    void guestToTable();                    // Moves the first guest in the waiting list 
                                            // to a free spot in the table 
                                            // Requires not isTableFull() and areCleanDishesAvailable()
    String[] getWaitingListNames();         // Return an array of name guests in the waiting list ordered by arrival time
                                         
    boolean isTableFull();                  // Checks if the table is full

    void guestLeavesTable(int s);           // Requires the dish stack is not full 
                                            // Sends the dirty dish in the spot to the dishwasher
                                            // The spot in the table becomes available

    boolean cleanTopDish();                 // Cleans the dish at the top of the stack and makes it available
    

    String[] getTable();                    // Return an array with all the spots in the name 
                                            // In each element show the name of the guest for the occupied spots 
                                            // or “” for the available spots 

}

