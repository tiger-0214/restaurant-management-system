package ds1;

import ds1.basicDS.Sequence;

public interface MenuManagementSystem {

    // --- Category and Dependency Management ---

    /**
     * Adds a new category to the system.
     * @param categoryName the name of the category to add
     * @return true if the category was added successfully, false if it already exists
     */
    boolean addCategory(String categoryName);

    /**
     * Checks if a category exists in the system.
     * @param categoryName the name of the category to check
     * @return true if the category exists, false otherwise
     */
    boolean hasCategory(String categoryName);


    /**
     * Adds a dish to a specific category.
     * @param dishName the name of the dish to add
     * @param categoryName the name of the category to which the dish belongs
     * @return true if the dish was added successfully, false if the category does not exist
     */
    boolean addDishToCategory(String dishName, String categoryName);

    /**
     * Checks if a dish exists in a specific category.
     * @param dishName the name of the dish to check
     * @param categoryName the name of the category to check
     * @return true if the dish exists in the category, false otherwise
     */
    boolean isDishInCategory(String dishName, String categoryName);

    /**
     * Adds a dependency between two categories.
     * @param prerequisiteCategory the name of the prerequisite category
     * @param dependentCategory the name of the dependent category
     * @return true if the dependency was added successfully, false if it would create a cycle
     */
    boolean addCategoryDependency(String prerequisiteCategory, String dependentCategory);

    /**
     * Checks if a dependency exists between two categories.
     * @param prerequisiteCategory the name of the prerequisite category
     * @param dependentCategory the name of the dependent category
     * @return true if the dependency exists, false otherwise
     */
    boolean hasCategoryDependency(String prerequisiteCategory, String dependentCategory);

    /**
     * Removes a dependency between two categories.
     * @param prerequisiteCategory the name of the prerequisite category
     * @param dependentCategory the name of the dependent category
     * @return true if the dependency was removed successfully, false if it does not exist
     */
    boolean removeCategoryDependency(String prerequisiteCategory, String dependentCategory);

    /**
     * Returns a valid order of categories based on their dependencies.
     * @return a list of category names in topological order, or null if a cycle exists
     */
    Sequence<String> getCategoryOrder();

    /**
     * Checks if there are circular dependencies in the category system.
     * @return true if there are circular dependencies, false otherwise
     */
    boolean hasCircularDependencies();

    /**
     * Retrieves all dishes belonging to a specific category.
     * @param categoryName the name of the category
     * @return a list of dish names in the category, or null if the category does not exist
     */
    Set<String> getAllDishesForCategory(String categoryName);

    // --- Menu Proposal Generation ---

    /**
     * Generates a menu proposal with the specified number of steps.
     * @param steps the number of categories to include in the menu
     * @return a list of category and dish pairs representing the menu, or null if it cannot be generated
     */
    Sequence<String> generateMenuProposal(String[] selectedCategories);

    /**
     * Generates a sequence of all possible menu proposals respecting the category
     *  dependency order and using only the categories in the list.
     */
    Sequence<Sequence<String>> generateAllPossibleMenuProposals(String[] selectedCategories);  
}

