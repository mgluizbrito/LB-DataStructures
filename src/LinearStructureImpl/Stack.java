package LinearStructureImpl;

import interfaces.LinearStackStructure;

public class Stack implements LinearStackStructure {

    private List list;

    public Stack(int size) {
        list = new List(size);
    }

    public Stack() {
        this(4);
    }

    @Override
    public void add(Object obj) {
        list.add(obj);
    }

    @Override
    public Object remove() {
        return list.remove(list.length() - 1);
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
