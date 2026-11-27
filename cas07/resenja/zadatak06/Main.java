package caso07.zadatak06;

public class Main {

    static void main() {
        Lik marko = new Lik("Marko", new Voznja(), new Agresivnost());

        marko.kreciSe();
        marko.setNacinKretanja(new Hodanje());
        marko.kreciSe();
    }
}
