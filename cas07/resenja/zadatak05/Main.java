package caso07.zadatak05;

public class Main {

    static void main() {
        Lik ana = new Lik("Ana", new Hodanje(), new Bezanje());
        Lik marko = new Lik("Marko", new Voznja(), new Agresivnost());

        ana.kreciSe();
        ana.reakcijaNaOpasnost();

        marko.kreciSe();
        marko.reakcijaNaOpasnost();
    }
}
