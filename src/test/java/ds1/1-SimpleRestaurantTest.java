package ds1;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SimpleRestaurantTest {
    private SimpleRestaurant restaurant;

    @BeforeEach
    public void setUp() {
        restaurant = new SimpleRestaurant(4, 
                                        10, 
                                        20); 
                // tableCapacity = 4, dishStackCapacity = 10, totalDishes = 20
    }

    @Test
    public void testName(){ // A test written personally
        restaurant.guestArrives("Alice1");
        restaurant.guestArrives("Alice2");
        restaurant.guestArrives("Alice3");
        restaurant.guestArrives("Alice4");
        restaurant.guestToTable();
        restaurant.guestToTable();
        restaurant.guestToTable();
        restaurant.guestToTable();
        restaurant.guestLeavesTable(0);
        restaurant.guestLeavesTable(2);
        restaurant.guestArrives("Alice5");
        restaurant.guestToTable();
        assertArrayEquals(new String[]{"","Alice2","Alice5","Alice4"}, restaurant.getTable());
    }

    @Test
    public void testGuestArrives() {
        restaurant.guestArrives("Alice");
        assertEquals(1, restaurant.getQueueLength());
        assertArrayEquals(new String[]{"Alice"}, restaurant.getWaitingListNames());
    }

    @Test
    public void testGuestToTable() {
        restaurant.guestArrives("Alice");
        restaurant.guestToTable();
        assertEquals(0, restaurant.getQueueLength());
        assertArrayEquals(new String[]{"Alice", "", "", ""}, restaurant.getTable());
    }

    @Test
    public void testGetWaitingListNames() {
        restaurant.guestArrives("Alice");
        restaurant.guestArrives("Bob");
        assertArrayEquals(new String[]{"Alice", "Bob"}, restaurant.getWaitingListNames());
    }

    @Test
    public void testIsTableFull() {
        restaurant.guestArrives("Alice");
        restaurant.guestArrives("Bob");
        restaurant.guestArrives("Charlie");
        restaurant.guestArrives("David");
        restaurant.guestToTable();
        restaurant.guestToTable();
        restaurant.guestToTable();
        restaurant.guestToTable();
        assertTrue(restaurant.isTableFull());
    }

    @Test
    public void testGuestLeavesTable() {
        restaurant.guestArrives("Alice");
        restaurant.guestToTable();
        restaurant.guestLeavesTable(0);
        assertArrayEquals(new String[]{"", "", "", ""}, restaurant.getTable());
        assertEquals(1, restaurant.getDirtyDishCount());
    }

    @Test
    public void testCleanTopDish() {
        restaurant.guestArrives("Alice");
        restaurant.guestToTable();
        restaurant.guestLeavesTable(0);
        assertTrue(restaurant.cleanTopDish());
        assertEquals(0, restaurant.getDirtyDishCount());
    }

    @Test
    public void testGetTable() {
        restaurant.guestArrives("Alice");
        restaurant.guestToTable();
        assertArrayEquals(new String[]{"Alice", "", "", ""}, restaurant.getTable());
    }

    @Test
    public void testAddDirtyDish() {
        restaurant.addDirtyDish();
        assertEquals(1, restaurant.getDirtyDishCount());
    }

    @Test
    public void testGetQueueLength() {
        restaurant.guestArrives("Alice");
        restaurant.guestArrives("Bob");
        assertEquals(2, restaurant.getQueueLength());
    }

    @Test
    public void testGetDirtyDishCount() {
        restaurant.addDirtyDish();
        restaurant.addDirtyDish();
        assertEquals(2, restaurant.getDirtyDishCount());
    }

    @Test
    public void testGetCleanDishCount() {
        assertEquals(20, restaurant.getCleanDishCount());
        restaurant.guestArrives("Alice");
        restaurant.guestToTable();
        assertEquals(19, restaurant.getCleanDishCount());
        assertEquals(0, restaurant.getDirtyDishCount());
        restaurant.guestLeavesTable(0);
        assertEquals(19, restaurant.getCleanDishCount());
        assertEquals(1, restaurant.getDirtyDishCount());
        restaurant.cleanTopDish();
        assertEquals(20, restaurant.getCleanDishCount());
        assertEquals(0, restaurant.getDirtyDishCount());
    }

    // Additional tests
    @Test
    public void testGuestArrivesWithNullName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            restaurant.guestArrives(null);
        });
        assertEquals("Guest name cannot be empty", exception.getMessage());
    }

    @Test
    public void testGuestArrivesWithEmptyName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            restaurant.guestArrives("");
        });
        assertEquals("Guest name cannot be empty", exception.getMessage());
    }

    @Test
    public void testGuestToTableWhenNoGuests() {
        Exception exception = assertThrows(Exception.class, () -> {
            restaurant.guestToTable();
        });
        assertEquals("No guests in the waiting list", exception.getMessage());
    }

    @Test
    public void testGuestLeavesTableWithInvalidSpot() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            restaurant.guestLeavesTable(-1);
        });
        assertEquals("Invalid table spot", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            restaurant.guestLeavesTable(4);
        });
        assertEquals("Invalid table spot", exception.getMessage());
    }

    @Test
    public void testGuestLeavesTableWhenDishStackIsFull() {
        for (int i = 0; i < 10; i++) {
            restaurant.addDirtyDish();
        }
        restaurant.guestArrives("Alice");
        restaurant.guestToTable();
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            restaurant.guestLeavesTable(0);
        });
        assertEquals("Dish stack is full", exception.getMessage());
    }

    @Test
    public void testCleanTopDishWhenNoDirtyDishes() {
        assertFalse(restaurant.cleanTopDish());
        assertEquals(0, restaurant.getDirtyDishCount());
    }

    @Test
    public void testGuestToTableWhenTableIsFull() {
        for (int i = 0; i < 4; i++) {
            restaurant.guestArrives("Guest" + i);   
            restaurant.guestToTable();
        }
        restaurant.guestArrives("ExtraGuest");
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            restaurant.guestToTable();
        });
        assertEquals("Table is full", exception.getMessage());
    }

    @Test
    public void testGuestToTableWhenNoCleanDishes() {
        for (int i = 0; i < 10; i++) {
            restaurant.guestArrives("Guest" + i);   
            restaurant.guestToTable();
            restaurant.guestLeavesTable(0);
        }
        restaurant.guestArrives("ExtraGuest");
        restaurant.guestToTable();
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            restaurant.guestLeavesTable(0);
        });
        assertEquals("Dish stack is full", exception.getMessage());
    }
}
