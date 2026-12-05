/**
 * @file FinestraPrincipaleController.java
 * @brief Controller della finestra principale dell'interfaccia grafica.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.GestoreAule;
import it.unisa.gruppo10.servizi.GestoreDocenti;
import it.unisa.gruppo10.servizi.GestorePrenotazioni;
import it.unisa.gruppo10.servizi.ServizioArchivio;
import it.unisa.gruppo10.servizi.StatisticheOccupazione;
import javafx.fxml.FXML;

/**
 * @brief Controller della finestra principale, con le schede Aule, Docenti,
 *        Prenotazioni, Calendario e Statistiche e il comando "Salva".
 *
 */
public class FinestraPrincipaleController {

    @FXML
    private AuleController auleController;
    @FXML
    private DocentiController docentiController;
    @FXML
    private PrenotazioniController prenotazioniController;
    @FXML
    private CalendarioController calendarioController;
    @FXML
    private StatisticheController statisticheController;

    private ServizioArchivio servizioArchivio;

    /**
     * @brief Riceve i servizi da App e li passa alle schede.
     * @param[in] gestoreAule servizio per le aule.
     * @param[in] gestoreDocenti servizio per i docenti.
     * @param[in] gestorePrenotazioni servizio per le prenotazioni.
     * @param[in] statistiche servizio per le statistiche di occupazione.
     * @param[in] servizioArchivio servizio per il salvataggio.
     * @pre i parametri non sono null.
     * @post ogni scheda ha ricevuto i suoi servizi: Aule il gestore delle aule,
     *       Docenti quello dei docenti, Prenotazioni e Calendario tutti e tre i
     *       gestori, Statistiche le statistiche. Le tabelle mostrano i dati
     *       dell'archivio.
     */
    public void inizializza(GestoreAule gestoreAule, GestoreDocenti gestoreDocenti,
            GestorePrenotazioni gestorePrenotazioni, StatisticheOccupazione statistiche,
            ServizioArchivio servizioArchivio) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Salva". Salva l'archivio sul file. Viene usato anche
     *        alla chiusura della finestra.
     *
     *        Prima chiede a ServizioArchivio se il file originale era
     *        danneggiato e, in quel caso, chiede all'operatore se
     *        sovrascriverlo.
     *
     * @post Se il salvataggio riesce il
     *       file contiene l'archivio attuale e compare un messaggio di
     *       conferma. Se il file era danneggiato e l'operatore non conferma, il
     *       file resta com'era. Se la scrittura non riesce compare un messaggio
     *       di errore e i dati restano nel programma.
     */
    @FXML
    public void salva() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
