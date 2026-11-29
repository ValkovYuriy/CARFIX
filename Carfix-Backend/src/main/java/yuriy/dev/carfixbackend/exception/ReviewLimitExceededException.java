package yuriy.dev.carfixbackend.exception;

public class ReviewLimitExceededException extends RuntimeException {
    public ReviewLimitExceededException(String message) {
        super(message);
    }
}
