package cas08.zadatak04;

public class Porudzbina {
    private int id;
    private Stanje stanje;

    public Porudzbina(int id) {
        this.id = id;
        this.stanje = Stanje.NOVA;
    }

    public void plati() {
        switch (stanje) {
            case Stanje.NOVA -> {
                System.out.println("Nova porudzbina moze da se plati!");
                stanje = Stanje.PLACENA;
            }
            case PLACENA -> System.out.println("Placena porudzbina je vec placena!");
            case POSLATA -> System.out.println("Poslata porudzbina je vec placena!");
            default -> System.out.println("Otkazana porudzbina ne moze da se plati!");
        }
    }

    public void posalji() {
        switch (stanje) {
            case PLACENA -> {
                System.out.println("Placena porudzbina moze da se posalje!");
                stanje = Stanje.POSLATA;
            }
            case NOVA -> System.out.println("Nova porudzbina ne moze da se posalje!");
            case POSLATA -> System.out.println("Poslata porudzbina je vec poslata!");
            default -> System.out.println("Otkazana porudzbina ne moze da se posalje!");
        }
    }

    public void otkazi() {
        switch (stanje) {
            case NOVA -> {
                System.out.println("Nova porudzbina moze da se otkaze!");
                stanje = Stanje.OTKAZANA;
            }
            case PLACENA -> {
                System.out.println("Placena porudzbina moze da se otkaze!");
                stanje = Stanje.OTKAZANA;
            }
            case POSLATA -> System.out.println("Poslata porudzbina ne moze da se otkaze!");
            default -> System.out.println("Otkazana porudzbina je vec otkazana!");
        }
    }

    public String stanje() {
        return stanje.name();
    }
}
