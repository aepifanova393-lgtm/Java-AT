package baggage;

public class InvalidBaggageWeightException extends RuntimeException{
    public InvalidBaggageWeightException(String message) {
        super(message);
    }
}
