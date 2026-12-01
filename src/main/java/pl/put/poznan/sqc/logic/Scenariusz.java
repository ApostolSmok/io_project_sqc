package pl.put.poznan.sqc.logic;

import java.util.List;

public class Scenariusz {
    private final String tytul;
    private final List<String> aktorzy;
    private final String aktorSystemowy;
    private final List<Krok> kroki;

    public Scenariusz(String tytul, List<String> aktorzy,
                      String aktorSystemowy, List<Krok> kroki) {
        this.tytul = tytul;
        this.aktorzy = aktorzy;
        this.aktorSystemowy = aktorSystemowy;
        this.kroki = kroki;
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

    public void akceptuj(Wizytator wizytator) {
        wizytator.odwiedz(this);
    }
}