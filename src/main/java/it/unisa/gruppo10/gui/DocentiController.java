/**
 * @file DocentiController.java
 * @brief Controller della scheda Docenti dell'interfaccia grafica.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.GestoreDocenti;
import javafx.fxml.FXML;

/**
 * @brief Controller della scheda Docenti: tabella dei docenti, ricerca e
 *        pulsanti per inserire, modificare ed eliminare.
 * @see ModuloDocenteController
 */
public class DocentiController {

    private GestoreDocenti gestore;

    /**
     * @brief Riceve il servizio dei docenti e mostra l'elenco.
     * @param[in] gestore il servizio dei docenti.
     * @pre gestore non è null.
     * @post la tabella mostra tutti i docenti, ordinati per cognome e poi per nome.
     */
    public void inizializza(GestoreDocenti gestore) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Nuovo docente". Apre il modulo vuoto per inserire un
     *        nuovo docente.
     * @post se l'operatore ha confermato, la tabella contiene il nuovo docente
     *       se ha annullato, l'archivio e la tabella sono come prima.
     */
    @FXML
    public void nuovo() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Modifica". Apre il modulo con il docente selezionato.
     * @post se l'operatore ha confermato, la tabella mostra il docente con i
     *       nuovi dati se ha annullato, l'archivio e la tabella sono come prima.
     */
    @FXML
    public void modifica() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Elimina". Elimina il docente selezionato dopo una
     *        conferma che stampa anche quante prenotazioni future ha.
     * @post se l'operatore ha confermato, il docente e tutte le sue prenotazioni
     *       non sono più nell'archivio né nella tabella. Se ha annullato, o se
     *       nessun docente era selezionato, non cambia niente.
     */
    @FXML
    public void elimina() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Cerca". Mostra solo i docenti che rispettano il criterio
     *        scelto
     * @post l'archivio non cambia. La tabella mostra i docenti trovati, con lo
     *       stesso ordinamento.
     *       Tutti i docenti se il criterio è vuoto,
     *       nessuno con anche il messaggio "Nessun docente trovato", se nessuno
     *       corrisponde
     */
    @FXML
    public void cerca() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Ricarica la tabella con l'elenco aggiornato.
     */
    private void aggiornaTabella() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
