package pl.put.poznan.sqc.logic;

import java.util.Collections;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Scenariusz implements Visitable {
    private final String tytul;
    private final List<String> aktorzy;
    private final String aktorSystemowy;
    private final List<Krok> kroki;

    @JsonCreator
    public Scenariusz(@JsonProperty("tytul") String tytul,
                      @JsonProperty("aktorzy") List<String> aktorzy,
                      @JsonProperty("aktorSystemowy") String aktorSystemowy,
                      @JsonProperty("kroki") List<Krok> kroki) {
        this.tytul = tytul;
        this.aktorzy = aktorzy != null ? aktorzy : Collections.emptyList();
        this.aktorSystemowy = aktorSystemowy;
        this.kroki = kroki != null ? kroki : Collections.emptyList();
    }

    public String getTytul() {
        return tytul;
    }

    public List<String> getAktorzy() {
        return aktorzy;
    }

    public String getAktorSystemowy() {
        return aktorSystemowy;
    }

    public List<Krok> getKroki() {
        return kroki;
    }

    @Override
    public void akceptuj(Wizytator wizytator) {
        wizytator.odwiedz(this);
    }
}