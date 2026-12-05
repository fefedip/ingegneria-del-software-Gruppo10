/**
 * @file PrenotazioniController.java
 * @brief Controller della scheda Prenotazioni dell'interfaccia grafica.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione)
 */
package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.GestoreAule;
import it.unisa.gruppo10.servizi.GestoreDocenti;
import it.unisa.gruppo10.servizi.GestorePrenotazioni;
import javafx.fxml.FXML;

/**
 * @brief Controller della scheda Prenotazioni: ricerca delle aule libere,
 *        elenco con i filtri, nuova prenotazione, modifica e cancellazione.
 * @see ModuloPrenotazioneController
 */

public class PrenotazioniController {

    private GestorePrenotazioni gestore;
    private GestoreAule gestoreAule;
    private GestoreDocenti gestoreDocenti;

    /**
     * @brief Riceve i servizi e mostra l'elenco iniziale.
     * @param[in] gestore il servizio delle prenotazioni.
     * @param[in] gestoreAule il servizio delle aule, per i filtri e il modulo.
     * @param[in] gestoreDocenti il servizio dei docenti, per i filtri e il modulo.
     * @pre i parametri non sono null.
     * @post l'elenco mostra le prenotazioni di oggi, ordinate per ora di inizio.
     */
    public void inizializza(GestorePrenotazioni gestore, GestoreAule gestoreAule,
            GestoreDocenti gestoreDocenti) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Cerca aule disponibili". Mostra le aule libere nella data
     *        e negli orari scelti, con la capienza minima se indicata.
     * @post l'archivio non cambia. Compaiono le aule libere, ordinate per
     *       capienza crescente e poi per codice. Se non ce ne sono, mostra il
     *       messaggio
     *       "Nessuna aula disponibile". Se la data, gli orari o la capienza
     *       minima non vanno bene compare invece un messaggio di errore.
     */
    @FXML
    public void cercaAuleLibere() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Filtra". Mostra le prenotazioni che rispettano i filtri
     *        scelti: aula, docente, una data o un intervallo di date.
     * @post l'archivio non cambia. L'elenco mostra le prenotazioni che
     *       rispettano tutti i filtri, ordinate per data e ora, e segna quelle
     *       che fanno parte di una serie. Senza date mostra quelle di oggi, ma
     *       se è scelta un'aula o un docente mostra quelle da oggi in poi. Se
     *       nessuna corrisponde compare il messaggio "Nessuna prenotazione
     *       trovata".
     */

    @FXML
    public void filtra() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Nuova prenotazione". Apre il modulo vuoto e aspetta che
     *        venga chiuso.
     * @post se l'operatore ha confermato, la nuova prenotazione (o le
     *       occorrenze della serie) è nell'archivio e l'elenco è aggiornato; se
     *       ha annullato, non cambia niente.
     */
    @FXML
    public void nuova() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Modifica". Apre il modulo con la prenotazione
     *        selezionata e aspetta che venga chiuso.
     * @post se l'operatore ha confermato, l'elenco mostra la prenotazione con i
     *       nuovi dati; se ha annullato, o se nessuna prenotazione era
     *       selezionata, non cambia niente.
     */
    @FXML
    public void modifica() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Cancella". Cancella la prenotazione selezionata dopo una
     *        conferma.
     * @post se l'operatore ha confermato, la prenotazione non è più
     *       nell'archivio né nell'elenco; le altre occorrenze della sua serie
     *       restano. Se ha annullato, o se nessuna prenotazione era selezionata,
     *       non cambia niente.
     */
    @FXML
    public void cancella() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Cancella serie". Cancella le occorrenze future della
     *        serie della prenotazione selezionata, dopo una conferma che dice
     *        quante sono.
     * @post se l'operatore ha confermato, le occorrenze future della serie non
     *       sono più nell'archivio né nell'elenco, mentre quelle passate o in
     *       corso restano. Se ha annullato, non cambia niente. Se la
     *       prenotazione non fa parte di una serie, o la serie non ha occorrenze
     *       future, compare un messaggio che lo dice e non cambia niente.
     */
    @FXML
    public void cancellaSerie() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Ricarica l'elenco con i filtri attuali.
     */
    private void aggiornaTabella() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
