package pl.put.poznan.sqc.logic;

public class LicznikKrokow implements Wizytator {
    private int liczbaKrokow;

    @Override
    public void odwiedz(Scenariusz scenariusz) {
        liczbaKrokow = 0;

        for (Krok krok : scenariusz.getKroki()) {
            krok.akceptuj(this);
        }
    }

    @Override
    public void odwiedz(Krok krok) {
        liczbaKrokow++;

        for (Krok podkrok : krok.getPodkroki()) {
            podkrok.akceptuj(this);
        }
    }

    public int getLiczbaKrokow() {
        return liczbaKrokow;
    }
}