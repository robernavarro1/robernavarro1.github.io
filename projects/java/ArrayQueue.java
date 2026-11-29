/**
 * Circular array implementation of a generic queue.
 *  - front: index of the item at the front (next to be removed)
 *  - rear : index where the next item will be added
 *  - unused array cells hold null
 * Assignment 6 changes: capacity set to 30, new field count, new method size().
 */
public class ArrayQueue<E> implements Queue<E> {

    private static final int CAPACITY = 30;   // Assignment 6: capacity 30

    private E[] q;
    private int front;
    private int rear;
    private int count;                        // Assignment 6: number of items stored

    @SuppressWarnings("unchecked")
    public ArrayQueue() {
        q = (E[]) new Object[CAPACITY];
        front = 0;
        rear = 0;
        count = 0;                            // Assignment 6
    }

    @Override
    public void add(E element) {
        if (isFull()) {
            throw new QueueOverflowException("Cannot add " + element + ": queue is full");
        }
        q[rear] = element;
        rear = (rear + 1) % q.length;         // wrap around to index 0 after the last cell
        count++;                              // only after a successful insert
    }

    @Override
    public E remove() {
        if (isEmpty()) {
            throw new EmptyQueueException("Cannot remove: queue is empty");
        }
        E item = q[front];
        q[front] = null;                      // mark the cell as unused (no shifting)
        front = (front + 1) % q.length;       // wrap around
        count--;                              // only after a successful removal
        return item;
    }

    @Override
    public E element() {
        if (isEmpty()) {
            throw new EmptyQueueException("Cannot read element: queue is empty");
        }
        return q[front];
    }

    @Override
    public boolean isEmpty() {
        return q[front] == null;
    }

    public boolean isFull() {
        return q[rear] != null;
    }

    /** Assignment 6: returns the number of items currently in the queue. */
    public int size() {
        return count;
    }
}
