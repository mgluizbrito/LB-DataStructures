package LinearStructureImpl;

import exception.EmptyVectorException;
import exception.FullVectorException;
import exception.VectorInvalidPositionException;
import interfaces.LinearStructure;

public abstract class AbstractLinearStructure implements LinearStructure {

    protected Object[] vector;
    protected int end = 0;

    public AbstractLinearStructure(int size){
        vector = new Object[size];
    }

    public AbstractLinearStructure() {
        this(4);
    }

    @Override
    public void add(Object obj) {
        insert(end, obj);
    }

    public void insert(int pos, Object obj) {
        if (pos < 0 || pos > end)
            throw new VectorInvalidPositionException(pos);
        if (end == capacity())
            throw new FullVectorException();

        end++;
        for (int i = end-1; i > pos; i--) {
            vector[i] = vector[i-1];
        }

        vector[pos] = obj;
    }

    public Object remove(int index) {
        if (isEmpty()) throw new EmptyVectorException();

        Object aux = element(index);
        for (int i = index+1 ; i < end; i++) {
            vector[i-1] = vector[i];
        }

        end--;
        vector[end] = null;
        return aux;
    }

    @Override
    public Object element(int pos) {
        if (pos < 0 || pos > end)
            throw new VectorInvalidPositionException(pos);

        return vector[pos];
    }

    @Override
    public int capacity() {
        return vector.length;
    }

    @Override
    public int length() {
        return end;
    }

    @Override
    public boolean isFull() {
        return end == capacity();
    }

    @Override
    public boolean isEmpty() {
        return end == 0;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder("[");

        for (int i = 0; i < end; i++) {
            sb.append(vector[i]);
            if (i < end - 1) sb.append(", ");
        }

        sb.append("]");
        return sb.toString();
    }
}
