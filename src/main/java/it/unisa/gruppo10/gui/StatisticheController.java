/**
 * @file StatisticheController.java
 * @brief Controller della vista con le statistiche di occupazione delle aule.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione)
 */
package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.StatisticheOccupazione;
import java.time.LocalDate;

/**
 * @brief Controller della vista con le statistiche di occupazione delle aule
 *        in una settimana.
 */
public class StatisticheController {

    private StatisticheOccupazione statistiche;

    /**
     * @brief Riceve il servizio delle statistiche e mostra la settimana corrente.
     * @param[in] statistiche il servizio delle statistiche.
     * @pre statistiche non è null.
     * @post la vista mostra l'occupazione delle aule nella settimana corrente.
     */
    public void inizializza(StatisticheOccupazione statistiche) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Mostra l'occupazione delle aule nella settimana che inizia con il
     *        lunedì indicato.
     * @param[in] lunedi il lunedì della settimana.
     * @pre lunedi non è null ed è un lunedì.
     * @post l'archivio non cambia. Per ogni aula si vedono le ore prenotate e la
     *       percentuale sulle 50 ore disponibili della settimana, dalla più alta
     *       alla più bassa; un'aula senza prenotazioni ha 0%. Se non ci sono
     *       aule compare il messaggio "Nessuna aula presente".
     */
    public void mostraSettimana(LocalDate lunedi) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
