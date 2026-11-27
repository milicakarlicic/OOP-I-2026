package caso07.zadatak02;

public class LikKojiVozi extends Lik {
    public LikKojiVozi(String ime) {
        super(ime);
    }

    @Override
    public void kreciSe() {
        System.out.println(getIme() + " vozi");
    }
}
