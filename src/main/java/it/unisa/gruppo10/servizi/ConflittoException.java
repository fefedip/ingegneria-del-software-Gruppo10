/**
 * @file ConflittoException.java
 * @brief Eccezione del package servizi lanciata quando una prenotazione genera conflitti.
 * @author Francesco Gargiulo (commenti Doxygen)
 */
package it.unisa.gruppo10.servizi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @brief Lanciata quando una prenotazione singola o una modifica si sovrappone ad altre già presenti.
 *
 * Contiene la lista dei conflitti, così il controller può mostrare
 * all'operatore con quale prenotazione c'è il conflitto senza rifare il
 * controllo.
 *
 * @invariant `getConflitti() != null && !getConflitti().isEmpty()` c'è almeno
 *            un conflitto.
 * @see Conflitto
 */
public class ConflittoException extends Exception {

    private static final long serialVersionUID = 1L;

    private final transient List<Conflitto> conflitti; ///< I conflitti trovati, almeno uno.

    /**
     * @brief Crea l'eccezione con i conflitti trovati.
     * @param[in] conflitti i conflitti, almeno uno.
     * @pre `conflitti != null && !conflitti.isEmpty()` conflitti non è null e
     *      non è vuota.
     * @post `getConflitti().equals(conflitti)` gli stessi conflitti, nello
     *       stesso ordine.
     */
    public ConflittoException(List<Conflitto> conflitti) {
        super("La prenotazione si sovrappone ad altre prenotazioni");
        this.conflitti = Collections.unmodifiableList(new ArrayList<>(conflitti));
    }

    /**
     * @brief Restituisce i conflitti trovati.
     * @return una lista non modificabile, con almeno un elemento.
     */
    public List<Conflitto> getConflitti() {
        return conflitti;
    }
}