package cas11.zadatak03;

public class Rezervacija {
    private final String ime;
    private final String prezime;
    private final int godine;
    private final String destinacija;

    public Rezervacija(String ime, String prezime, int godine, String destinacija) {
        this.ime = ime;
        this.prezime = prezime;
        this.godine = godine;
        this.destinacija = destinacija;
    }

    @Override
    public String toString() {
        return "Rezervacija: " +
                "ime - " + ime +
                ", prezime - " + prezime +
                ", godine - " + godine +
                ", destinacija - " + destinacija;
    }
}
