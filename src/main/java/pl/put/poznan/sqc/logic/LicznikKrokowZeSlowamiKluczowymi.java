package pl.put.poznan.sqc.logic;

import java.util.regex.Pattern;

/**
 * Zlicza kroki scenariusza rozpoczynające się od słowa kluczowego
 * (IF, ELSE, FOR EACH). Analizuje również wszystkie zagnieżdżone podkroki
 * na dowolnym poziomie. Wykorzystuje wzorzec Wizytator.
 */
public class LicznikKrokowZeSlowamiKluczowymi implements Wizytator {

    private static final Pattern SLOWO_KLUCZOWE =
            Pattern.compile("^(?:IF|ELSE|FOR\\s+EACH)(?=\\s|:|$)");

    /** Liczba kroków ze słowem kluczowym w bieżącej analizie. */
    private int liczbaKrokow;

    /**
     * Rozpoczyna liczenie w podanym scenariuszu. Zeruje licznik
     * i odwiedza każdy krok najwyższego poziomu. Scenariusz bez kroków
     * ze słowami kluczowymi daje wynik zero.
     *
     * @param scenariusz scenariusz, który ma zostać przeanalizowany
     */
    @Override
    public void odwiedz(Scenariusz scenariusz) {
        liczbaKrokow = 0;

        for (Krok krok : scenariusz.getKroki()) {
            krok.akceptuj(this);
        }
    }

    /**
     * Zwiększa licznik o jeden, jeżeli krok zaczyna się od słowa
     * kluczowego, a następnie rekurencyjnie odwiedza jego podkroki.
     *
     * @param krok aktualnie odwiedzany krok scenariusza
     */
    @Override
    public void odwiedz(Krok krok) {
        if (zaczynaSieOdSlowaKluczowego(krok.getTekst())) {
            liczbaKrokow++;
        }

        for (Krok podkrok : krok.getPodkroki()) {
            podkrok.akceptuj(this);
        }
    }

    /**
     * Sprawdza, czy tekst kroku rozpoczyna się od słowa kluczowego.
     *
     * @param tekst treść kroku
     * @return true, jeżeli krok zaczyna się od IF, ELSE lub FOR EACH
     */
    private boolean zaczynaSieOdSlowaKluczowego(String tekst) {
        return tekst != null
                && SLOWO_KLUCZOWE.matcher(tekst.strip()).find();
    }

    /**
     * Zwraca wynik ostatniej analizy.
     *
     * @return liczba kroków rozpoczynających się od słowa kluczowego
     */
    public int getLiczbaKrokow() {
        return liczbaKrokow;
    }
}
