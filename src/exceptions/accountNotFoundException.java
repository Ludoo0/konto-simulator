package exceptions;

public class accountNotFoundException extends RuntimeException {
    public accountNotFoundException(String accountName) {
        super(accountName + " account could not be found");
    }
}
