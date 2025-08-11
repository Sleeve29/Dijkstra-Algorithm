/*
 * AUTHOR: Steve Lim
 * EMAIL: slim29@u.rochester.edu
 */
import java.security.InvalidParameterException;
import java.security.Key;
import java.util.NoSuchElementException;
import java.util.ArrayList;
import java.util.Comparator;

public class UR_Heap_Implemented<T> {
    Object[] heap;
    private int filled = 0;
    Comparator<Node> comparator;


    public int compareElements(Node x, Node y) {
        if (comparator != null) {
            return comparator.compare(x, y);
            
        }

        else {
            throw new InvalidParameterException("x and y must be of type Node");	
        }
        
        
    }
    public UR_Heap_Implemented() {
        heap = new Object[10];
    }
    public UR_Heap_Implemented(int s) {
        heap = new Object[s];
    }

    public UR_Heap_Implemented(Object[] heap) {
        this.heap = heap;
        heapify();
    }

    public UR_Heap_Implemented(Comparator<Node> comparator) {
        this.comparator = comparator;
        heap = new Node[10];
    }

    public void insert(T item) {
        heap[filled] = item;
        bubbleUp(filled);
        if (filled == heap.length - 1) { // resize
            resize();
        }
        //System.out.println("\nin insert: put " + ((Node) heap[filled]).getID() + " in " + filled);
        filled++;

    }

    public void resize() {
        Object[] newHeap = new Object[heap.length * 2];
        for (int i = 0; i < heap.length; i++) {
            newHeap[i] = heap[i];
        }
        heap = newHeap;
    }

    public void bubbleUp(int index) {
        //System.out.println("\nin bubbleUp: index is " + index);
        while (index > 0) {
            int parentIndex = (index -1) / 2;
            //System.out.println(heap[index].getClass() + " " + heap[parentIndex].getClass());
            if (compareElements((Node) heap[index], (Node) (heap[parentIndex])) == 1 ||
                compareElements((Node) heap[index], (Node) (heap[parentIndex])) == 0) {
                return;
                
            }
            else {
                swap(index, parentIndex);
                index = parentIndex;
            }
        }
    }

    public void swap(int i1, int i2) {
        Object temp = heap[i1];
        heap[i1] = heap[i2];
        heap[i2] = temp;
    }

    public boolean isEmpty() {
        if (heap[0] == null) return true;
        else return false;
    }

    public int size() {
        return heap.length;
    }

    public T deleteMin() {
        T val = (T) heap[0];
        T newVal = (T) heap[getLast()];
        heap[0] = newVal;
        heap[getLast()] = null;
        bubbleDown(0);
        filled--;
        //System.out.println("deleteMin yields " + ((Node) newVal).getID() + " with a weight of: " + ((Node) newVal).getDistance());
        return val;
    }
    
    public int getLast() {
        for (int i = heap.length-1; i > 0; i--){
            if (heap[i] != null) return i;
        }
        return 0;
    }

    public void bubbleDown(int index) {
        int childIndex = 2 * index + 1;
        T value = (T) heap[index];
        while (childIndex < getLast()) {
            // find min among node and children
            T min = value;
            int minIndex = -1;
            for (int i = 0; i < 2 && i + childIndex < heap.length; i++) {
                if (compareElements((Node) heap[i + childIndex], (Node) min) == -1) {
                    min = (T) heap[i + childIndex];
                    minIndex = i + childIndex;
                }
            }
            
            if (min == value) return;

            else {
                swap(index, minIndex);
                index = minIndex;
                childIndex = 2 * index + 1;
            }
        }
    }

    public void heapify() {
        for (int i = heap.length / 2 - 1; i >= 0; i--) {
            bubbleDown(i);
        }
        for (int i = heap.length - 1; i > 0; i--) {
            swap (0, i);
            bubbleDown(0);
        }
        bubbleDown(0);


    }
   
    public void printHeap() {
        int counter = 0;
        int level = 1;
        for (Object item : heap) {
            item = (T) item;
            if (item == null) {
                counter++;
                continue;
            }
            System.out.print(item + " ");
            counter ++;
            if (counter == level) {
                System.out.println();
                counter = 0;
                level *= 2;
            }
        }
    }

}