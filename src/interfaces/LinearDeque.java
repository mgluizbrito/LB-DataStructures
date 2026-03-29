package interfaces;

public interface LinearDeque extends LinearStructure{

    void addFirst(Object obj);

    void addLast(Object obj);

    Object removeFirst();

    Object removeLast();

    Object first();

    Object last();
}
