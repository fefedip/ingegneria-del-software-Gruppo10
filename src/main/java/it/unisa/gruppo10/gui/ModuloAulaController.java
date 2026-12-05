/**
 * @file ModuloAulaController.java
 * @brief Controller della finestra per inserire o modificare un'aula.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.servizi.GestoreAule;
import javafx.fxml.FXML;

/**
 * @brief Controller della finestra con i campi di un'aula, usata sia per
 *        inserire sia per modificare.
 *
 *        Se riceve un'aula con impostaAula() la
 *        modifica, altrimenti ne inserisce una nuova.
 */
public class ModuloAulaController {

    private GestoreAule gestore;
    /** L'aula da modificare, oppure null per un inserimento. */
    private Aula aula;

    /**
     * @brief Riceve il servizio delle aule. Lo chiama AuleController quando
     *        apre la finestra.
     * @param[in] gestore il servizio delle aule.
     * @pre gestore non è null.
     * @post la finestra è pronta per inserire una nuova aula.
     */
    public void inizializza(GestoreAule gestore) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Prepara la finestra per modificare un'aula. Va chiamato dopo
     *        inizializza().
     * @param[in] aula l'aula da modificare.
     * @pre aula non è null.
     * @post i campi mostrano i dati dell'aula e il codice non si può
     *       modificare; Conferma modific l' aula invece di crearne
     *       una nuova.
     */
    public void impostaAula(Aula aula) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Conferma". Inserisce o modifica l'aula con GestoreAule.
     *
     * @post se i dati sono validi, l'aula è nell'archivio con i dati scritti
     *       e la finestra è chiusa. Se un dato non va bene, il campo sbagliato è
     *       evidenziato con il messaggio, la finestra resta aperta e l'archivio non
     *       cambia.
     */
    @FXML
    public void conferma() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Annulla". Chiude la finestra.
     * @post l'archivio non cambia.
     */
    @FXML
    public void annulla() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Evidenzia il campo indicato dall'eccezione e mostra il messaggio
     *
     * @param[in] e l'eccezione lanciata dal gestore.
     */
    private void evidenziaErrore(DatiNonValidiException e) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
