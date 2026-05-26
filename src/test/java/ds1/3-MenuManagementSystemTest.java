package ds1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ds1.basicDS.Sequence;

import static org.junit.jupiter.api.Assertions.*;

public class MenuManagementSystemTest {
    private MenuManagementSystem menuManagementSystem;

    // create test
    @BeforeEach
    public void setUp() {
        menuManagementSystem = new MenuManagementSystemImplementation(100,20);
    }

    // Create meaningful test cases for the MenuManagementSystemImplementation class
    @Test
    public void testAddCategory() {
        assertTrue(menuManagementSystem.addCategory("category1"));
        assertTrue(menuManagementSystem.hasCategory("category1"));
        assertFalse(menuManagementSystem.hasCategory("category2"));
    }

    @Test
    public void testAddExistingCategory() {
        assertTrue(menuManagementSystem.addCategory("category1"));
        assertTrue(menuManagementSystem.hasCategory("category1"));
        assertFalse(menuManagementSystem.addCategory("category1"));
    }

    @Test
    public void testAddDishToCategory() {
        menuManagementSystem.addCategory("category1");
        assertTrue(menuManagementSystem.addDishToCategory("dish1", "category1"));
        assertTrue(menuManagementSystem.isDishInCategory("dish1", "category1"));
        assertFalse(menuManagementSystem.hasCategory("category2"));

        assertFalse(menuManagementSystem.isDishInCategory("dish1", "category2"));
        assertFalse(menuManagementSystem.isDishInCategory("dish2", "category1"));

        assertTrue(menuManagementSystem.addDishToCategory("dish2", "category1"));
        assertTrue(menuManagementSystem.isDishInCategory("dish2", "category1"));
    }

    @Test
    public void testAddCategoryDependency() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");

        assertTrue(menuManagementSystem.addCategoryDependency("category1", "category2"));
        assertTrue(menuManagementSystem.hasCategoryDependency("category1", "category2"));

        assertFalse(menuManagementSystem.addCategoryDependency("category1", "category2"));
        assertTrue(menuManagementSystem.hasCategoryDependency("category1", "category2"));
    }

    @Test
    public void testRemoveCategoryDependency() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        menuManagementSystem.addCategoryDependency("category1", "category2");

        assertTrue(menuManagementSystem.removeCategoryDependency("category1", "category2"));
        assertFalse(menuManagementSystem.hasCategoryDependency("category1", "category2"));

        assertFalse(menuManagementSystem.removeCategoryDependency("category1", "category2"));
        assertFalse(menuManagementSystem.hasCategoryDependency("category1", "category2"));
    }

    @Test
    public void testHasCircularDependenciesWith2Categories() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        menuManagementSystem.addCategoryDependency("category1", "category2");
        assertFalse(menuManagementSystem.hasCircularDependencies());
        // Does not allow circular dependencies
        assertFalse(menuManagementSystem.addCategoryDependency("category2", "category1"));
        // Check again to make sure the system is still valid
        assertFalse(menuManagementSystem.hasCircularDependencies());
    }

    @Test
    public void testHasCircularDependenciesWith3Categories() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        menuManagementSystem.addCategory("category3");
        menuManagementSystem.addCategoryDependency("category1", "category2");
        menuManagementSystem.addCategoryDependency("category2", "category3");
        assertFalse(menuManagementSystem.hasCircularDependencies());
        // Does not allow circular dependencies
        assertFalse(menuManagementSystem.addCategoryDependency("category3", "category1"));
        // Check again to make sure the system is still valid
        assertFalse(menuManagementSystem.hasCircularDependencies());
    }

    @Test
    public void testHasCircularDependenciesWith6Categories() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        menuManagementSystem.addCategory("category3");
        menuManagementSystem.addCategory("category4");
        menuManagementSystem.addCategory("category5");
        menuManagementSystem.addCategory("category6");

        menuManagementSystem.addCategoryDependency("category1", "category2");
        menuManagementSystem.addCategoryDependency("category2", "category3");
        menuManagementSystem.addCategoryDependency("category3", "category4");
        menuManagementSystem.addCategoryDependency("category4", "category5");
        menuManagementSystem.addCategoryDependency("category6", "category5");
        menuManagementSystem.addCategoryDependency("category2", "category5");
        menuManagementSystem.addCategoryDependency("category3", "category5");
        menuManagementSystem.addCategoryDependency("category1", "category6");

        assertFalse(menuManagementSystem.hasCircularDependencies());
        // Does not allow circular dependencies
        assertFalse(menuManagementSystem.addCategoryDependency("category5", "category1"));
        // Check again to make sure the system is still valid
        assertFalse(menuManagementSystem.hasCircularDependencies());
    }

    @Test
    public void testGetCategoryOrderEmpty() {
        Sequence<String> order = menuManagementSystem.getCategoryOrder();
        assertNotNull(order);
        assertEquals(0, order.length());
    }

    @Test
    public void testGetCategoryOrderWithoutDependencies() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");

        Sequence<String> order = menuManagementSystem.getCategoryOrder();
        assertNotNull(order);
        assertEquals(2, order.length());
        assertTrue(order.at(0)=="category1" && order.at(1)=="category2" ||
                   order.at(0)=="category2" && order.at(1)=="category1");
    }

    @Test
    public void testGetCategoryOrderWithOneDependency() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        menuManagementSystem.addCategoryDependency("category1", "category2");

        Sequence<String> order = menuManagementSystem.getCategoryOrder();
        assertNotNull(order);
        assertEquals(2, order.length());
        assertTrue(order.at(0)=="category1" && order.at(1)=="category2");
    }

    @Test
    public void testGetCategoryOrderWithTwoDependencies() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        menuManagementSystem.addCategory("category3");
        menuManagementSystem.addCategoryDependency("category1", "category2");
        menuManagementSystem.addCategoryDependency("category2", "category3");
        Sequence<String> order = menuManagementSystem.getCategoryOrder();
        assertNotNull(order);
        assertEquals(3, order.length());
        assertEquals("category1", order.at(0));
        assertEquals("category2", order.at(1));
        assertEquals("category3", order.at(2));
    }

    @Test
    public void testGetAllDishesForCategory() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addDishToCategory("dish1", "category1");
        menuManagementSystem.addDishToCategory("dish2", "category1");
        Set<String> dishes = menuManagementSystem.getAllDishesForCategory("category1");

        assertNotNull(dishes);
        assertEquals(2, dishes.size());
        assertTrue(dishes.exists("dish1"));
        assertTrue(dishes.exists("dish2"));;
    }

    @Test
    public void testGetAllDishesForCategoryNonExistent() {
        assertTrue(menuManagementSystem.getAllDishesForCategory("category1").size()==0);
    }

    @Test
    public void testGetAllDishesForCategoryEmpty() {
        menuManagementSystem.addCategory("category1");
        Set<String> dishes = menuManagementSystem.getAllDishesForCategory("category1");

        assertNotNull(dishes);
        assertEquals(0, dishes.size());
    }

    @Test
    public void testGetAllDishesForCategoryMultipleCategoriesEmpty() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        Set<String> dishes = menuManagementSystem.getAllDishesForCategory("category1");

        assertNotNull(dishes);
        assertEquals(0, dishes.size());
    }

    @Test
    public void testGetAllDishesForCategoryMultipleCategories() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        menuManagementSystem.addDishToCategory("dish1", "category1");
        menuManagementSystem.addDishToCategory("dish2", "category1");
        menuManagementSystem.addDishToCategory("dish3", "category2");
        Set<String> dishes = menuManagementSystem.getAllDishesForCategory("category1");

        assertNotNull(dishes);
        assertEquals(2, dishes.size());
        assertTrue(dishes.exists("dish1"));
        assertTrue(dishes.exists("dish2"));
    }

    @Test
    public void testGetAllDishesForCategoryMultipleCategoriesNonExistent() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        menuManagementSystem.addDishToCategory("dish1", "category1");
        menuManagementSystem.addDishToCategory("dish2", "category2");
        Set<String> dishes = menuManagementSystem.getAllDishesForCategory("category3");
        assertEquals(0, dishes.size());
    }

    @Test
    public void testGetAllDishesForCategoryMultipleCategoriesEmptyNonExistent() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        Set<String> dishes = menuManagementSystem.getAllDishesForCategory("category3");
        assertEquals(0, dishes.size());
    }

    // Add test for generateMenuProposal and generateAllMenuProposals
    @Test
    public void testGenerateMenuProposal3categories() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        menuManagementSystem.addCategory("category3");
        menuManagementSystem.addCategory("category4");
        menuManagementSystem.addCategoryDependency("category1", "category2");
        menuManagementSystem.addCategoryDependency("category2", "category3");
        menuManagementSystem.addCategoryDependency("category1", "category3");
        menuManagementSystem.addCategoryDependency("category2", "category4");
        menuManagementSystem.addDishToCategory("dish1", "category1");
        menuManagementSystem.addDishToCategory("dish2", "category2");
        menuManagementSystem.addDishToCategory("dish3", "category3");
        menuManagementSystem.addDishToCategory("dish4", "category4");
        String[] selectedCategories = {"category1", "category2","category3"};
        Sequence<String> menu = menuManagementSystem.generateMenuProposal(selectedCategories);
        
        assertNotNull(menu);
        assertEquals(3, menu.length());
        assertEquals("dish1", menu.at(0));
        assertEquals("dish2", menu.at(1));
        assertEquals("dish3", menu.at(2));
    }


      // Add test for generateMenuProposal and generateAllMenuProposals
      @Test
      public void testGenerateMenuProposal4Categories() {
          menuManagementSystem.addCategory("category1");
          menuManagementSystem.addCategory("category2");
          menuManagementSystem.addCategory("category3");
          menuManagementSystem.addCategory("category4");
          menuManagementSystem.addCategoryDependency("category1", "category2");
          menuManagementSystem.addCategoryDependency("category2", "category3");
          menuManagementSystem.addCategoryDependency("category2", "category4");
          menuManagementSystem.addCategoryDependency("category1", "category3");
          menuManagementSystem.addDishToCategory("dish1", "category1");
          menuManagementSystem.addDishToCategory("dish2", "category2");
          menuManagementSystem.addDishToCategory("dish3", "category3");
          menuManagementSystem.addDishToCategory("dish4", "category4");
          String[] selectedCategories = {"category1", "category2","category3","category4"};
          Sequence<String> menu = menuManagementSystem.generateMenuProposal(selectedCategories);
          
          assertNotNull(menu);
          assertEquals(4, menu.length());
          assertEquals("dish1", menu.at(0));
          assertEquals("dish2", menu.at(1));
          assertTrue(("dish4" ==  menu.at(2) && "dish4" != menu.at(3))   || ("dish3" ==  menu.at(2) && "dish3" != menu.at(3)));
          assertTrue(("dish4" ==  menu.at(3) && "dish4" != menu.at(2))   || ("dish3" ==  menu.at(3) && "dish3" != menu.at(2)));
      }

    @Test
    public void testGenerateMenuProposalNonExistentCategory() {
        menuManagementSystem.addCategory("category1");
        menuManagementSystem.addCategory("category2");
        menuManagementSystem.addCategory("category3");
        menuManagementSystem.addCategory("category4");
        menuManagementSystem.addCategoryDependency("category1", "category2");
        menuManagementSystem.addCategoryDependency("category2", "category3");
        menuManagementSystem.addCategoryDependency("category2", "category4");
        menuManagementSystem.addCategoryDependency("category1", "category3");
        menuManagementSystem.addDishToCategory("dish1", "category1");
        menuManagementSystem.addDishToCategory("dish2", "category2");
        menuManagementSystem.addDishToCategory("dish3", "category3");
        menuManagementSystem.addDishToCategory("dish4", "category4");
        String[] selectedCategories = {"category1", "category2","category3","category5"};
        Exception exception = assertThrows(Exception.class, () -> {
            menuManagementSystem.generateMenuProposal(selectedCategories);
        });
        assertEquals("Contains non-exist category names", exception.getMessage());
    }

    @Test
    public void testGenerateAllPossibleMenuProposals() {
        // Provide you own test cases
    }
}