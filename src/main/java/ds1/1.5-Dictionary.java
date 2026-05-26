package ds1;

import ds1.basicDS.Sequence;

public interface Dictionary<K extends Comparable<K>, V> {
    // Adds a definition to the dictionary
    void define(K key, V value);

    // Retrieves the definition for a given key
    V get(K key);

    // Remove key
    void remove(K key);

    // Checks if a key is defined in the dictionary
    boolean isDefined(K key);

    // Returns a set of all keys in the dictionary
    Sequence<K> getKeys();

    int size(); // return the number of keys
}