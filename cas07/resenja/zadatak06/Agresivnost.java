package caso07.zadatak06;

public class Agresivnost implements ReakcijaNaOpasnost {
    @Override
    public void reakcijaNaOpasnost(String ime) {
        System.out.println(ime + " agresivan");
    }
}
