package caso07.zadatak02;

public abstract class Lik {
    private String ime;

    public Lik(String ime) {
        this.ime = ime;
    }

    public String getIme() {
        return ime;
    }

    public abstract void kreciSe();
}
