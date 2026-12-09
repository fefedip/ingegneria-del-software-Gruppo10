/**
 * @file AnteprimaSerie.java
 * @brief Classe dei servizi che raccoglie l'esito della verifica di una serie.
 * @author Francesco Gargiulo (commenti Doxygen)
 * @author (implementazione) Federico Di Prete
 */
package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Prenotazione;
import it.unisa.gruppo10.modello.SerieRicorrente;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @brief Riepilogo e stato di disponibilità di una serie ricorrente prima del
 *        salvataggio.
 *
 *        Raccoglie le date libere, i conflitti trovati e i dati di riepilogo
 *        prima del salvataggio definitivo. Permette di gestire l'inserimento in
 *        due fasi tramite GestorePrenotazioni.preparaSerie() e confermaSerie(),
 *        consentendo all'operatore di controllare l'esito e confermare prima
 *        di modificare l'archivio.
 *
 * @invariant `getSerie() != null && getLibere() != null && getConflitti() !=
 *            null`
 *            serie, libere e conflitti non sono null.
 * 
 * @see GestorePrenotazioni::preparaSerie
 * @see GestorePrenotazioni::confermaSerie
 */
public class AnteprimaSerie {

    private final SerieRicorrente serie; /// < La serie verificata.
    private final List<Prenotazione> libere; /// < Le occorrenze senza conflitti, in ordine di data.
    private final List<Conflitto> conflitti; /// < I conflitti delle occorrenze occupate.

    /**
     * @brief Crea l'anteprima.
     * @param[in] serie la serie verificata.
     * @param[in] libere le occorrenze senza conflitti, in ordine di data.
     * @param[in] conflitti i conflitti delle occorrenze occupate.
     * @pre `serie != null && libere != null && conflitti != null`
     * @post `getSerie() == serie && getLibere().equals(libere) &&
     *       getConflitti().equals(conflitti)` e l'anteprima rispetta
     *       l'invariante. Modificare le liste passate dopo la costruzione non
     *       cambia l'anteprima.
     */
    public AnteprimaSerie(SerieRicorrente serie, List<Prenotazione> libere, List<Conflitto> conflitti) {
        this.serie = serie;
        this.libere = new ArrayList<>(libere);
        this.conflitti = new ArrayList<>(conflitti);
    }

    /**
     * @brief Restituisce la serie verificata.
     * @return la serie ricevuta dal costruttore, mai null.
     */
    public SerieRicorrente getSerie() {
        return serie;
    }

    /**
     * @brief Restituisce le occorrenze libere, quelle che verranno inserite.
     * @return una lista non modificabile, in ordine di data; vuota se non c'è
     *         nessuna occorrenza libera.
     */
    public List<Prenotazione> getLibere() {
        return Collections.unmodifiableList(libere);
    }

    /**
     * @brief Restituisce i conflitti delle occorrenze occupate.
     * @return una lista non modificabile; vuota se non ci sono conflitti.
     */
    public List<Conflitto> getConflitti() {
        return Collections.unmodifiableList(conflitti);
    }

    /**
     * @brief Dice se almeno un'occorrenza è in conflitto.
     * @return true se getConflitti() non è vuota.
     */
    public boolean haConflitti() {
        return !getConflitti().isEmpty();
    }

    /**
     * @brief Dice se tutte le occorrenze sono in conflitto.
     * @return true se non c'è nessuna occorrenza libera.
     */
    public boolean tutteInConflitto() {
        return getLibere().isEmpty();
    }

    /**
     * @brief Restituisce il numero di occorrenze che verranno inserite, per il
     *        riepilogo.
     * @return `getLibere().size()`: il numero di occorrenze libere, 0 se sono
     *         tutte in conflitto.
     */
    public int getNumeroOccorrenze() {
        return getLibere().size();
    }

    /**
     * @brief Restituisce la data della prima occorrenza che verrà inserita.
     * @return la data più piccola tra le occorrenze libere, se non ci sono
     *         occorrenze libere restituisce null.
     * @pre `!tutteInConflitto()` c'è almeno un'occorrenza libera.
     */
    public LocalDate getPrimaData() {
        if (tutteInConflitto()) {
            return null;
        }
        return getLibere().get(0).getFascia().getInizio().toLocalDate();
    }

    /**
     * @brief Restituisce la data dell'ultima occorrenza che verrà inserita.
     * @return la data più grande tra le occorrenze libere, se non ci sono
     *         occorrenze libere restituisce null.
     * @pre `!tutteInConflitto()` c'è almeno un'occorrenza libera.
     */
    public LocalDate getUltimaData() {
        if (tutteInConflitto()) {
            return null;
        }
        return getLibere().get(getLibere().size() - 1).getFascia().getInizio().toLocalDate();
    }
}