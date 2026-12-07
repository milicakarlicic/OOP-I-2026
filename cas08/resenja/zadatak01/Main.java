package cas08.zadatak01;

public class Main {

    static void main() {
        Porudzbina porudzbina = new NovaPorudzbina(1001);

        System.out.println(porudzbina.stanje());
        porudzbina = porudzbina.plati();
        System.out.println(porudzbina.stanje());
        porudzbina = porudzbina.posalji();
        System.out.println(porudzbina.stanje());
        porudzbina = porudzbina.plati();
        System.out.println(porudzbina.stanje());
    }
}
