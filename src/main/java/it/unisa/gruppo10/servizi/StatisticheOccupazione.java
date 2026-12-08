/**
 * @file StatisticheOccupazione.java
 * @brief Classe dei servizi che calcola le statistiche di occupazione settimanale delle aule.
 * @author Francesco Gargiulo (commenti Doxygen)
 * @author Federico Di Prete (implementazione)
 */

package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.Prenotazione;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @brief Calcola l'occupazione settimanale delle aule.
 *
 *        Analizza le prenotazioni presenti nell'archivio per determinare, per
 *        ciascuna aula, il totale delle ore prenotate dal lunedì al venerdì e
 *        la
 *        relativa percentuale di utilizzo rispetto alle ore settimanali
 *        disponibili.
 *
 * @invariant archivio non è null.
 * @see OccupazioneAula
 * @see Archivio
 */
public class StatisticheOccupazione {

    /** Ore prenotabili in una settimana: 10 ore al giorno per 5 giorni. */
    public static final int ORE_SETTIMANALI = 50;

    private final Archivio archivio; /// < L'archivio da cui leggere aule e prenotazioni.

    /**
     * @brief Crea il calcolo delle statistiche su un archivio.
     *
     * @param[in] archivio l'archivio da cui leggere le prenotazioni.
     * @pre `archivio != null`
     * @post il calcolatore rispetta l'invariante e legge i dati dall'archivio
     *       ricevuto.
     */
    public StatisticheOccupazione(Archivio archivio) { // sto sfruttando l'iniezione delle dipendenze tramite
                                                       // costruttore perche' usiamo sempre lo stesso archivio
        this.archivio = archivio;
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
        Map<Aula, Integer> orePerAula = new HashMap<>();

        for (Aula a : archivio.getAule()) {
            orePerAula.put(a, 0);
        }

        LocalDate venerdi = lunedi.plusDays(4);

        for (Prenotazione p : archivio.getPrenotazioni()) {

            LocalDate data = p.getFascia().getData();

            if (!data.isBefore(lunedi) && !data.isAfter(venerdi)) {

                Aula aula = p.getAula();
                int durata = p.getFascia().getDurataOre();

                int ore = orePerAula.get(aula);

                ore += durata;
                orePerAula.put(aula, ore);

            }

        }

        List<OccupazioneAula> risultato = new ArrayList<>();

        for (Map.Entry<Aula, Integer> entry : orePerAula.entrySet()) {

            Aula aula = entry.getKey();
            int ore = entry.getValue();

            OccupazioneAula occupazione = new OccupazioneAula(aula, ore);

            risultato.add(occupazione);
        }

        risultato.sort((o1, o2) -> Double.compare(o2.getPercentuale(), o1.getPercentuale()));

        return risultato;
    }
}
