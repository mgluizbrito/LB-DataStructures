package LinearStructureImpl;

import exception.EmptyVectorException;
import interfaces.LinearDeque;

public class DequeSubclass extends AbstractLinearStructure implements LinearDeque {

    public DequeSubclass(int cap) {
        super(cap);
    }

    public DequeSubclass() {
        super();
    }

    @Override
    public void addFirst(Object obj) {
        insert(0, obj);
    }

    @Override
    public void addLast(Object obj) {
        add(obj);
    }

    @Override
    public Object removeFirst() {
        return remove(0);
    }

    @Override
    public Object removeLast() {
        return remove(this.length() - 1);
    }

    @Override
    public Object first() {
        if (isEmpty()) throw new EmptyVectorException();
        return element(0);
    }

    @Override
    public Object last() {
        if (isEmpty()) throw new EmptyVectorException();
        return element(length() - 1);
    }
}
