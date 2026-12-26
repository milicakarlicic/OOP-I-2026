package cas11.zadatak05;

public class NeispravanRedIzuzetak extends Exception {
    public NeispravanRedIzuzetak(String message) {
        super(message);
    }

    public NeispravanRedIzuzetak(String message, Throwable cause) {
        super(message, cause);
    }
}