package pl.put.poznan.sqc.logic;

/**
 * Reprezentuje element scenariusza, który może zostać
 * odwiedzony przez wizytatora.
 */
public interface Visitable {

    /**
     * Przyjmuje wizytatora wykonującego operację na elemencie.
     *
     * @param wizytator wizytator odwiedzający element
     */
    void akceptuj(Wizytator wizytator);
}