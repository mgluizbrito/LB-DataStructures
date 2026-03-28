package exception;

public class VectorInvalidPositionException extends RuntimeException {
    public VectorInvalidPositionException(int positon) {
        super("pos=" + positon + "is an invalid position");
    }
}
