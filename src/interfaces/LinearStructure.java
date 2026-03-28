package interfaces;

public interface LinearStructure {

    void add(Object obj);

    Object element(int pos);

    int capacity();

    int length();

    boolean isFull();

    boolean isEmpty();

    String toString();
}
