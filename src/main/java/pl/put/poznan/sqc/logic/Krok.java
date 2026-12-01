package pl.put.poznan.sqc.logic;

import java.util.List;

public class Krok {
    private final String tekst;
    private final List<Krok> podkroki;

    public Krok(String tekst, List<Krok> podkroki) {
        this.tekst = tekst;
        this.podkroki = podkroki;
    }

    public String getTekst() {
        return tekst;
    }

    public List<Krok> getPodkroki() {
        return podkroki;
    }

    public void akceptuj(Wizytator wizytator) {
        wizytator.odwiedz(this);
    }
}