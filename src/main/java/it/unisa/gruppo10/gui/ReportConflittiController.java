/**
 * @file ReportConflittiController.java
 * @brief Controller della finestra con i conflitti di una prenotazione ricorrente.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione)
 */
package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.AnteprimaSerie;
import javafx.fxml.FXML;

/**
 * @brief Controller della finestra con l'elenco delle occorrenze in conflitto
 *        di una serie e i pulsanti "Inserisci solo le libere" e "Annulla".
 */
public class ReportConflittiController {

    /** La scelta dell'operatore: true se vuole inserire solo le libere. */
    private boolean soloLibere;

    /**
     * @brief Mostra le occorrenze in conflitto e aspetta la scelta
     *        dell'operatore.
     *
     *        Per ogni occorrenza in conflitto si vedono la data, il motivo
     *        e la prenotazione con cui c'è il conflitto.
     *
     * @param[in] anteprima l'anteprima della serie, con i conflitti da mostrare.
     * @return true se l'operatore ha scelto "Inserisci solo le libere", false
     *         se ha scelto "Annulla" o ha chiuso la finestra.
     * @pre anteprima non è null, ha conflitti e non sono tutte in conflitto.
     * @post l'archivio non cambia e la finestra è chiusa.
     */
    public boolean mostra(AnteprimaSerie anteprima) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Inserisci solo le libere". Chiude la finestra.
     * @post mostra() restituisce true.
     */
    @FXML
    public void inserisciSoloLibere() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Annulla". Chiude la finestra.
     * @post mostra() restituisce false.
     */
    @FXML
    public void annulla() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
