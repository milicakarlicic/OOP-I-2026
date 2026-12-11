package cas09.zadatak03;

public class RadSaPaketima {

    public static <T> void prebaciSadrzaj(Paket<T> izvor, Paket<T> odrediste) {
        T sadrzaj = izvor.getSadrzaj();
        odrediste.setSadrzaj(sadrzaj);
        izvor.setSadrzaj(null);
    }

}
