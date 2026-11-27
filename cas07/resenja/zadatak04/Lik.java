package caso07.zadatak04;

public class Lik {
    private String ime;
    private NacinKretanja nacinKretanja;

    public Lik(String ime, NacinKretanja nacinKretanja) {
        this.ime = ime;
        this.nacinKretanja = nacinKretanja;
    }

    public String getIme() {
        return ime;
    }

    public void kreciSe() {
        nacinKretanja.kreciSe(ime);
    }
}
