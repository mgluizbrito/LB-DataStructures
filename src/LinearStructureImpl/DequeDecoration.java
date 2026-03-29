package LinearStructureImpl;

import exception.EmptyVectorException;
import interfaces.LinearDeque;

public class DequeDecoration implements LinearDeque {
    private List list;

    public DequeDecoration(int cap) {
        this.list = new List(cap);
    }

    public DequeDecoration(){
        this(4);
    }

    @Override
    public void addFirst(Object obj) {
        list.insert(0, obj);
    }

    @Override
    public void addLast(Object obj) {
        add(obj);
    }

    @Override
    public Object removeFirst() {
        return list.remove(0);
    }

    @Override
    public Object removeLast() {
        return list.remove(this.length() - 1);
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

    @Override
    public void add(Object obj) {
        list.add(obj);
    }

    @Override
    public Object element(int pos) {
        return list.element(pos);
    }

    @Override
    public int capacity() {
        return list.capacity();
    }

    @Override
    public int length() {
        return list.length();
    }

    @Override
    public boolean isFull() {
        return list.isFull();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
