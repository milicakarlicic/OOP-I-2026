package cas09.zadatak01;

public class Paket {
    private Object sadrzaj;

    public Paket(Object sadrzaj) {
        this.sadrzaj = sadrzaj;
    }

    public Object getSadrzaj() {
        return sadrzaj;
    }

    public void setSadrzaj(Object sadrzaj) {
        this.sadrzaj = sadrzaj;
    }

    @Override
    public String toString() {
        return "Paket: " +
                "sadrzaj = " + sadrzaj;
    }
}
