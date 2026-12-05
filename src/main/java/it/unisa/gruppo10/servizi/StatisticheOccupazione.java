/**
 * @file StatisticheOccupazione.java
 * @brief Classe dei servizi che calcola le statistiche di occupazione settimanale delle aule.
 * @author Francesco Gargiulo (commenti Doxygen)
 */

package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Archivio;
import java.time.LocalDate;
import java.util.List;

/**
 * @brief Calcola l'occupazione settimanale delle aule.
 *
 * Analizza le prenotazioni presenti nell'archivio per determinare, per
 * ciascuna aula, il totale delle ore prenotate dal lunedì al venerdì e la
 * relativa percentuale di utilizzo rispetto alle ore settimanali disponibili.
 *
 * @invariant archivio non è null.
 * @see OccupazioneAula
 * @see Archivio
 */
public class StatisticheOccupazione {

    /** Ore prenotabili in una settimana: 10 ore al giorno per 5 giorni. */
    public static final int ORE_SETTIMANALI = 50;

    private final Archivio archivio; ///< L'archivio da cui leggere aule e prenotazioni.

    /**
     * @brief Crea il calcolo delle statistiche su un archivio.
     * @param[in] archivio l'archivio da cui leggere le prenotazioni.
     * @pre `archivio != null`
     * @post il calcolatore rispetta l'invariante e legge i dati dall'archivio
     *       ricevuto.
     */
    public StatisticheOccupazione(Archivio archivio) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Calcola l'occupazione di ogni aula in una settimana.
     * @param[in] lunedi il lunedì della settimana da analizzare.
     * @return un elemento per ogni aula dell'archivio, con le ore prenotate dal
     *         lunedì al venerdì, in ordine di percentuale decrescente; lista
     *         vuota se non ci sono aule nell'archivio.
     * @pre `lunedi != null` e la data corrisponde a un lunedì.
     * @post l'archivio non cambia.
     */
    public List<OccupazioneAula> occupazioneSettimana(LocalDate lunedi) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
