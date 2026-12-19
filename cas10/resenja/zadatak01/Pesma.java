package cas10.zadatak01;

public class Pesma {
    private final String naslov;
    private final String izvodjac;
    private final int trajanje;
    private final Zanr zanr;

    public Pesma(String naslov, String izvodjac, int trajanje, Zanr zanr) {
        this.naslov = naslov;
        this.izvodjac = izvodjac;
        this.trajanje = trajanje;
        this.zanr = zanr;
    }

    @Override
    public String toString() {
        return "Pesma: " +
                "naslov='" + naslov + '\'' +
                ", izvodjac='" + izvodjac + '\'' +
                ", trajanje=" + trajanje +
                ", zanr=" + zanr;
    }
}
