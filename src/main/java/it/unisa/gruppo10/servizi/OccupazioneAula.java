/**
 * @file OccupazioneAula.java
 * @brief Classe dei servizi che rappresenta le statistiche di occupazione settimanale di un'aula.
 * @author Francesco Gargiulo (commenti Doxygen)
 * @author Francesco Gargiulo (implementazione)
 */

package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Aula;

/**
 * @brief L'occupazione di un'aula in una settimana: le ore prenotate e la
 *        percentuale sulle ore disponibili.
 *
 * @invariant `getAula() != null` e `getOrePrenotate()` è compreso tra `0` e
 *            `StatisticheOccupazione.ORE_SETTIMANALI` (inclusi). */
public class OccupazioneAula {

    private final Aula aula; ///< L'aula a cui si riferiscono i dati di occupazione.
    private final int orePrenotate; ///< Il totale delle ore prenotate nella settimana.

    /**
     * @brief Crea il dato di occupazione di un'aula.
     * @param[in] aula l'aula di riferimento.
     * @param[in] orePrenotate le ore prenotate nella settimana.
     * @pre `aula != null` e `orePrenotate` è compreso tra 0 e
     *      `StatisticheOccupazione.ORE_SETTIMANALI` (inclusi).
     * @post `getAula() == aula && getOrePrenotate() == orePrenotate`
     */
    public OccupazioneAula(Aula aula, int orePrenotate) {
        if (aula == null || orePrenotate < 0 || orePrenotate > StatisticheOccupazione.ORE_SETTIMANALI)
            throw new IllegalArgumentException("Aula non valida o ore prenotate fuori intervallo.");   
        this.aula = aula;
        this.orePrenotate = orePrenotate;
    }

    /**
     * @brief Restituisce l'aula.
     * @return l'aula a cui si riferisce l'occupazione.
     */
    public Aula getAula() {
        return aula;
    }

    /**
     * @brief Restituisce le ore prenotate nella settimana.
     * @return il numero di ore prenotate.
     */
    public int getOrePrenotate() {
        return orePrenotate;
    }

    /**
     * @brief Restituisce la percentuale di occupazione settimanale.
     * @return la percentuale calcolata su `StatisticheOccupazione.ORE_SETTIMANALI`,
     *         compresa tra 0.0 e 100.0.
     */
    public double getPercentuale() {
        return (orePrenotate * 100.0) / StatisticheOccupazione.ORE_SETTIMANALI;
    }
}
