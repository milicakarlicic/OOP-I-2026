package caso07.zadatak03;

public class LikVoziAgresivan extends Lik {
    public LikVoziAgresivan(String ime) {
        super(ime);
    }

    @Override
    public void kreciSe() {
        System.out.println(getIme() + " vozi");
    }

    @Override
    public void reakcijaNaOpasnost() {
        System.out.println(getIme() + " agresivan");
    }
}
