package ds1;

public interface Set<K extends Comparable<K>> {
    // Adds a element to the set
    void add(K element);
    // Checks if an element is defined in the dictionary
    boolean exists(K element);
    int size(); // return the number of elements
}