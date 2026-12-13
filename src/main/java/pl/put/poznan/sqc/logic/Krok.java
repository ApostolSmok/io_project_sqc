package pl.put.poznan.sqc.logic;

import java.util.Collections;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Krok implements Visitable {
    private final String tekst;
    private final List<Krok> podkroki;

    @JsonCreator
    public Krok(@JsonProperty("tekst") String tekst,
                @JsonProperty("podkroki") List<Krok> podkroki) {
        this.tekst = tekst;
        this.podkroki = podkroki != null ? podkroki : Collections.emptyList();
    }

    public String getTekst() {
        return tekst;
    }

    public List<Krok> getPodkroki() {
        return podkroki;
    }

    @Override
    public void akceptuj(Wizytator wizytator) {
        wizytator.odwiedz(this);
    }
}