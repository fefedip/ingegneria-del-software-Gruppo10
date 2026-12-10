/**
 * @file FinestraPrincipaleController.java
 * @brief Controller della finestra principale dell'interfaccia grafica.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione): Luca Fruncillo
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.GestoreAule;
import it.unisa.gruppo10.servizi.GestoreDocenti;
import it.unisa.gruppo10.servizi.GestorePrenotazioni;
import it.unisa.gruppo10.servizi.ServizioArchivio;
import it.unisa.gruppo10.servizi.StatisticheOccupazione;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

/**
 * @brief Controller della finestra principale, con le schede Aule, Docenti,
 *        Prenotazioni, Calendario e Statistiche e il comando "Salva".
 *
 */
public class FinestraPrincipaleController {
    @FXML
    private Button btnSalva;
    @FXML
    private TabPane schede;
    @FXML
    private Tab tabAule;
    @FXML
    private Tab tabDocenti;
    @FXML
    private Tab tabPrenotazioni;
    @FXML
    private Tab tabCalendario;
    @FXML
    private Tab tabStatistiche;
    @FXML
    private Label labelStatoArchivio;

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

    private ServizioArchivio servizioArchivio; //memorizza il riferimento al servizio incaricato di gestire il salvataggio dell'archivio.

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

    //riceve i servizi dall'app e li da ai rispettivi controller
    public void inizializza(GestoreAule gestoreAule, GestoreDocenti gestoreDocenti, GestorePrenotazioni gestorePrenotazioni, StatisticheOccupazione statistiche, ServizioArchivio servizioArchivio) {

        this.servizioArchivio = servizioArchivio;

        //il Controller principale delega agli altri controller di inizializzarsi
        auleController.inizializza(gestoreAule);
        docentiController.inizializza(gestoreDocenti);
        prenotazioniController.inizializza(gestorePrenotazioni, gestoreAule, gestoreDocenti);
        calendarioController.inizializza(gestorePrenotazioni, gestoreAule, gestoreDocenti);
        statisticheController.inizializza(statistiche);

        labelStatoArchivio.setText(servizioArchivio.isFileOriginaleCorrotto() ? "Archivio originale danneggiato" : "Archivio caricato");

        //quando cambia la scheda, controlla quale viene scelta e inizializza il controller
        schede.getSelectionModel().selectedItemProperty().addListener((obs, precedente, scelta) -> {

            if (scelta == tabAule) auleController.inizializza(gestoreAule);
            else if (scelta == tabDocenti) docentiController.inizializza(gestoreDocenti);
            else if (scelta == tabPrenotazioni) prenotazioniController.inizializza(gestorePrenotazioni, gestoreAule, gestoreDocenti);
            else if (scelta == tabCalendario) calendarioController.inizializza(gestorePrenotazioni, gestoreAule, gestoreDocenti);
            else if (scelta == tabStatistiche) statisticheController.inizializza(statistiche);

        });
    }

    /**
     * @brief Pulsante "Salva". Salva l'archivio sul file. Viene usato anche
     *        alla chiusura della finestra.
     *
     * @post se il file originale era danneggiato, l'operatore ha dovuto
     *       confermare di sovrascriverlo; se non ha confermato, il file resta
     *       com'era. Se il salvataggio riesce il file contiene l'archivio
     *       attuale e compare un messaggio di conferma. Se la scrittura non
     *       riesce compare un messaggio di errore e i dati restano nel programma.
     */
    @FXML
    public void salva() {

        Parent root = btnSalva.getScene().getRoot();

        //imposto a root false
        root.setUserData(Boolean.FALSE);

        if (servizioArchivio.isFileOriginaleCorrotto()) {
            //se file è corrotto esce alert di conferma
            Alert domanda = new Alert(Alert.AlertType.CONFIRMATION, "Sovrascrivere il file originale danneggiato?", ButtonType.OK, ButtonType.CANCEL);
            if (domanda.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
                return;
            }
            servizioArchivio.confermaSovrascrittura();
        }
        try {
            servizioArchivio.salva();
            //imposto root a true solo dopo che salva è terminato correttamente
            root.setUserData(Boolean.TRUE);
            labelStatoArchivio.setText("Archivio salvato");
            new Alert(Alert.AlertType.INFORMATION, "Archivio salvato correttamente su file.").showAndWait();
        } catch (IOException e) {
            labelStatoArchivio.setText("Salvataggio non riuscito");
            new Alert(Alert.AlertType.ERROR, "Impossibile salvare: " + e.getMessage()).showAndWait();
        }
    }
}
