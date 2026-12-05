/**
 * @file ModuloDocenteController.java
 * @brief Controller della finestra per inserire o modificare un docente.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.servizi.GestoreDocenti;
import javafx.fxml.FXML;

/**
 * @brief Controller della finestra con i campi di un docente, usata sia per
 *        inserire sia per modificare.
 */
public class ModuloDocenteController {

    private GestoreDocenti gestore;
    /** Il docente da modificare, oppure null per un inserimento. */
    private Docente docente;

    /**
     * @brief Riceve il servizio dei docenti. Lo chiama DocentiController
     *        quando apre la finestra.
     * @param[in] gestore il servizio dei docenti.
     * @pre gestore non è null.
     * @post la finestra è pronta per inserire un nuovo docente.
     */
    public void inizializza(GestoreDocenti gestore) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Prepara la finestra per modificare un docente. Va chiamato dopo
     *        inizializza().
     * @param[in] docente il docente da modificare.
     * @pre docente non è null.
     * @post i campi mostrano i dati del docente e l'e-mail non si può
     *       modificare. Conferma modifica questo docente invece di crearne
     *       uno nuovo.
     */
    public void impostaDocente(Docente docente) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Conferma". Inserisce o modifica il docente con
     *        GestoreDocenti.
     *
     * @post se i dati sono validi, il docente è nell'archivio con i dati
     *       scritti e la finestra è chiusa. Se un dato non va bene, il campo
     *       sbagliato è evidenziato con il messaggio, la finestra resta aperta
     *       e l'archivio non cambia.
     */
    @FXML
    public void conferma() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Annulla" chiude la finestra.
     * @post l'archivio non cambia.
     */
    @FXML
    public void annulla() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Evidenzia il campo indicato dall'eccezione e mostra il messaggio.
     * @param[in] e l'eccezione lanciata dal gestore.
     */
    private void evidenziaErrore(DatiNonValidiException e) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
