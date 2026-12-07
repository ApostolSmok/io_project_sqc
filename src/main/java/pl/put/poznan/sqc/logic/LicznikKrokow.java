package pl.put.poznan.sqc.logic;

/**
 * Zlicza wszystkie kroki scenariusza, również te zagnieżdżone
 * na dowolnym poziomie. Wykorzystuje wzorzec Wizytator do odwiedzania
 * scenariusza i jego kroków.
 */
public class LicznikKrokow implements Wizytator {

    /** Liczba kroków odwiedzonych od rozpoczęcia analizy bieżącego scenariusza. */
    private int liczbaKrokow;

    /**
     * Rozpoczyna liczenie kroków w podanym scenariuszu. Zeruje licznik
     * i odwiedza każdy krok najwyższego poziomu. Dla pustego scenariusza
     * wynik wynosi zero.
     *
     * @param scenariusz scenariusz, którego kroki mają zostać policzone
     */
    @Override
    public void odwiedz(Scenariusz scenariusz) {
        liczbaKrokow = 0;

        for (Krok krok : scenariusz.getKroki()) {
            krok.akceptuj(this);
        }
    }

    /**
     * Zwiększa licznik o jeden dla bieżącego kroku, a następnie
     * rekurencyjnie odwiedza wszystkie jego podkroki.
     *
     * @param krok aktualnie odwiedzany krok scenariusza
     */
    @Override
    public void odwiedz(Krok krok) {
        liczbaKrokow++;

        for (Krok podkrok : krok.getPodkroki()) {
            podkrok.akceptuj(this);
        }
    }

    /**
     * Zwraca bieżący wynik liczenia.
     *
     * @return liczba dotychczas odwiedzonych kroków
     */
    public int getLiczbaKrokow() {
        return liczbaKrokow;
    }
}