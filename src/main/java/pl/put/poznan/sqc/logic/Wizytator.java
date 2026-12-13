package pl.put.poznan.sqc.logic;

/**
 * Definiuje operacje wykonywane podczas odwiedzania
 * scenariusza oraz jego kroków zgodnie ze wzorcem Visitor.
 */
public interface Wizytator {

    /**
     * Odwiedza scenariusz.
     *
     * @param scenariusz analizowany scenariusz
     */
    void odwiedz(Scenariusz scenariusz);

    /**
     * Odwiedza pojedynczy krok scenariusza.
     *
     * @param krok analizowany krok
     */
    void odwiedz(Krok krok);
}