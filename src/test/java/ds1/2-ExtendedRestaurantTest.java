package ds1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExtendedRestaurantTest {
    private ExtendedRestaurant restaurant;

    // create test
    @BeforeEach
    public void setUp() {
        int[] tables = {2, 4, 4, 6};
        String[] servers = {"server1", "server2", "server3", "server4"};
        restaurant = new ExtendedRestaurant(tables, servers, 10, 30);
    }
    // for the test use only the public methods, the one that appear in the interface   
    @Test
    public void testRegularClientArrives() {
        assertEquals(0, restaurant.numberOfClientsWaiting());

        restaurant.regularClientArrives("client1");
        restaurant.regularClientArrives("client2");
        restaurant.regularClientArrives("client3");

        assertEquals(3, restaurant.numberOfClientsWaiting());
    }

    @Test
    public void testCelebrityArrives() {
        assertEquals(0, restaurant.numberOfClientsWaiting());

        restaurant.celebrityArrives("celebrity1", 1);
        restaurant.celebrityArrives("celebrity2", 2);
        restaurant.celebrityArrives("celebrity3", 3);

        assertEquals(3, restaurant.numberOfClientsWaiting());
    }

    @Test
    public void testClientsArrives() {
        assertEquals(0, restaurant.numberOfClientsWaiting());

        restaurant.regularClientArrives("client1");
        restaurant.celebrityArrives("celebrity1", 1);

        assertEquals(2, restaurant.numberOfClientsWaiting());

        restaurant.regularClientArrives("client2");
        restaurant.celebrityArrives("celebrity2", 2);
        restaurant.regularClientArrives("client3");
        restaurant.celebrityArrives("celebrity3", 3);

        assertEquals(6, restaurant.numberOfClientsWaiting());
    }

    @Test
    public void testSeatClient() {
        restaurant.regularClientArrives("client1");
        restaurant.regularClientArrives("client2");
        restaurant.regularClientArrives("client3");
        restaurant.celebrityArrives("celebrity1", 1);
        restaurant.celebrityArrives("celebrity2", 2);
        restaurant.celebrityArrives("celebrity3", 3);

        restaurant.assignServerToTable(0, "server1"); 
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        restaurant.seatClient(0);
        restaurant.seatClient(1);
        restaurant.seatClient(2);
        restaurant.seatClient(3);
        assertEquals(2, restaurant.numberOfClientsWaiting());
    }

    @Test
    public void testSeatClientWhenNoClients() {
        restaurant.assignServerToTable(0, "server1");
        Exception exception = assertThrows(Exception.class, () -> {
            restaurant.seatClient(0);
        });
        assertEquals("No clients available", exception.getMessage());
    }

    @Test
    public void testSeatClientInTableWithoutServer() {
        Exception exception = assertThrows(Exception.class, () -> {
            restaurant.seatClient(0);
        });
        assertEquals("Table has no server", exception.getMessage());
    }

    @Test
    public void testSeatClientInFullTable() {
        restaurant.assignServerToTable(0, "server1");

        restaurant.regularClientArrives("client1");
        restaurant.regularClientArrives("client2");
        restaurant.regularClientArrives("client3");

        restaurant.seatClient(0);
        restaurant.seatClient(0);

        Exception exception = assertThrows(Exception.class, () -> {
            restaurant.seatClient(0);
        });
        assertEquals("Table is full", exception.getMessage());
    }

    @Test
    public void testClientLeaves() {
        restaurant.regularClientArrives("client1");
        restaurant.regularClientArrives("client2");
        restaurant.regularClientArrives("client3");
        restaurant.celebrityArrives("celebrity1", 1);
        restaurant.celebrityArrives("celebrity2", 2);
        restaurant.celebrityArrives("celebrity3", 3);

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server1");
        restaurant.assignServerToTable(2, "server1");
        restaurant.assignServerToTable(3, "server1");


        restaurant.seatClient(0);
        restaurant.seatClient(1);
        restaurant.seatClient(2);
        restaurant.seatClient(3);

        restaurant.clientLeaves("client1");
        restaurant.clientLeaves("celebrity1");
        restaurant.clientLeaves("celebrity2");
        restaurant.clientLeaves("celebrity3");
        assertEquals(2, restaurant.numberOfClientsWaiting());
    }

    @Test
    public void testClientLeavesTableWhenDishStackIsFull() {
        restaurant.assignServerToTable(0, "server1");

        for (int i = 0; i < 10; i++) {
            restaurant.regularClientArrives("client1");
            restaurant.seatClient(0);
            restaurant.clientLeaves("client1");
        }
        restaurant.regularClientArrives("client1");
        restaurant.seatClient(0);
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            restaurant.clientLeaves("client1");
        });
        assertEquals("Dish stack is full", exception.getMessage());
    }

    @Test
    public void testAssignServerToTable() {
        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");
        assertEquals("server1", restaurant.getAssignedServer(0));
        assertEquals("server2", restaurant.getAssignedServer(1));
        assertEquals("server3", restaurant.getAssignedServer(2));
        assertEquals("server4", restaurant.getAssignedServer(3));
    }

    @Test
    public void testIsTableAvailable() {
        restaurant.regularClientArrives("client1");
        restaurant.regularClientArrives("client2");
        restaurant.regularClientArrives("client3");
        restaurant.celebrityArrives("celebrity1", 1);
        restaurant.celebrityArrives("celebrity2", 2);
        restaurant.celebrityArrives("celebrity3", 3);
        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server1");
        restaurant.assignServerToTable(2, "server1");
        restaurant.assignServerToTable(3, "server1");
        restaurant.seatClient(0);
        restaurant.seatClient(1);
        restaurant.seatClient(2);
        restaurant.seatClient(3);
        assertTrue(restaurant.isTableAvailable(0));
        assertTrue(restaurant.isTableAvailable(1));
        assertTrue(restaurant.isTableAvailable(2));
        assertTrue(restaurant.isTableAvailable(3));
        restaurant.seatClient(0);
        assertFalse(restaurant.isTableAvailable(0));
    }

    @Test
    public void testGetTableFreeSeats() {
        restaurant.regularClientArrives("client1");
        restaurant.regularClientArrives("client2");
        restaurant.regularClientArrives("client3");
        restaurant.celebrityArrives("celebrity1", 1);
        restaurant.celebrityArrives("celebrity2", 2);
        restaurant.celebrityArrives("celebrity3", 3);

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server1");
        restaurant.assignServerToTable(2, "server1");
        restaurant.assignServerToTable(3, "server1");

        restaurant.seatClient(0);
        restaurant.seatClient(1);
        restaurant.seatClient(2);
        restaurant.seatClient(3);
        assertEquals(1, restaurant.getTableFreeSeats(0));
        assertEquals(3, restaurant.getTableFreeSeats(1));
        assertEquals(3, restaurant.getTableFreeSeats(2));
        assertEquals(5, restaurant.getTableFreeSeats(3));
    }

    @Test
    public void testGetFreeTableIDs() {
        restaurant.regularClientArrives("client1");
        restaurant.regularClientArrives("client2");
        restaurant.regularClientArrives("client3");
        restaurant.celebrityArrives("celebrity1", 1);
        restaurant.celebrityArrives("celebrity2", 2);
        restaurant.celebrityArrives("celebrity3", 3);

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server1");
        restaurant.assignServerToTable(2, "server1");
        restaurant.assignServerToTable(3, "server1");

        restaurant.seatClient(0);
        restaurant.seatClient(1);
        restaurant.seatClient(2);
        restaurant.seatClient(3);
        int[] freeTables = restaurant.getFreeTableIDs();
        assertEquals(0, freeTables[3]);
        assertTrue(1 == freeTables[1] || 2 == freeTables[1]);
        assertTrue(1 == freeTables[2] || 2 == freeTables[2]);
        assertEquals(3, freeTables[0]);
    }

    @Test
    public void testCleanTopDish() {
        restaurant.regularClientArrives("client1");
        restaurant.assignServerToTable(0, "server1");
        restaurant.seatClient(0);
        restaurant.clientLeaves("client1");
        assertTrue(restaurant.cleanTopDish());
    }

    @Test
    public void testGetTableCount() {
        assertEquals(4, restaurant.getTableCount());
    }

    @Test
    public void testGetSeats() {
        assertEquals(16, restaurant.getSeats());
    }

    @Test
    public void testRankingServer() {
        restaurant.regularClientArrives("client1");
        restaurant.regularClientArrives("client2");
        restaurant.regularClientArrives("client3");

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        restaurant.seatClient(0);
        restaurant.seatClient(0);
        restaurant.seatClient(1);

        restaurant.clientLeaves("client1");
        restaurant.clientLeaves("client2");
        restaurant.clientLeaves("client3");

        assertEquals("server1", restaurant.rankingServer()[0]);
        assertEquals("server2", restaurant.rankingServer()[1]);
        String rank3 = restaurant.rankingServer()[2];
        assertTrue(rank3 == "server3" || rank3 == "server4");
        String rank4 = restaurant.rankingServer()[3];
        assertTrue(rank4 == "server3" || rank4 == "server4");
    }

    @Test
    public void testServiceTrack() {
        restaurant.regularClientArrives("client1");
        restaurant.regularClientArrives("client2");
        restaurant.regularClientArrives("client3");
        restaurant.celebrityArrives("celebrity1", 1);
        restaurant.celebrityArrives("celebrity2", 2);
        restaurant.celebrityArrives("celebrity3", 3);

        restaurant.assignServerToTable(0, "server1");
        restaurant.assignServerToTable(1, "server2");
        restaurant.assignServerToTable(2, "server3");
        restaurant.assignServerToTable(3, "server4");

        String client1 = restaurant.seatClient(0);
        String client2 = restaurant.seatClient(1);
        String client3 = restaurant.seatClient(2);
        String client4 = restaurant.seatClient(3);

        restaurant.clientLeaves(client1);
        restaurant.clientLeaves(client2);
        restaurant.clientLeaves(client3);
        restaurant.clientLeaves(client4);

        assertEquals(1, restaurant.serviceTrack("server1"));
        assertEquals(1, restaurant.serviceTrack("server2"));
        assertEquals(1, restaurant.serviceTrack("server3"));
        assertEquals(1, restaurant.serviceTrack("server4"));
    }

}
