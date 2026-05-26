package ds1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExtendedRestaurantTest {
    private ExtendedRestaurant restaurant;

    // create test
    @BeforeEach
    public void setUp() {
        int [] tables = {2, 4, 4, 6};
        String[] servers = {"server1", "server2", "server3", "server4"};
        restaurant = new ExtendedRestaurant(tables, servers, 16, 30, 100);
    }

    private boolean in(String dish, String[] dishes) {
        for (int i = 0; i < dishes.length; i++) {
            if (dishes[i].equals(dish)) {
                return true;
            }
        }
        return false;
    }
    @Test
    public void testAddDishAndRecommendDishesByPrefix() {
        restaurant.addDish("pizza");
        restaurant.addDish("pita");
        restaurant.addDish("potatoes");
        restaurant.addDish("tomatoes");
        restaurant.addDish("pasta");
        restaurant.addDish("tortilla");
        restaurant.addDish("eggplant");
        restaurant.addDish("eggs");

        String[] dishes = restaurant.recommendDishesByPrefix("pi");
        assertEquals(2, dishes.length);
        assertTrue(in("pizza", dishes));
        assertTrue(in("pita", dishes));

        dishes = restaurant.recommendDishesByPrefix("eggs");
        assertEquals(1, dishes.length);
        assertTrue(in("eggs", dishes));
    }

    @Test
    public void testRecommendDishesByPrefixWithNoDishes() {
        String[] dishes = restaurant.recommendDishesByPrefix("pi");
        assertEquals(0, dishes.length);

        dishes = restaurant.recommendDishesByPrefix("p");
        assertEquals(0, dishes.length);

        dishes = restaurant.recommendDishesByPrefix("");
        assertEquals(0, dishes.length);
    }

    @Test
    public void testAddOrderHistoryAndGetFrequency() {
        restaurant.addDish("pizza");
        restaurant.addDish("pita");
        restaurant.addDish("potatoes");
        restaurant.addDish("tomatoes");
        restaurant.addDish("pasta");
        restaurant.addDish("torilla");
        restaurant.addDish("eggplant");
        restaurant.addDish("eggs");

        // create an array of celebrities and an array of regular clients
        String[] celebrities = {"v1","v2","v3"};
        String[] clients = {"c1", "c2", "c3"};

        restaurant.createCelebrityGroup(celebrities, "vips", 0);
        restaurant.createGroup(clients, "clients");

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        int tableId = restaurant.assignGroupToTable();
        // assertEquals(1,tableId);
        // add order 
        String orderVips[] = {"pizza", "pasta"};
        restaurant.orderDishes(orderVips, tableId);
        String orderVips2[] = {"pasta","tomatoes"};
        restaurant.orderDishes(orderVips2, tableId);

        // getOrder
        TableOrder order = restaurant.getOrder(tableId);
        assertEquals(4, order.size());
        assertEquals(2, order.getNumberOfDishesOrdered("pasta"));
        assertEquals(1, order.getNumberOfDishesOrdered("pizza"));
        assertEquals(1, order.getNumberOfDishesOrdered("tomatoes"));
        assertEquals("pasta", restaurant.getFavoriteDish());
    }

    @Test
    public void testAssignGroupToTable() {
        String[] celebrities1 = {"v1","v2","v3","v4","v5"};
        String[] celebrities2 = {"v6","v7"};
        String[] clients = {"c1", "c2", "c3","c4","c5","c6"};

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        restaurant.createCelebrityGroup(celebrities1, "celebrities1", 0);

        assertEquals(16, restaurant.getSeats());

        int tableId = restaurant.assignGroupToTable();
        assertEquals(3, tableId);
        assertTrue(restaurant.isTableAvailable(tableId));
        assertEquals(1, restaurant.getTableFreeSeats(tableId));
        assertEquals(6, restaurant.getTableCapacity(tableId));
        assertEquals(11, restaurant.getSeats());

        Exception exception = assertThrows(Exception.class, () -> {
            restaurant.assignGroupToTable();
        });
        assertEquals("No groups available", exception.getMessage());

        restaurant.createGroup(clients, "clients");
        exception = assertThrows(Exception.class, () -> {
            restaurant.assignGroupToTable();
        });
        assertEquals("No groups available", exception.getMessage());

        restaurant.createCelebrityGroup(celebrities2, "celebrities2", 0);
        tableId = restaurant.assignGroupToTable();
        assertTrue(tableId == 1 || tableId == 2);
        assertTrue(restaurant.isTableAvailable(tableId));
        assertEquals(2, restaurant.getTableFreeSeats(tableId));
        assertEquals(4, restaurant.getTableCapacity(tableId));
        assertEquals(9, restaurant.getSeats());
    }

    @Test
    public void testPriorityQueueForCelebrities() {
        String[] celebrities1 = {"v1","v2","v3","v4","v5"};
        String[] celebrities2 = {"v6"};
        String[] celebrities3 = {"v7","v8","v9","v10"};
        String[] clients = {"c1", "c2", "c3","c4","c5","c6"};

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        restaurant.createGroup(clients, "clients");
        restaurant.createCelebrityGroup(celebrities1, "celebrities1", 1);
        restaurant.createCelebrityGroup(celebrities2, "celebrities2", 3);
        restaurant.createCelebrityGroup(celebrities3, "celebrities3", 2);

        assertEquals(16, restaurant.getSeats());

        int tableId = restaurant.assignGroupToTable();
        assertEquals(3, tableId);
        assertTrue(restaurant.isTableAvailable(tableId));
        assertEquals(5, restaurant.getTableFreeSeats(tableId));
        assertEquals(6, restaurant.getTableCapacity(tableId));
        assertEquals(15, restaurant.getSeats());

        tableId = restaurant.assignGroupToTable();
        assertEquals(3, tableId);
        assertTrue(restaurant.isTableAvailable(tableId));
        assertEquals(1, restaurant.getTableFreeSeats(tableId));
        assertEquals(6, restaurant.getTableCapacity(tableId));
        assertEquals(11, restaurant.getSeats());

        Exception exception = assertThrows(Exception.class, () -> {
            restaurant.assignGroupToTable();
        });
        assertEquals("No groups available", exception.getMessage());
    }

    @Test
    public void testAssignGroupToTableWithoutServer() {
        String[] celebrities1 = {"v1","v2","v3","v4","v5"};

        restaurant.createCelebrityGroup(celebrities1, "celebrities1", 0);

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");

        Exception exception = assertThrows(Exception.class, () -> {
            restaurant.assignGroupToTable();
        });
        assertEquals("Table has no server", exception.getMessage());

        restaurant.assignServerToTable(3, "server4");

        int tableId = restaurant.assignGroupToTable();
        assertEquals(3, tableId);
        assertTrue(restaurant.isTableAvailable(tableId));
        assertEquals(1, restaurant.getTableFreeSeats(tableId));
        assertEquals(6, restaurant.getTableCapacity(tableId));
        assertEquals(11, restaurant.getSeats());
    }

    @Test
    public void testAllTablesFull() {
        String[] celebrities1 = {"v1","v2","v3","v4","v5","v6"};
        String[] celebrities2 = {"v7","v8","v9","v10"};
        String[] clients1 = {"c1", "c2", "c3","c4"};
        String[] clients2 = {"c5", "c6"};
        String[] clients3 = {"c7"};

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        restaurant.createCelebrityGroup(celebrities1, "celebrities1", 0);
        restaurant.createCelebrityGroup(celebrities2, "celebrities2", 0);
        restaurant.createGroup(clients1, "clients1");
        restaurant.createGroup(clients2, "clients2");
        restaurant.createGroup(clients3, "clients3");

        int tableId = restaurant.assignGroupToTable();
        assertEquals(3, tableId);
        assertTrue(!restaurant.isTableAvailable(tableId));
        assertEquals(0, restaurant.getTableFreeSeats(tableId));
        assertEquals(6, restaurant.getTableCapacity(tableId));
        assertEquals(10, restaurant.getSeats());

        tableId = restaurant.assignGroupToTable();
        assertTrue(tableId == 1 || tableId == 2);
        assertTrue(!restaurant.isTableAvailable(tableId));
        assertEquals(0, restaurant.getTableFreeSeats(tableId));
        assertEquals(4, restaurant.getTableCapacity(tableId));
        assertEquals(6, restaurant.getSeats());

        tableId = restaurant.assignGroupToTable();
        assertTrue(tableId == 1 || tableId == 2);
        assertTrue(!restaurant.isTableAvailable(tableId));
        assertEquals(0, restaurant.getTableFreeSeats(tableId));
        assertEquals(4, restaurant.getTableCapacity(tableId));
        assertEquals(2, restaurant.getSeats());

        tableId = restaurant.assignGroupToTable();
        assertEquals(0, tableId);
        assertTrue(!restaurant.isTableAvailable(tableId));
        assertEquals(0, restaurant.getTableFreeSeats(tableId));
        assertEquals(2, restaurant.getTableCapacity(tableId));
        assertEquals(0, restaurant.getSeats());

        Exception exception = assertThrows(Exception.class, () -> {
            restaurant.assignGroupToTable();
        });
        assertEquals("No tables available", exception.getMessage());
    }

    @Test
    public void testReleaseGroupFromTable() {
        String[] celebrities1 = {"v1","v2","v3","v4","v5"};
        String[] celebrities2 = {"v6","v7"};
        String[] clients = {"c1", "c2", "c3","c4","c5","c6"};

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        restaurant.createCelebrityGroup(celebrities1, "celebrities1", 0);
        restaurant.createGroup(clients, "clients");

        restaurant.assignGroupToTable();
        restaurant.releaseGroupFromTable("celebrities1");

        int tableId = restaurant.assignGroupToTable();
        assertEquals(3, tableId);
        assertTrue(!restaurant.isTableAvailable(tableId));
        assertEquals(0, restaurant.getTableFreeSeats(tableId));
        assertEquals(6, restaurant.getTableCapacity(tableId));
        assertEquals(10, restaurant.getSeats());

        restaurant.releaseGroupFromTable("clients");

        restaurant.createCelebrityGroup(celebrities2, "celebrities2", 0);
        tableId = restaurant.assignGroupToTable();
        assertEquals(3, tableId);
        assertTrue(restaurant.isTableAvailable(tableId));
        assertEquals(4, restaurant.getTableFreeSeats(tableId));
        assertEquals(6, restaurant.getTableCapacity(tableId));
        assertEquals(14, restaurant.getSeats());
    }

    @Test
    public void testReleaseNonExistingGroup() {
        String[] celebrities1 = {"v1","v2","v3","v4","v5"};

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        restaurant.createCelebrityGroup(celebrities1, "celebrities1", 0);

        restaurant.assignGroupToTable();

        Exception exception = assertThrows(Exception.class, () -> {
            restaurant.releaseGroupFromTable("celebrities5");
        });
        assertEquals("No group with that name", exception.getMessage());
    }

    @Test
    public void testRestoreQueueOrder() {
        String[] celebrities1 = {"v1","v2","v3","v4","v5","v6"};
        String[] celebrities2 = {"v7","v8","v9","v10"};
        String[] clients1 = {"c1", "c2", "c3","c4","c5"};
        String[] clients2 = {"c6","c7","c8"};
        String[] clients3 = {"c9","c10"};
        String[] clients4 = {"c11","c12","c13"};

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        restaurant.createCelebrityGroup(celebrities1, "celebrities1", 0);
        restaurant.createGroup(clients1, "clients1");
        restaurant.createGroup(clients2, "clients2");
        restaurant.createGroup(clients3, "clients3");
        restaurant.createGroup(clients4, "clients4");

        int tableId = restaurant.assignGroupToTable(); // celebrities1
        assertEquals(3, tableId);
        assertTrue(!restaurant.isTableAvailable(tableId));
        assertEquals(0, restaurant.getTableFreeSeats(tableId));
        assertEquals(6, restaurant.getTableCapacity(tableId));
        assertEquals(10, restaurant.getSeats());

        tableId = restaurant.assignGroupToTable(); // clients2
        assertTrue(tableId == 1 || tableId == 2);
        assertTrue(restaurant.isTableAvailable(tableId));
        assertEquals(1, restaurant.getTableFreeSeats(tableId));
        assertEquals(4, restaurant.getTableCapacity(tableId));
        assertEquals(7, restaurant.getSeats());

        assertEquals(3, restaurant.clientGroups.len_of_queue);
        restaurant.createCelebrityGroup(celebrities2, "celebrities2", 0);

        restaurant.releaseGroupFromTable("celebrities1");

        tableId = restaurant.assignGroupToTable(); // celebrities2
        assertEquals(3, tableId);
        assertTrue(restaurant.isTableAvailable(tableId));
        assertEquals(2, restaurant.getTableFreeSeats(tableId));
        assertEquals(6, restaurant.getTableCapacity(tableId));
        assertEquals(9, restaurant.getSeats());

        tableId = restaurant.assignGroupToTable(); // clients3
        assertTrue(tableId == 1 || tableId == 2);
        assertTrue(restaurant.isTableAvailable(tableId));
        assertEquals(2, restaurant.getTableFreeSeats(tableId));
        assertEquals(4, restaurant.getTableCapacity(tableId));
        assertEquals(7, restaurant.getSeats());

        Exception exception = assertThrows(Exception.class, () -> {
            restaurant.assignGroupToTable();
        });
        assertEquals("No groups available", exception.getMessage());

        restaurant.releaseGroupFromTable("celebrities2");

        tableId = restaurant.assignGroupToTable(); // clients1
        assertEquals(3, tableId);
        assertTrue(restaurant.isTableAvailable(tableId));
        assertEquals(1, restaurant.getTableFreeSeats(tableId));
        assertEquals(6, restaurant.getTableCapacity(tableId));
        assertEquals(6, restaurant.getSeats());

        restaurant.releaseGroupFromTable("clients3");

        tableId = restaurant.assignGroupToTable(); // clients4
        assertTrue(tableId == 1 || tableId == 2);
        assertTrue(restaurant.isTableAvailable(tableId));
        assertEquals(1, restaurant.getTableFreeSeats(tableId));
        assertEquals(4, restaurant.getTableCapacity(tableId));
        assertEquals(5, restaurant.getSeats());

        exception = assertThrows(Exception.class, () -> {
            restaurant.assignGroupToTable();
        });
        assertEquals("No groups available", exception.getMessage());
    }

    @Test
    public void testGetFreeTableIDs() {
        String[] celebrities1 = {"v1","v2","v3","v4","v5"};
        String[] celebrities2 = {"v6","v7","v8"};
        String[] clients1 = {"c1", "c2", "c3","c4","c5","c6"};
        String[] clients2 = {"c7", "c8", "c9"};

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        restaurant.createCelebrityGroup(celebrities1, "celebrities1", 0);
        restaurant.createGroup(clients1, "clients1");

        int[] freeTables = restaurant.getFreeTableIDs();
        assertEquals(3, freeTables[0]);
        assertTrue((1 == freeTables[1] && 2 == freeTables[2]) || (2 == freeTables[1] || 1 == freeTables[2]));
        assertEquals(0, freeTables[3]);

        restaurant.assignGroupToTable();

        freeTables = restaurant.getFreeTableIDs();
        assertTrue((1 == freeTables[0] && 2 == freeTables[1]) || (2 == freeTables[0] || 1 == freeTables[1]));
        assertEquals(0, freeTables[2]);        
        assertEquals(3, freeTables[3]);

        restaurant.releaseGroupFromTable("celebrities1");

        freeTables = restaurant.getFreeTableIDs();
        assertEquals(3, freeTables[0]);
        assertTrue((1 == freeTables[1] && 2 == freeTables[2]) || (2 == freeTables[1] || 1 == freeTables[2]));
        assertEquals(0, freeTables[3]);

        restaurant.assignGroupToTable();
        restaurant.createCelebrityGroup(celebrities2, "celebrities2", 0);
        restaurant.createGroup(clients2, "clients2");
        restaurant.assignGroupToTable();
        restaurant.assignGroupToTable();
        
        freeTables = restaurant.getFreeTableIDs();
        assertEquals(0, freeTables[0]);
        assertTrue((1 == freeTables[1] && 2 == freeTables[2]) || (2 == freeTables[1] || 1 == freeTables[2]));
    }

    @Test
    public void testGetTableCount() {
        assertEquals(4, restaurant.getTableCount());
    }

    @Test
    public void testCleanTopDish() {
        String[] clients = {"c1", "c2", "c3","c4","c5","c6"};
        String[] celebrities = {"v1","v2","v3"};

        assertTrue(!restaurant.cleanTopDish());

        restaurant.assignServerToTable(3, "server1");
        restaurant.assignServerToTable(2, "server2");
        restaurant.assignServerToTable(1, "server3");

        restaurant.createGroup(clients, "clients");
        restaurant.assignGroupToTable();

        restaurant.createCelebrityGroup(celebrities, "celebrities", 0);
        restaurant.assignGroupToTable();

        restaurant.releaseGroupFromTable("clients");
        restaurant.releaseGroupFromTable("celebrities");


        int total_clients = clients.length + celebrities.length;
        for (int i = 0; i < total_clients; i++) {
            assertTrue(restaurant.cleanTopDish());
        }
        assertTrue(!restaurant.cleanTopDish());
    }

    @Test
    public void testFullDishStack() {
        String[] clients1 = {"c1", "c2", "c3","c4","c5","c6"};
        String[] clients2 = {"c7","c8","c9","c10","c11","c12"};
        String[] clients3 = {"c13"};
        String[] celebrities = {"v1","v2","v3","v4"};

        assertTrue(!restaurant.cleanTopDish());

        restaurant.assignServerToTable(3, "server1");
        restaurant.assignServerToTable(2, "server2");
        restaurant.assignServerToTable(1, "server3");

        restaurant.createGroup(clients1, "clients1");
        restaurant.createGroup(clients2, "clients2");
        restaurant.createGroup(clients3, "clients3");
        restaurant.assignGroupToTable();

        restaurant.createCelebrityGroup(celebrities, "celebrities", 0);
        restaurant.assignGroupToTable();

        restaurant.releaseGroupFromTable("clients1");
        restaurant.releaseGroupFromTable("celebrities");

        restaurant.assignGroupToTable();
        restaurant.releaseGroupFromTable("clients2");

        restaurant.assignGroupToTable();
        Exception exception = assertThrows(Exception.class, () -> {
            restaurant.releaseGroupFromTable("clients3");
        });
        assertEquals("Dish stack is full", exception.getMessage());
    }

    @Test
    public void testRankingServer() {
        String[] clients1 = {"c1", "c2", "c3","c4","c5","c6"};
        String[] clients2 = {"c7","c8","c9","c10","c11","c12"};
        String[] clients3 = {"c13"};
        String[] celebrities = {"v1","v2","v3","v4"};

        restaurant.assignServerToTable(1, "server1");
        restaurant.assignServerToTable(2, "server2");
        restaurant.assignServerToTable(3, "server3");

        restaurant.createGroup(clients1, "clients1");
        restaurant.createGroup(clients2, "clients2");
        restaurant.createGroup(clients3, "clients3");
        restaurant.assignGroupToTable();

        restaurant.createCelebrityGroup(celebrities, "celebrities", 0);
        restaurant.assignGroupToTable();
        restaurant.assignGroupToTable();

        restaurant.releaseGroupFromTable("clients1");
        restaurant.releaseGroupFromTable("celebrities");
        restaurant.releaseGroupFromTable("clients3");

        String[] ranking = restaurant.rankingServer();
        assertEquals(ranking[0], "server3");
        String rank2 = ranking[1];
        String rank3 = ranking[2];
        assertTrue(rank2 == "server1" || rank2 == "server2");
        assertTrue(rank3 == "server1" || rank3 == "server2");
        assertTrue(ranking[3] == "server4");
    }

    @Test
    public void testServiceTrack() {
        String[] clients1 = {"c1", "c2", "c3","c4","c5","c6"};
        String[] clients2 = {"c7","c8","c9","c10"};
        String[] clients3 = {"c13"};
        String[] celebrities = {"v1","v2","v3","v4"};

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        restaurant.createGroup(clients1, "clients1");
        restaurant.createGroup(clients2, "clients2");
        restaurant.createGroup(clients3, "clients3");

        restaurant.assignGroupToTable();

        restaurant.createCelebrityGroup(celebrities, "celebrities", 0);
        restaurant.assignGroupToTable();

        restaurant.assignGroupToTable();
        restaurant.releaseGroupFromTable("clients1");
        restaurant.assignGroupToTable();
        restaurant.releaseGroupFromTable("clients2");
        restaurant.releaseGroupFromTable("clients3");
        restaurant.releaseGroupFromTable("celebrities");

        assertEquals(0, restaurant.serviceTrack("server1"));
        assertEquals(4, restaurant.serviceTrack("server2"));
        assertEquals(4, restaurant.serviceTrack("server3"));
        assertEquals(7, restaurant.serviceTrack("server4"));
    }
}