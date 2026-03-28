package interfaces;

public interface LinearStructure {

    void add(Object obj);

    void insert(int pos, Object obj);

    Object remove(int pos);

    Object element(int pos);

    int capacity();

    int length();

    boolean isFull();

    boolean isEmpty();

    String toString();
}
