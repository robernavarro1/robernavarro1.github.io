/**
 * Generic FIFO queue interface (classroom Queues 2 version).
 * Note: size() is NOT declared here; it is added only in ArrayQueue.
 */
public interface Queue<E> {
    void add(E element);   // add to rear
    E remove();            // remove from front
    E element();           // read front without removing
    boolean isEmpty();
}
