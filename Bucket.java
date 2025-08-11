/*
 * AUTHOR: Steve Lim
 * EMAIL: slim29@u.rochester.edu
 */

public class Bucket<Key> {
    enum Status {
        EMPTY_SINCE_START,
        EMPTY_AFTER_REMOVAL,
        FULL
    }

    private Key key;
    private Status status;
    
    public Bucket(Key k, Status s) {
        this.key = k;
        this.status = s;
    }

    public Bucket() {
        this.key = null;
        this.status = null;
    }

    public Key getKey() {
        return this.key;
    }

    public void setKey(Key key) {
        this.key = key;
    }

    public Status getStatus() {
        return this.status;
    }

    public void setStatus(Status s) {
        this.status = s;
    }
}