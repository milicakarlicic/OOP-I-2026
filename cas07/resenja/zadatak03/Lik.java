package caso07.zadatak03;

public abstract class Lik {
    private String ime;

    public Lik(String ime) {
        this.ime = ime;
    }

    public String getIme() {
        return ime;
    }

    public abstract void kreciSe();

    public abstract void reakcijaNaOpasnost();
}
