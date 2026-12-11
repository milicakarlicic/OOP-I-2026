package cas09.zadatak01;

public class Knjiga {
    private final String naslov;

    public Knjiga(String naslov) {
        this.naslov = naslov;
    }

    @Override
    public String toString() {
        return "knjiga (" + naslov + ")";
    }
}
