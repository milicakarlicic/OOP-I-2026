package caso07.zadatak05;

public class Lik {
    private String ime;
    private NacinKretanja nacinKretanja;
    private ReakcijaNaOpasnost reakcijaNaOpasnost;

    public Lik(String ime, NacinKretanja nacinKretanja, ReakcijaNaOpasnost reakcijaNaOpasnost) {
        this.ime = ime;
        this.nacinKretanja = nacinKretanja;
        this.reakcijaNaOpasnost = reakcijaNaOpasnost;
    }

    public String getIme() {
        return ime;
    }

    public void kreciSe() {
        nacinKretanja.kreciSe(ime);
    }

    public void reakcijaNaOpasnost() {
        reakcijaNaOpasnost.reakcijaNaOpasnost(ime);
    }
}
