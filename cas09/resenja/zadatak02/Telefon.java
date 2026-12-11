package cas09.zadatak02;

public class Telefon {
    private final String model;

    public Telefon(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "telefon (" + model + ")";
    }
}
