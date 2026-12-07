package cas08.zadatak02;

public class Main {

    static void main() {
        Porudzbina porudzbina = new NovaPorudzbina(1001);
        Porudzbina originalnaPorudzbina = porudzbina;

        porudzbina = porudzbina.plati();
        porudzbina = porudzbina.posalji();

        System.out.println(porudzbina.stanje());
        System.out.println(originalnaPorudzbina.stanje());

        System.out.println(porudzbina == originalnaPorudzbina);
    }
}
