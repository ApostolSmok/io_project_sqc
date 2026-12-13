package pl.put.poznan.sqc.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class WykrywaczKrokowBezAktoraTest {

    private final WykrywaczKrokowBezAktora wykrywacz =
            new WykrywaczKrokowBezAktora();

    private List<String> sprawdz(List<Krok> kroki) {
        Scenariusz scenariusz = new Scenariusz(
                "Dodanie książki",
                List.of("Bibliotekarz"),
                "System",
                kroki
        );

        scenariusz.akceptuj(wykrywacz);
        return wykrywacz.getKrokiBezAktora();
    }

    @Test
    void pustyScenariuszZwracaPustaListe() {
        assertEquals(List.of(), sprawdz(List.of()));
    }

    @Test
    void poprawneKrokiZwracajaPustaListe() {
        List<Krok> kroki = List.of(
                new Krok("Bibliotekarz dodaje książkę.", List.of()),
                new Krok("System wyświetla formularz.", List.of())
        );

        assertEquals(List.of(), sprawdz(kroki));
    }

    @Test
    void wykrywaKrokBezAktora() {
        List<Krok> kroki = List.of(
                new Krok("Bibliotekarz dodaje książkę.", List.of()),
                new Krok("Wyświetla się formularz.", List.of())
        );

        assertEquals(
                List.of("Wyświetla się formularz."),
                sprawdz(kroki)
        );
    }

    @Test
    void ignorujeSlowaKluczowe() {
        List<Krok> kroki = List.of(
                new Krok("IF: Bibliotekarz dodaje książkę.", List.of()),
                new Krok("ELSE: System wyświetla błąd.", List.of()),
                new Krok("FOR EACH System sprawdza dane.", List.of())
        );

        assertEquals(List.of(), sprawdz(kroki));
    }

    @Test
    void wykrywaZagniezdzoneKrokiBezAktora() {
        Krok podkrok = new Krok(
                "Zapisano dane.",
                List.of()
        );

        Krok krok = new Krok(
                "Bibliotekarz podaje dane.",
                List.of(podkrok)
        );

        assertEquals(
                List.of("Zapisano dane."),
                sprawdz(List.of(krok))
        );
    }

    @Test
    void wykrywaKrokiNaWieluPoziomachZagniezdzenia() {
        Krok poziom3 = new Krok(
                "Zatwierdzono operację.",
                List.of()
        );

        Krok poziom2 = new Krok(
                "Zapisano dane.",
                List.of(poziom3)
        );

        Krok poziom1 = new Krok(
                "System sprawdza dane.",
                List.of(poziom2)
        );

        assertEquals(
                List.of("Zapisano dane.", "Zatwierdzono operację."),
                sprawdz(List.of(poziom1))
        );
    }

    @Test
    void wykrywaBrakAktoraPoSlowieKluczowym() {
        List<Krok> kroki = List.of(
                new Krok("IF: Brak danych.", List.of()),
                new Krok("ELSE: Wyświetlono błąd.", List.of()),
                new Krok("FOR EACH egzemplarz:", List.of())
        );

        assertEquals(
                List.of(
                        "IF: Brak danych.",
                        "ELSE: Wyświetlono błąd.",
                        "FOR EACH egzemplarz:"
                ),
                sprawdz(kroki)
        );
    }

    @Test
    void nieUznajeFragmentuNazwyZaAktora() {
        List<Krok> kroki = List.of(
                new Krok("Systemowy komunikat błędu.", List.of())
        );

        assertEquals(
                List.of("Systemowy komunikat błędu."),
                sprawdz(kroki)
        );
    }

    @Test
    void czysciWynikiPrzedKolejnaAnaliza() {
        sprawdz(List.of(
                new Krok("Zapisano dane.", List.of())
        ));

        assertEquals(
                List.of(),
                sprawdz(List.of(
                        new Krok("System zapisuje dane.", List.of())
                ))
        );
    }
}