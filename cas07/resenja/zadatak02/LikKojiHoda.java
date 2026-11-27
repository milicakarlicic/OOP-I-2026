package caso07.zadatak02;

public class LikKojiHoda extends Lik {

    public LikKojiHoda(String ime) {
        super(ime);
    }

    @Override
    public void kreciSe() {
        System.out.println(getIme() + " hoda");
    }
}
