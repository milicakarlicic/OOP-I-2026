package caso07.zadatak04;

public class Main {

    static void main() {
        // lik -> hoda, vozi
        // likhoda, likvozi

        Lik ana = new Lik("Ana", new Hodanje());
        Lik marko = new Lik("Marko", new Voznja());

        ana.kreciSe();
        marko.kreciSe();
    }
}
