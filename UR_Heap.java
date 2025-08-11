/*
 * AUTHOR: Steve Lim
 * EMAIL: slim29@u.rochester.edu
 */
public interface UR_Heap<T extends Comparable<T>> {
    public void insert(T item);
    public boolean isEmpty();
    public int size();
    public T deleteMax();
}