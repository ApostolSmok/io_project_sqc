package pl.put.poznan.sqc.rest;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pl.put.poznan.sqc.logic.LicznikKrokow;
import pl.put.poznan.sqc.logic.Scenariusz;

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
}