package cas09.zadatak03;

public class Paket<T> {
    private T sadrzaj; // T, V, E,...

    public Paket(T sadrzaj) {
        this.sadrzaj = sadrzaj;
    }

    public T getSadrzaj() {
        return sadrzaj;
    }

    public void setSadrzaj(T sadrzaj) {
        this.sadrzaj = sadrzaj;
    }

    @Override
    public String toString() {
        return "Paket: " +
                "sadrzaj = " + sadrzaj;
    }
}
