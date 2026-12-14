package pl.put.poznan.sqc.rest;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pl.put.poznan.sqc.logic.LicznikKrokow;
import pl.put.poznan.sqc.logic.LicznikKrokowZeSlowamiKluczowymi;
import pl.put.poznan.sqc.logic.Scenariusz;

import java.util.List;
import pl.put.poznan.sqc.logic.WykrywaczKrokowBezAktora;

@RestController
@RequestMapping("/api")
public class SQCController {

    private static final Logger logger = LoggerFactory.getLogger(SQCController.class);

    @PostMapping(value = "/kroki/liczba", consumes = "application/json", produces = "application/json")
    public Map<String, Integer> policzKroki(@RequestBody Scenariusz scenariusz) {
        logger.info("POST /api/kroki/liczba - analiza scenariusza: {}", scenariusz.getTytul());
        logger.debug("Liczba glownych krokow na wejsciu: {}", scenariusz.getKroki().size());

        LicznikKrokow licznik = new LicznikKrokow();
        scenariusz.akceptuj(licznik);

        int wynik = licznik.getLiczbaKrokow();
        logger.info("Zakonczono liczenie krokow. Wynik: {}", wynik);
        logger.debug("Zwracany JSON: liczbaKrokow={}", wynik);

        return Map.of("liczbaKrokow", wynik);
    }

        /**
     * Wykrywa kroki scenariusza, które nie rozpoczynają się
     * od nazwy aktora, z uwzględnieniem wszystkich podkroków.
     *
     * @param scenariusz scenariusz przekazany w formacie JSON
     * @return lista kroków nierozpoczynających się od aktora
     */
    @PostMapping(value = "/kroki/bez-aktora",
            consumes = "application/json",
            produces = "application/json")
    public List<String> znajdzKrokiBezAktora(
            @RequestBody Scenariusz scenariusz) {

        logger.info("POST /api/kroki/bez-aktora - analiza scenariusza: {}",
                scenariusz.getTytul());

        logger.debug("Liczba glownych krokow na wejsciu: {}",
                scenariusz.getKroki().size());

        WykrywaczKrokowBezAktora wykrywacz =
                new WykrywaczKrokowBezAktora();

        scenariusz.akceptuj(wykrywacz);

        List<String> wynik = wykrywacz.getKrokiBezAktora();

        logger.info("Liczba wykrytych krokow bez aktora: {}",
                wynik.size());

        return wynik;
    }

    /**
     * Zlicza kroki scenariusza rozpoczynające się od słów kluczowych
     * (IF, ELSE, FOR EACH), z uwzględnieniem wszystkich podkroków.
     *
     * @param scenariusz scenariusz przekazany w formacie JSON
     * @return obiekt JSON z liczbą kroków ze słowami kluczowymi
     */
    @PostMapping(value = "/kroki/slowa-kluczowe",
            consumes = "application/json",
            produces = "application/json")
    public Map<String, Integer> policzKrokiZeSlowamiKluczowymi(
            @RequestBody Scenariusz scenariusz) {

        logger.info("POST /api/kroki/slowa-kluczowe - analiza scenariusza: {}",
                scenariusz.getTytul());

        logger.debug("Liczba glownych krokow na wejsciu: {}",
                scenariusz.getKroki().size());

        LicznikKrokowZeSlowamiKluczowymi licznik =
                new LicznikKrokowZeSlowamiKluczowymi();

        scenariusz.akceptuj(licznik);

        int wynik = licznik.getLiczbaKrokow();

        logger.info("Zakonczono liczenie krokow ze slowami kluczowymi. Wynik: {}",
                wynik);
        logger.debug("Zwracany JSON: liczbaKrokowZeSlowamiKluczowymi={}", wynik);

        return Map.of("liczbaKrokowZeSlowamiKluczowymi", wynik);
    }
}
