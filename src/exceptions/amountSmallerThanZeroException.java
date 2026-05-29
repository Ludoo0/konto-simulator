package exceptions;

public class amountSmallerThanZeroException extends RuntimeException {
    public amountSmallerThanZeroException(Double amount) {
        super(String.format("Given amount is smaller than zero (Amount: %.2f)", amount));
    }
}
