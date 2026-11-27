package caso07.zadatak03;

public class LikHodaAgresivan extends Lik {
    public LikHodaAgresivan(String ime) {
        super(ime);
    }

    @Override
    public void kreciSe() {
        System.out.println(getIme() + " hoda");
    }

    @Override
    public void reakcijaNaOpasnost() {
        System.out.println(getIme() + " agresivan");
    }
}
