/*
 * AUTHOR: Steve Lim
 * EMAIL: slim29@u.rochester.edu
 */

import java.util.Iterator;
import java.util.Collection;
import java.lang.RuntimeException;

public class UR_Hashtable_Implemented<Key, Value> extends UR_HashTable<Key, Value> {
    private static final int INIT_CAPACITY = 5 ;
    private int capacity = INIT_CAPACITY;
    protected int n; // size of the data set
    protected int m ; // size of the hash table
    protected Bucket<Key>[] buckets;
    Object[] vals;
    int inserts, collisions;
    protected int totalKeys = 0;

    // Constructors

    public UR_Hashtable_Implemented() {
        this.n = INIT_CAPACITY;
        this.m = INIT_CAPACITY;
        buckets = new Bucket[m];
        for (int b = 0; b < buckets.length; b++) {
            buckets[b] = new Bucket(null, Bucket.Status.EMPTY_SINCE_START);
        }
        vals = new Object[n];
        vals = (Value[]) vals;
        inserts = 0;
    }
    public UR_Hashtable_Implemented(int cap) {
        this.n = cap;
        this.m = cap;
        buckets = new Bucket[cap];
        for (int b = 0; b < buckets.length; b++) {
            buckets[b] = new Bucket(null, Bucket.Status.EMPTY_SINCE_START);
        }
        vals = new Object[cap];
        vals = (Value[]) vals;

    }

    @Override
    public void put(Key key, Value val) {
        // figure out initial bucket 
        int bucket = hash(key);
        int bucketsProbed = 0;
        int n = m;
        while (bucketsProbed < n) {
            // insert item to next empty bucket
            if (! buckets[bucket].getStatus() .equals (Bucket.Status.FULL)) {
                vals[bucket] = val;
                //System.out.println("inserting " + key.toString() + " into this bucket: " + bucket);

                buckets[bucket].setStatus(Bucket.Status.FULL);
                buckets[bucket].setKey(key);
                inserts++;

                if (inserts == capacity) {
                    //System.out.println("\nRESIZING. inserts is: " + inserts + " and new capacity is: " + capacity*2 + "\n");
                    resize(capacity * 2);
                    capacity *= 2;
                }
                return;
            }
            // increment bucket index
            bucket = (bucket + 1) % n;

            // increment number of buckets probed
            ++bucketsProbed;
        }
        totalKeys++;
    }

    @Override 
    // returns the value corresponding to the key
    public Value get(Key key) {
        // hash function determines initial bucket
        int bucket = hash(key);
        int bucketsProbed = 0;
        while (! buckets[bucket].getStatus().equals(Bucket.Status.EMPTY_SINCE_START) &&
                bucketsProbed < m) {
                //System.out.println("IN GET, checking in bucket: " + bucket + " key: " + buckets[bucket].getKey());
                //System.out.println("BucketsProbed: " + bucketsProbed + " m: " + m + " status: " + buckets[bucket].getStatus());
                if (buckets[bucket].getStatus().equals(Bucket.Status.FULL) &&
                    buckets[bucket].getKey().equals(key) ) {
                        return (Value) vals[bucket];
                    }

                // increment bucket index
                bucket = (bucket + 1) % m;
                // increment number of buckets probed
                bucketsProbed++;
        }
        //System.out.println("returning null because ! buckets[bucket].getStatus().equals(Bucket.Status.EMPTY_SINCE_START) is " + 
        //! buckets[bucket].getStatus().equals(Bucket.Status.EMPTY_SINCE_START) + " and bucketsProbed < m is " + (bucketsProbed < m) );
        return null;
    }

    @Override
    public void delete(Key key) {
        // hash funcion determines initial bucket
        int bucketIndex = hash(key);
        int bucketsProbed = 0;

        while (! buckets[bucketIndex].getStatus() .equals (Bucket.Status.EMPTY_SINCE_START) &&
                bucketsProbed < m) {
                        
            if (buckets[bucketIndex].getStatus() .equals ( Bucket.Status.FULL) && 
                buckets[bucketIndex].getKey() .equals (key) ) {
                    buckets[bucketIndex].setKey(null);
                    vals[bucketIndex] = null;
                    buckets[bucketIndex].setStatus(Bucket.Status.EMPTY_AFTER_REMOVAL);
                    return;
                }

            // increment bucket index
            bucketIndex = (bucketIndex + 1) % m;

            // increment number of buckets probed
            bucketsProbed++;
        }
    }

    @Override
    //returns the size of the table
    public int size() {
        int keyCount = 0;
        for (Bucket b : buckets) {
            if (b.getKey() != null) {
                keyCount++;
            }
        }

        return keyCount;
    }

    @Override
    // returns whether or not the table is empty
    public boolean isEmpty() {
        for (Bucket b : buckets) {
            if (b.getKey() != null) return false;
        }
        return true;
    }

    @Override
    // returns whether or not the table contains the key
    public boolean contains(Key key) {
        for (Bucket b : buckets) {
            if (b.getKey() .equals (key)) return true;
        }
        return false;
    }

   @Override
   // returns an iterator to iterator through the table
    public Iterator<Key> keys() {
        Iterator<Key> iterator = new Iterator<Key>() {
			int bucketIndex = 0;
			
			@Override
			public boolean hasNext() {
                for (int i = bucketIndex; i < m; i++) {
                    if (buckets[i].getStatus() .equals (Bucket.Status.FULL)) {
                        bucketIndex = i;
                        return true;
                    }
                }
                return false;
			}
			 
			@Override
			public Key next() {
                int index = bucketIndex;
                bucketIndex++;
                //System.out.println("IN NEXT: returning " + buckets[index].getKey());
                return buckets[index].getKey();
			}
			
			@Override
			public void remove() {
				throw new UnsupportedOperationException();
			}
			
		};
		
		return iterator;
   }

    // hashes the key, which must be an integer and returns the hash 
    private int hash(Key key) throws RuntimeException {
        String stringKey = key.toString();
        
        if (stringKey instanceof String) {
            //System.out.println("returning this hash: " + (stringKey.hashCode() % m + m) % m);
            return  (stringKey.hashCode() % m + m) % m;
        }
        else {
            throw new RuntimeException("Key must be of type integer");
        }
    }

    public void resize(int capacity){
        Bucket[] newBuckets = new Bucket[capacity];
        Object[] newValues = new Object[capacity];
        m = capacity;
        n = capacity;

        for (int b = 0; b < newBuckets.length; b++) {
            newBuckets[b] = new Bucket(null, Bucket.Status.EMPTY_SINCE_START);
        }
        for (int i = 0; i < buckets.length; i++) {
            if (! buckets[i].getStatus() .equals (Bucket.Status.FULL)) continue;
            else {
                int bucketIndex = hash(buckets[i].getKey());
                while (newBuckets[bucketIndex].getStatus() .equals (Bucket.Status.FULL)) {
                    bucketIndex = (bucketIndex + 1) % n;
                }
                newBuckets[bucketIndex] = buckets[i];
                newValues[bucketIndex] = vals[i];
                newBuckets[bucketIndex].setStatus(Bucket.Status.FULL);
                //System.out.println("rehashing " + buckets[i].getKey() + " to this index: " + bucketIndex);
            }
            
        }
        buckets = newBuckets;
        vals = newValues;
        //System.out.println("After resizing, m and n are: " + m + " " + n);
    }
    public int getN() {return this.n;}
    public int getM() {return this.m;}
    public int getTotalKeys() {return totalKeys;}
    
    public void printAll() {
        System.out.println("Bucket #\tKey\tValue\tStatus");
        for (int i = 0; i < m; i++) {
            System.out.println(i + "\t\t" + buckets[i].getKey() + "\t" + vals[i] + "\t" + buckets[i].getStatus());
        }
    }
    
}