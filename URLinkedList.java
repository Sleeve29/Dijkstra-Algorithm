/*
 * AUTHOR: Steve Lim
 * EMAIL: slim29@u.rochester.edu
 */
import java.util.Collection;
import java.util.Iterator;

public class URLinkedList<E> implements URList<E>, Iterable<E> {
	
	public URNode<E> headNode = null;
	public URNode<E> tailNode = null;
	
	public URNode<E> getHeadNode() {return headNode;}
	public URNode<E> getTailNode() {return tailNode;}
	
	// Appends the specified element to the end of this list
	@Override
	public boolean add(E e) {
		if (headNode == null) {
			URNode<E> curNode = new URNode<E>(e, null, null);
			headNode = curNode;
			tailNode = curNode;
		}
		
		else {
			URNode<E> curNode = new URNode<E>(e, tailNode, null);
			tailNode.setNext(curNode);
			tailNode = curNode;
		}
		
		return true;
		
	}
	
	// Inserts the specified element at the specified position in this list
	@Override 
	public void add(int index, E element) {
		if (index == 0) {
			URNode<E> newNode = new URNode<E>(element, null, headNode);
			headNode.setPrev(newNode);
			headNode = newNode;
		}
		else {
			URNode<E> curNode = headNode;
			for (int i = 0; i < index - 1; i++) {
				curNode = curNode.next();
			}
			URNode<E> newNode = new URNode<E>(element, curNode, curNode.next());
			
			if (curNode.next() != null) curNode.next().setPrev(newNode);
			if (curNode.next() == null) tailNode = newNode;
			curNode.setNext(newNode);
		}
	}
	
	// Appends all of the elements in the specified collection to the end of this list,
	// in the order that they are returned by the specified collection's iterator
	@Override
	public boolean addAll(Collection<? extends E> c){
		for (E element : c) {
			URNode<E> curNode = new URNode<E>(element, tailNode, null);
			tailNode.setNext(curNode);
			tailNode = curNode;
		}
		return true;
	}
	
	// Inserts all of the elements in the specified collection into this list
	// at the specified position
	@Override
	public boolean addAll(int index, Collection<? extends E> c) {
		// check if index is head node
		if (index == 0) {
			for (E element : c) {
				URNode<E> newNode = new URNode<E>(element, null, headNode);
				headNode.setPrev(newNode);
				headNode = newNode;
			}
		}
		
		else {
			// get to index
			URNode<E> curNode = headNode;
			for (int i = 0; i < index - 1; i++) {
				curNode = curNode.next();
			}
			
			for (E element : c) {
				URNode<E> newNode = new URNode<E>(element, curNode, curNode.next());
				curNode.next().setPrev(newNode);
				curNode.setNext(newNode);
				
				curNode = curNode.next();
			}	
		}
		return true;
	}
	
	// Removes all of the elements from this list
	@Override 
	public void clear() {
		headNode = null;
		tailNode = null;
	}
	
	// Returns true if this list contains the specified element.
	@Override
	public boolean contains(Object o) {
		URNode<E> curNode = headNode;
		while (curNode != null) {
			if (curNode.element().equals(o)) { return true; }
			curNode = curNode.next();
			
		}
		return false;
	}
	
	// Returns true if this list contains all of the elements of the specified collection
	@Override 
	public boolean containsAll(Collection<?> c) {
		// iterate through each element and check if it is in the LinkedList
		for (Object element : c)
		{
			boolean elementConfirmed = false;
			URNode<E> curNode = headNode;
			while (curNode != null) {
				if (curNode.element().equals(element)) elementConfirmed = true;
				curNode = curNode.next();
			}
			
			if (!elementConfirmed) return false;
		}
		
		return true;
	}
	
	// Compares the specified object with this list for equality.
	// Returns true if both contain the same elements. Ignore capacity
	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		
		if (o == null || getClass() != o.getClass()) return false;

		URLinkedList compareO = (URLinkedList) o;
		
		URNode<E> curNode = headNode;
		
		while (curNode != null) {
			if (! compareO.contains(curNode.element()) ) {
				return false;
			}
			curNode = curNode.next();
		}
		
		return true;
	}
	
	// Returns the element at the specified position in this list.
	@Override
	public E get(int index) {
		URNode<E> curNode = headNode;
		for (int i = 0; i < index; i++) {
			curNode = curNode.next();
		}
		
		return curNode.element();
		
		
	}
	
	// Returns the index of the first occurrence of the specified element in this list,
	// or -1 if this list does not contain the element.
	@Override
	public int indexOf(Object o) {
		int returnIndex = -1;
		int count = 0;
		boolean alreadyFound = false;
		
		URNode<E> curNode = headNode;
		
		while (curNode != null) {
			if (curNode.element().equals(o) && !alreadyFound) {
				returnIndex = count;
				alreadyFound = true;
			}
			curNode = curNode.next();
			count++;
		}
		return returnIndex;
	}
	
	// Returns true if this list contains no elements.
	@Override
	public boolean isEmpty() {
		if (headNode == null) return true;
		else return false;
	}
	
	// Returns an iterator over the elements in this list in proper sequence.
	@Override
	public Iterator<E> iterator() {
		Iterator<E> iterator = new Iterator<E>() {
			private URNode<E> curNode = headNode;
			
			@Override
			public boolean hasNext() {
				return curNode != null;
			}
			
			@Override
			public E next() {
				E element = curNode.element();
				curNode = curNode.next();
				return element;
			}
			
			@Override
			public void remove() {
				throw new UnsupportedOperationException();
			}
			
		};
		
		return iterator;
	}
	
	// Removes the element at the specified position in this list
	@Override
	public E remove(int index) {
		URNode<E> curNode = headNode;
		for (int i = 0; i < index; i++) {
			curNode = curNode.next();
		}
				
		if (curNode.next() != null) curNode.prev().setNext(curNode.next());
		
		if (curNode.prev() != null) curNode.next().setPrev(curNode.prev());
		
		if (curNode == headNode) headNode = curNode.next();
		
		if (curNode == tailNode) tailNode = curNode.prev();
		
		return curNode.element();
			
	}
	
	// Removes the first occurrence of the specified element from this list,
	// if it is present
	@Override 
	public boolean remove(Object o) {
		
		URNode<E> curNode = headNode;
		
		while (curNode != null) {
			if (curNode.element().equals(o)) {
				if (size() == 1) {
					headNode = null;
					tailNode = null;
					return true;
				}
				else if (curNode == headNode) {
					headNode = curNode.next();
					headNode.setPrev(null);
				}
				
				else if (curNode == tailNode) {
					tailNode = curNode.prev();
					tailNode.setNext(null);
				}
				
				else {
					curNode.prev().setNext(curNode.next());
					curNode.next().setPrev(curNode.prev());
				}
				
				return true;
			}
			curNode = curNode.next();
		}
		return false;
	}
	
	// Removes from this list all of its elements that are contained
	// in the specified collection
	@Override 
	public boolean removeAll(Collection<?> c) {
		for (Object thing : c) {
			if (contains(thing)) remove(thing);
		}
		
		return true;	
	}
	
	// Replaces the element at the specified position in this list
	// with the specified element
	@Override
	public E set(int index, E element) {
		URNode<E> curNode = headNode;
		for (int i = 0; i < index; i++) {
			curNode = curNode.next();
		}
		
		curNode.setElement(element);
		
		return element;
	}
	
	// Returns the number of elements in this list.
	@Override
	public int size() {
		int returnSize = 0;
		URNode<E> curNode =  headNode;
		while (curNode != null) {
			returnSize++;
			curNode = curNode.next();
		}
		return returnSize;
	}
	
	// Returns a view of the portion of this list
	// between the specified fromIndex, inclusive, and toIndex, exclusive.
	@Override 
	public URList<E> subList(int fromIndex, int toIndex) {
		URList<E> returnList = new URLinkedList<E>();
		
		URNode<E> curNode = headNode;
		for (int i = 0; i < fromIndex + 1; i++) {
			curNode = curNode.next();
		}
		
		for (int i = fromIndex + 1; i < toIndex; i++) {
			returnList.add(curNode.element());
			curNode = curNode.next();
		}
		
		return returnList;
	}
	
	// Returns an array containing all of the elements in this list
	// in proper sequence (from first to the last element).
	@Override
	public Object[] toArray() {
		Object[] returnArray = new Object[size()];
		URNode<E> curNode = headNode;
		for (int i = 0; i < returnArray.length; i++) {
			returnArray[i] = curNode.element();
			curNode = curNode.next();
		}
		
		return returnArray;
	}
	
	// Inserts the specified element at the beginning of this list.
	void addFirst(E e) {
		URNode<E> newNode = new URNode<E> (e, null, headNode);

		if (headNode == null) {
			tailNode = newNode;
		}
		headNode = newNode;
		
	}
	
	// Appends the specified element to the end of this list.
	void addLast(E e) {
		URNode<E> newNode = new URNode<E>(e, tailNode, null);
		tailNode.setNext(newNode);
		tailNode = newNode;
			
	}
	
	// Retrieves, but does not remove, the first element of this list, or returns null if this list is empty
	E peekFirst() {
		if (size() == 0) {return null;}
		else {
			return headNode.element();}
		}
	
	// Retrieves, but does not remove, the last element of this list, or returns null if
	//this list is empty.
	E peekLast() {
		if (size() == 0) {
			return null;
		}
		else {
			return tailNode.element();
		}
	}
	
	// Retrieves and removes the first element of this list, or returns null if this list
	//is empty.
	E pollFirst() {
		E obj = headNode.element();

		if (size() == 1) {
			headNode = null;
			tailNode = null;
		}
		else {
			headNode.next().setPrev(null);
			headNode = headNode.next();
		}
		return obj;
	}
	
	// Retrieves and removes the last element of this list, or returns null if this list
	//is empty.
	E pollLast() {
		E obj = tailNode.element();
		tailNode.prev().setNext(null);
		tailNode = tailNode.prev();
		return obj;
	}
	

}
