/**
 * @file CalendarioController.java
 * @brief Controller della vista calendario settimanale dell'interfaccia grafica.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.GestoreAule;
import it.unisa.gruppo10.servizi.GestoreDocenti;
import it.unisa.gruppo10.servizi.GestorePrenotazioni;
import java.time.LocalDate;
import javafx.fxml.FXML;

/**
 * @brief Controller della vista calendario settimanale di un'aula o di un
 *        docente
 *
 *        Le prenotazioni della settimana le prende da
 *        GestorePrenotazioni.cerca(),
 *        con l'aula o il docente e le date della settimana. Per la
 *        cancellazione usa
 *        gli stessi metodi della scheda Prenotazioni, così la regola sta in un
 *        posto solo.
 */
public class CalendarioController {

    private GestorePrenotazioni gestore;
    private GestoreAule gestoreAule;
    private GestoreDocenti gestoreDocenti;

    /**
     * @brief Riceve i servizi e prepara la scelta dell'aula o del docente.
     *
     *        Riempie gli elenchi delle aule e dei docenti. Quando l'operatore ne
     *        sceglie uno mostra la settimana corrente.
     *
     * @param[in] gestore il servizio delle prenotazioni.
     * @param[in] gestoreAule il servizio delle aule, per scegliere l'aula.
     * @param[in] gestoreDocenti il servizio dei docenti, per scegliere il docente.
     * @pre i parametri non sono null.
     */
    public void inizializza(GestorePrenotazioni gestore, GestoreAule gestoreAule,
            GestoreDocenti gestoreDocenti) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Mostra la settimana che inizia con il lunedì indicato: un blocco
     *        colorato per tipo di attività per ogni prenotazione, lun-ven
     *        8:30-18:30.
     * @param[in] lunedi il lunedì della settimana da mostrare.
     * @pre lunedi non è null ed è un lunedì.
     * @post la griglia mostra le prenotazioni di quella settimana; è vuota se
     *       non ce ne sono o se non è ancora stato scelto né un'aula né un docente.
     */
    public void mostraSettimana(LocalDate lunedi) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Settimana precedente" per passare alla settimana precedente.
     * @post Viene mostrata la settimana precedente
     */
    @FXML
    public void settimanaPrecedente() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Settimana successiva" per passare alla settimana successiva.
     * @post Viene mostrata la settimana successiva
     */
    @FXML
    public void settimanaSuccessiva() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Mostra i dettagli della prenotazione selezionata.
     * @post l'archivio non cambia
     */
    @FXML
    public void mostraDettagli() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Cancella". Cancella la prenotazione selezionata dopo una
     *        conferma.
     * @post se l'operatore ha confermato, la prenotazione non è più
     *       nell'archivio né nella griglia; le altre occorrenze della sua serie
     *       restano. Se ha annullato, non cambia niente.
     */
    @FXML
    public void cancella() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Cancella serie". Cancella le occorrenze future della
     *        serie della prenotazione selezionata, dopo una conferma che stampa
     *        anche quante sono prima di confermare.
     * @post se l'operatore ha confermato, le occorrenze future della serie
     *       non sono più nell'archivio né nella griglia mentre quelle passate o in
     *       corso
     *       restano. Se ha annullato, non cambia niente. Se la prenotazione non fa
     *       parte di una serie, o la serie non ha occorrenze future, compare un
     *       messaggio che lo dice e non cambia niente.
     */
    @FXML
    public void cancellaSerie() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
