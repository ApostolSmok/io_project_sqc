package pl.put.poznan.sqc.logic;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Wykrywa kroki scenariusza, które nie rozpoczynają się
 * od nazwy aktora po pominięciu słów kluczowych.
 * Analizuje również wszystkie zagnieżdżone podkroki.
 */
public class WykrywaczKrokowBezAktora implements Wizytator {

    private static final Pattern SLOWO_KLUCZOWE =
            Pattern.compile("^(?:IF|ELSE|FOR\\s+EACH)(?=\\s|:|$)\\s*:?\\s*");

    private final List<String> aktorzy = new ArrayList<>();
    private final List<String> krokiBezAktora = new ArrayList<>();

    /**
     * Pobiera aktorów scenariusza i rozpoczyna analizę kroków.
     *
     * @param scenariusz analizowany scenariusz
     */
    @Override
    public void odwiedz(Scenariusz scenariusz) {
        aktorzy.clear();
        krokiBezAktora.clear();

        for (String aktor : scenariusz.getAktorzy()) {
            dodajAktora(aktor);
        }

        dodajAktora(scenariusz.getAktorSystemowy());

        for (Krok krok : scenariusz.getKroki()) {
            krok.akceptuj(this);
        }
    }

    /**
     * Sprawdza bieżący krok i rekurencyjnie analizuje
     * wszystkie jego podkroki.
     *
     * @param krok analizowany krok
     */
    @Override
    public void odwiedz(Krok krok) {
        String tekst = krok.getTekst();

        if (!zaczynaSieOdAktora(tekst)) {
            krokiBezAktora.add(tekst);
        }

        for (Krok podkrok : krok.getPodkroki()) {
            podkrok.akceptuj(this);
        }
    }

    /**
     * Dodaje niepustą nazwę aktora do listy aktorów.
     *
     * @param aktor nazwa aktora
     */
    private void dodajAktora(String aktor) {
        if (aktor != null && !aktor.isBlank()) {
            aktorzy.add(aktor.strip());
        }
    }

    /**
     * Sprawdza, czy tekst kroku rozpoczyna się od nazwy
     * aktora po pominięciu słowa kluczowego.
     *
     * @param tekst treść kroku
     * @return true, jeżeli krok rozpoczyna się od aktora
     */
    private boolean zaczynaSieOdAktora(String tekst) {
        if (tekst == null || tekst.isBlank()) {
            return false;
        }

        String tresc = SLOWO_KLUCZOWE.matcher(tekst.strip())
                .replaceFirst("");

        for (String aktor : aktorzy) {
            if (tresc.startsWith(aktor)
                    && (tresc.length() == aktor.length()
                    || Character.isWhitespace(tresc.charAt(aktor.length())))) {
                return true;
            }
        }

        return false;
    }

    /**
     * Zwraca listę kroków nierozpoczynających się od aktora.
     *
     * @return lista oryginalnych tekstów błędnych kroków
     */
    public List<String> getKrokiBezAktora() {
        return new ArrayList<>(krokiBezAktora);
    }
}