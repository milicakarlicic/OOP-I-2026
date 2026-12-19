package cas10.zadatak04;

import java.util.Objects;

public class Pesma implements Comparable<Pesma> {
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

    public String getNaslov() {
        return naslov;
    }

    public String getIzvodjac() {
        return izvodjac;
    }

    public int getTrajanje() {
        return trajanje;
    }

    public Zanr getZanr() {
        return zanr;
    }

    @Override
    public boolean equals(Object o) {
        if (this.getClass() != o.getClass()) {
            return false;
        }
        Pesma p = (Pesma) o;
        return naslov.equals(p.naslov) &&
                izvodjac.equals(p.izvodjac) &&
                trajanje == p.trajanje &&
                zanr == p.zanr;
    }

    @Override
    public int hashCode() {
        return Objects.hash(naslov, izvodjac, trajanje, zanr);
    }

    @Override
    public String toString() {
        return "Pesma: " +
                "naslov='" + naslov + '\'' +
                ", izvodjac='" + izvodjac + '\'' +
                ", trajanje=" + trajanje +
                ", zanr=" + zanr;
    }

    @Override
    public int compareTo(Pesma o) {
        if (naslov.compareTo(o.naslov) == 0) {
            return izvodjac.compareTo(o.izvodjac);
        }
        return naslov.compareTo(o.naslov);
    }
}
