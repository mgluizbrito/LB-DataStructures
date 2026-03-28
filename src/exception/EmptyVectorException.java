package exception;

public class EmptyVectorException extends RuntimeException {
    public EmptyVectorException() {
        super("empty vector");
    }
}
