/**
 * @file ModuloPrenotazioneController.java
 * @brief Controller della finestra per inserire o modificare una prenotazione.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.Prenotazione;
import it.unisa.gruppo10.servizi.ConflittoException;
import it.unisa.gruppo10.servizi.GestorePrenotazioni;
import java.util.List;
import javafx.fxml.FXML;

/**
 * @brief Controller della finestra per una prenotazione singola o ricorrente,
 *        usata anche per la modifica.
 *
 *        Aula e docente si scelgono da un elenco, orari e date da controlli che
 *        permettono solo i valori ammessi, così l'operatore non scrive a mano
 *        codici, e-mail o orari.
 * @see ReportConflittiController
 */
public class ModuloPrenotazioneController {

    private GestorePrenotazioni gestore;
    /** La prenotazione da modificare, oppure null per un inserimento. */
    private Prenotazione prenotazione;

    /**
     * @brief Riceve il gestore e gli elenchi aggiornati di aule e docenti.
     *        Lo chiama PrenotazioniController quando apre la finestra.
     * @param[in] gestore il servizio delle prenotazioni.
     * @param[in] aule le aule tra cui scegliere.
     * @param[in] docenti i docenti tra cui scegliere.
     * @pre i parametri non sono null.
     * @post la finestra è pronta per una nuova prenotazione, con le aule e i
     *       docenti ricevuti negli elenchi.
     */

    public void inizializza(GestorePrenotazioni gestore, List<Aula> aule, List<Docente> docenti) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Prepara la finestra per modificare una prenotazione. Va chiamato
     *        dopo inizializza().
     * @param[in] p la prenotazione da modificare.
     * @pre p non è null.
     * @post i campi mostrano i dati della prenotazione e la parte ricorrente è
     *       nascosta: si modifica una sola prenotazione alla volta.
     */
    public void impostaPrenotazione(Prenotazione p) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Conferma". Inserisce una prenotazione singola o
     *        ricorrente, oppure salva la modifica.
     *
     * @post se tutto va bene, la prenotazione (o le occorrenze libere della
     *       serie) è nell'archivio, compare un messaggio di conferma e la
     *       finestra è chiusa. In tutti gli altri casi l'archivio non cambia e
     *       la finestra resta aperta:
     *       - un dato non va bene: il campo sbagliato è evidenziato con il
     *       messaggio;
     *       - la prenotazione singola o modificata è in conflitto: compare con
     *       quale prenotazione;
     *       - tutte le occorrenze della serie sono in conflitto: compare un
     *       messaggio di errore;
     *       - alcune occorrenze sono in conflitto: si apre il report e
     *       l'operatore sceglie se inserire solo le libere o annullare;
     *       - l'operatore annulla nel report o non conferma il riepilogo;
     *       - la prenotazione da modificare è già iniziata o passata: compare un
     *       messaggio e non si può modificare.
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
     * @brief Mostra con quali prenotazioni c'è il conflitto e perché: aula
     *        occupata o docente impegnato.
     * @param[in] e l'eccezione con i conflitti.
     */
    private void mostraConflitti(ConflittoException e) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Evidenzia il campo indicato dall'eccezione e mostra il messaggio.
     * @param[in] e l'eccezione lanciata dal gestore o da un oggetto del modello.
     */
    private void evidenziaErrore(DatiNonValidiException e) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
