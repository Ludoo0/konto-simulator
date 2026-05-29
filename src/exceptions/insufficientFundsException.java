package exceptions;

public class insufficientFundsException extends RuntimeException {
    public insufficientFundsException() {
        super("Insufficient Funds");
    }
}
