package ds1.basicDS;

public interface Sequence<T> {
    T at(int i); // Returns the element at index i
    int length();   // Returns the number of elements in the sequence
    void insertAt(int i, T elem); // Inserts element at index i
    void removeAt(int i);     // Removes element at index i
    void insertFront(T elem); // Inserts element at the front
    void insertRear(T elem); // Inserts element at the end
    void insertSorted(T elem); // Inserts element in sorted order
    SequenceIterator<T> getIterator(); // Returns an iterator for the sequence
}