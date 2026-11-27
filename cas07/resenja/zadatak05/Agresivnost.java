package caso07.zadatak05;

public class Agresivnost implements ReakcijaNaOpasnost {
    @Override
    public void reakcijaNaOpasnost(String ime) {
        System.out.println(ime + " agresivan");
    }
}
