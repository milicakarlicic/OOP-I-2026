package cas11.zadatak07;

public class Main {

    public static int rezervisi(int kapacitet, int zauzece) {
        assert kapacitet > 0 : "Kapacitet mora biti pozitivan!";
        assert zauzece >= 0 : "Zauzece mora biti nenegativno!";
        assert zauzece <= kapacitet : "Zauzece mora biti manje ili" +
                " jednako od kapaciteta!";

        return kapacitet - zauzece;
    }

    static void main() {
        // u konfiguraciji za pokretanje dodati VM opciju -ea
        System.out.println("Status tvrdnji: " +
                Main.class.desiredAssertionStatus());

        System.out.println(rezervisi(100, 10));
    }
}
