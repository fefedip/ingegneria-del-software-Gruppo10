/**
 * @file SerieRicorrente.java
 * @brief Classe del modello che rappresenta la regola di ripetizione di una prenotazione ricorrente.
 * @author commenti Doxygen: Luca Fruncillo
 * @author implementazione: Federico Di Prete
 */

package it.unisa.gruppo10.modello;

import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @brief Rappresenta la regola di ripetizione di una prenotazione ricorrente.
 * 
 *        Definisce la data di inizio, la data di termine e i giorni della
 *        settimana in cui
 *        l'attività si ripete.
 *        Non è una sottoclasse di Prenotazione: una serie non "è una"
 *        prenotazione, ma un gruppo di prenotazioni. Ogni occorrenza è una
 *        Prenotazione
 *        normale che punta alla sua serie.
 *
 *        La serie esiste finché ha almeno un'occorrenza in archivio: Archivio
 *        non
 *        tiene una lista separata delle serie e le raggiunge attraverso le
 *        occorrenze.
 *
 * @invariant dataInizio e dataFine sono giorni dal lunedì al venerdì, con
 *            dataInizio < dataFine <= dataInizio + DURATA_MAX_MESI mesi.
 * @invariant giorni contiene da uno a cinque giorni tra lunedì e venerdì.
 * @invariant generaDate() restituisce almeno una data.
 */
public class SerieRicorrente implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Durata massima di una serie, in mesi. */
    public static final int DURATA_MAX_MESI = 12;

    private final LocalDate dataInizio;
    private final LocalDate dataFine;
    /** Nell'implementazione è un HashSet, che è Serializable. */
    private final Set<DayOfWeek> giorni;

    /**
     * @brief Crea una serie controllando i vincoli di ED4.
     *
     *        Il controllo che la data di inizio non sia nel passato non si fa qui
     *        ma in
     *        GestorePrenotazioni, come per le prenotazioni singole.
     *
     * @param[in] dataInizio prima data della serie.
     * @param[in] dataFine data di termine, compresa.
     * @param[in] giorni giorni della settimana in cui si ripete.
     * 
     * @post la serie rispetta l'invariante. L'insieme giorni viene copiato,
     *       quindi cambiarlo dopo non cambia la serie.
     * 
     * @throws DatiNonValidiException se un valore manca, se le date non
     *                                rispettano i vincoli su data inizio e fine, se
     *                                i giorni non rispettano i
     *                                vincoli sui giorni della settimana o se non ne
     *                                viene fuori nessuna occorrenza;
     *                                il campo dell'eccezione indica quale.
     */
    public SerieRicorrente(LocalDate dataInizio, LocalDate dataFine, Set<DayOfWeek> giorni)
            throws DatiNonValidiException {

        if (dataInizio == null) {
            throw new DatiNonValidiException("dataInizio", "La data di inizio non può essere null");
        }

        if (dataFine == null) {
            throw new DatiNonValidiException("dataFine", "La data di fine non può essere null");
        }

        if (giorni == null) {
            throw new DatiNonValidiException("giorni", "I giorni non possono essere null");
        }

        if (dataInizio.getDayOfWeek() == DayOfWeek.SATURDAY || dataInizio.getDayOfWeek() == DayOfWeek.SUNDAY) {
            throw new DatiNonValidiException("dataInizio", "La data di inizio deve essere un giorno feriale");
        }
        if (dataFine.getDayOfWeek() == DayOfWeek.SATURDAY || dataFine.getDayOfWeek() == DayOfWeek.SUNDAY) {
            throw new DatiNonValidiException("dataFine", "La data di fine deve essere un giorno feriale");
        }

        if (dataFine.isBefore(dataInizio) || dataFine.isEqual(dataInizio)) {
            throw new DatiNonValidiException("dataFine", "La data di fine deve essere successiva alla data di inizio");
        }

        if (dataFine.isAfter(dataInizio.plusMonths(DURATA_MAX_MESI))) {
            throw new DatiNonValidiException("dataFine", "La durata della serie non può superare i 12 mesi");
        }

        if (giorni.isEmpty()) {
            throw new DatiNonValidiException("giorni", "Non puoi inserire un set di giorni vuoto");
        }

        for (DayOfWeek giorno : giorni) { // la prima versione era con contains, ma con null un treeset avrebbe dato
                                          // nullpointerexception
            if (giorno == null || giorno == DayOfWeek.SATURDAY || giorno == DayOfWeek.SUNDAY) {
                throw new DatiNonValidiException("giorni", "Non puoi inserire valori null, sabati o domeniche");
            }
        }

        this.dataFine = dataFine;
        this.dataInizio = dataInizio;
        this.giorni = new HashSet<>(giorni);

        if (generaDate().isEmpty()) {
            throw new DatiNonValidiException("giorni", "La serie deve generare almeno un'occorrenza");
        }

    }

    /**
     * @brief Calcola le date delle occorrenze.
     * 
     * @return le date d con dataInizio <= d <= dataFine e giorno della
     *         settimana di d contenuto in giorni, in ordine crescente.
     *         La lista non è mai vuota.
     */
    public List<LocalDate> generaDate() {
        List<LocalDate> date = new ArrayList<>();
        LocalDate data = this.dataInizio;

        while (!data.isAfter(dataFine)) {

            if (giorni.contains(data.getDayOfWeek())) {
                date.add(data);
            }
            data = data.plusDays(1);

        }

        return date;
    }

    /**
     * @brief Restituisce la data di inizio della serie.
     * 
     * @return la data di inizio, mai null e dal lunedi al venerdi.
     */
    public LocalDate getDataInizio() {
        return dataInizio;
    }

    /**
     * @brief Restituisce la data di termine della serie.
     * 
     * @return la data di termine mai null, dal lunedì al venerdì
     *         e successiva alla data di inizio.
     */
    public LocalDate getDataFine() {
        return dataFine;
    }

    /**
     * @brief Restituisce i giorni della settimana della serie.
     * 
     * @return un insieme non modificabile con i giorni scelti.
     */
    public Set<DayOfWeek> getGiorni() {
        return Collections.unmodifiableSet(giorni);
    }
}
