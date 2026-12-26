package cas11.zadatak04;

public class ParsiranjeRezervacije {

    public static Rezervacija parsirajRezervaciju(String linija)
             throws NeispravanRedIzuzetak {
        String[] delovi = linija.split(",");

        if (delovi.length != 4) {
            throw new NeispravanRedIzuzetak("Broj elemenata je nevalidan!");
        }

        if (delovi[0].isBlank() || delovi[1].isBlank()
        || delovi[3].isBlank()) {
            throw new NeispravanRedIzuzetak("Niske nisu validne!");
        }

        int godine;
        try {
            godine = Integer.parseInt(delovi[2]);
        } catch (NumberFormatException e) {
            throw new NeispravanRedIzuzetak("Neispravan format broja!", e);
        }

        if (godine < 0 || godine > 120) {
            throw new NeispravanRedIzuzetak("Godine nisu u validnom opsegu!");
        }

        return new Rezervacija(
                delovi[0],
                delovi[1],
                godine,
                delovi[3]
        );
    }
}
