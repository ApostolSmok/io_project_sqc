package pl.put.poznan.sqc.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class LicznikKrokowZeSlowamiKluczowymiTest {

    private final LicznikKrokowZeSlowamiKluczowymi licznik =
            new LicznikKrokowZeSlowamiKluczowymi();

    private int policz(List<Krok> kroki) {
        Scenariusz scenariusz = new Scenariusz(
                "Dodanie książki",
                List.of("Bibliotekarz"),
                "System",
                kroki
        );

        scenariusz.akceptuj(licznik);
        return licznik.getLiczbaKrokow();
    }

    @Test
    void pustyScenariuszDajeZero() {
        assertEquals(0, policz(List.of()));
    }

    @Test
    void scenariuszBezSlowKluczowychDajeZero() {
        List<Krok> kroki = List.of(
                new Krok("Bibliotekarz dodaje książkę.", List.of()),
                new Krok("System wyświetla formularz.", List.of())
        );

        assertEquals(0, policz(kroki));
    }

    @Test
    void liczyWszystkieSlowaKluczowe() {
        List<Krok> kroki = List.of(
                new Krok("IF: Bibliotekarz dodaje książkę.", List.of()),
                new Krok("ELSE: System wyświetla błąd.", List.of()),
                new Krok("FOR EACH egzemplarz:", List.of())
        );

        assertEquals(3, policz(kroki));
    }

    @Test
    void liczyZagniezdzoneKrokiNaWieluPoziomach() {
        Krok poziom3 = new Krok("FOR EACH egzemplarz:", List.of());
        Krok poziom2 = new Krok("System prezentuje egzemplarze.", List.of(poziom3));
        Krok poziom1 = new Krok("IF: Bibliotekarz dodaje egzemplarze", List.of(poziom2));

        assertEquals(2, policz(List.of(poziom1)));
    }

    @Test
    void liczyPrzykladowyScenariuszZOpisuProjektu() {
        Krok forEach = new Krok("FOR EACH egzemplarz:", List.of(
                new Krok("Bibliotekarz wybiera opcję dodania egzemplarza", List.of()),
                new Krok("System prosi o podanie danych egzemplarza", List.of())
        ));
        Krok ifKrok = new Krok("IF: Bibliotekarz pragnie dodać egzemplarze książki", List.of(
                new Krok("Bibliotekarz wybiera opcję definiowania egzemplarzy", List.of()),
                new Krok("System prezentuje zdefiniowane egzemplarze", List.of()),
                forEach
        ));

        List<Krok> kroki = List.of(
                new Krok("Bibliotekarz wybiera opcję dodania nowej pozycji książkowej", List.of()),
                new Krok("Wyświetla się formularz.", List.of()),
                ifKrok,
                new Krok("Bibliotekarz zatwierdza dodanie książki.", List.of())
        );

        assertEquals(2, policz(kroki));
    }

    @Test
    void nieLiczySlowaKtoreTylkoZaczynajaSieOdSlowaKluczowego() {
        List<Krok> kroki = List.of(
                new Krok("IFRS jest standardem.", List.of()),
                new Krok("ELSEWHERE nic się nie dzieje.", List.of())
        );

        assertEquals(0, policz(kroki));
    }

    @Test
    void nieLiczySlowaKluczowegoWSrodkuKroku() {
        List<Krok> kroki = List.of(
                new Krok("Bibliotekarz wybiera IF z listy.", List.of())
        );

        assertEquals(0, policz(kroki));
    }

    @Test
    void ignorujeKrokZBrakiemTekstu() {
        assertEquals(0, policz(List.of(new Krok(null, List.of()))));
    }

    @Test
    void czysciWynikPrzedKolejnaAnaliza() {
        policz(List.of(new Krok("IF: Brak danych.", List.of())));

        assertEquals(0, policz(List.of(
                new Krok("System zapisuje dane.", List.of())
        )));
    }
}
