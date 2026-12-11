package cas09.zadatak01;

public class Main {

    static void main() {
        Paket paket = new Paket(new Telefon("Samsung Galaxy A57"));
        System.out.println(paket);

        paket.setSadrzaj(new Knjiga("Dervis i smrt"));
        System.out.println(paket);

        Knjiga sadrzaj = (Knjiga) paket.getSadrzaj();
        //Telefon sadrzaj = (Telefon) paket.getSadrzaj();
        System.out.println(sadrzaj);
    }
}
