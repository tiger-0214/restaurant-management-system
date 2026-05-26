package ds1;

public interface ExtendedRestaurantManagementSystem {

    // Menu Management
    void addDish(String dishName); // O(1)
    String[] recommendDishesByPrefix(String prefix); // O(K)
    void orderDishes(String[] dishNames, int tableId); // O(|dishNames|)
    Order getOrder(int tableId); // O(1)
    String getFavoriteDish(); // O(1)


    // Optimized Table Assignment
    void createGroup(String[] clients, String groupName); // O(G)
    void createCelebrityGroup(String[] clients, String groupName,  int priorityLevel); // O(G + GL)
    int assignGroupToTable(); // O(GL * log GL + GR)
    void releaseGroupFromTable(String groupName); // O(G)


    // Server Tracking
    void assignServerToTable(int tableId, String serverName); // O(1)
    String getAssignedServer(int tableId); // O(1)
    int serviceTrack(String serverName); // O(1)
    String[] rankingServer(); // O(W log W)


    // Existing Operations with changes in its time complexity
    boolean isTableAvailable(int tableId); // O(1)
    int getTableCapacity(int tableId); // O(1)
    int getTableFreeSeats(int tableId); // O(1)


    // Existing Operations (unchanged)
    int[] getFreeTableIDs(); // O(T log T)
    int getTableCount(); // O(1)
    int getSeats(); // O(1)
    boolean cleanTopDish(); // O(1)
}

