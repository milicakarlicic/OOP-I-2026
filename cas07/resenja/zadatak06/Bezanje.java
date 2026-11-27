package caso07.zadatak06;

public class Bezanje implements ReakcijaNaOpasnost {
    @Override
    public void reakcijaNaOpasnost(String ime) {
        System.out.println(ime + " bezi");
    }
}
