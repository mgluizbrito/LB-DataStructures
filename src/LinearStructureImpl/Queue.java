package LinearStructureImpl;

import interfaces.LinearQueueStructure;

public class Queue implements LinearQueueStructure {

    private List list;

    public Queue(int size) {
        list = new List(size);
    }

    public Queue() {
        list = new List(4);
    }

    @Override
    public void add(Object obj) {
        list.add(obj);
    }

    @Override
    public Object remove() {
        return list.remove(0);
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
        return list.isFull();
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
