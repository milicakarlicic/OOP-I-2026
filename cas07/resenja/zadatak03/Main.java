package caso07.zadatak03;


public class Main {

    static void main() {
        Lik ana = new LikHodaBezi("Ana");
        Lik marko = new LikVoziAgresivan("Marko");

        ana.kreciSe();
        ana.reakcijaNaOpasnost();

        marko.kreciSe();
        marko.reakcijaNaOpasnost();
    }

}
