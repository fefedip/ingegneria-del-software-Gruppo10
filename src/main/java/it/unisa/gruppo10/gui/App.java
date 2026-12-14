/**
 * @file App.java
 * @brief Questa è la classe di avvio: crea e collega gli oggetti del programma e apre la finestra principale.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione): Luca Fruncillo
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.persistenza.PersistenzaSerializzata;
import it.unisa.gruppo10.servizi.ControlloDisponibilita;
import it.unisa.gruppo10.servizi.GestoreAule;
import it.unisa.gruppo10.servizi.GestoreDocenti;
import it.unisa.gruppo10.servizi.GestorePrenotazioni;
import it.unisa.gruppo10.servizi.ServizioArchivio;
import it.unisa.gruppo10.servizi.StatisticheOccupazione;
import java.io.File;
import java.time.Clock;
import java.util.Locale;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.stage.Stage;

/**
 * @brief La classe con il main: avvia l'applicazione JavaFX.
 *
 *        È l'unico punto in cui gli oggetti del programma vengono creati e
 *        collegati
 *        tra loro: persistenza, ServizioArchivio, archivio, gestori e
 *        statistiche.
 *        Le altre classi ricevono gli oggetti già pronti e non sanno come sono
 *        stati
 *        costruiti, quindi se cambia la persistenza cambia solo questa classe.
 *        App crea tutti gli oggetti e li passa alla finestra principale.
 * @see FinestraPrincipaleController
 *
 */
public class App extends Application {

    /** Nome del file dell'archivio, salvato nella cartella dell'utente. */
    public static final String NOME_FILE_ARCHIVIO = "archivio-prenotazioni-aule.dat";

    /**
     * @brief Avvia JavaFX.
     * @param[in] args argomenti da riga di comando.
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * @brief Avvia il programma.
     *
     *        Crea e collega gli oggetti del programma, carica l'archivio e apre la
     *        finestra principale. Se il file era danneggiato mostra un avviso.
     *        Imposta anche il salvataggio alla chiusura della finestra, con
     *        gli stessi passi del comando "Salva".
     *
     * @post la finestra principale è aperta e lavora sull'archivio letto dal
     *       file, oppure su un archivio vuoto se il file non c'era o era
     *       danneggiato;
     *       in quel caso il file originale non viene toccato.
     *
     * @param[inout] stage la finestra principale creata da JavaFX.
     * @throws Exception se il file FXML non si riesce a caricare.
     */
    @Override
    public void start(Stage stage) throws Exception {

        //imposta la lingua italiana per date e orari 
        Locale.setDefault(Locale.ITALY);

        //creo riferimento al file nella cartella home dell'utente e prepara la persistenza
        File file = new File(System.getProperty("user.home"), NOME_FILE_ARCHIVIO);
        ServizioArchivio servizioArchivio = new ServizioArchivio(new PersistenzaSerializzata(file));

        //carica l'archivio da file
        Archivio archivio = servizioArchivio.carica();

        //mi fa ottenere informazioni come data e ora correnti
        Clock orologio = Clock.systemDefaultZone();

        //creazione tutti i servizi del programma passandogli lo stesso archivio condiviso
        GestoreAule gestoreAule = new GestoreAule(archivio, orologio);
        GestoreDocenti gestoreDocenti = new GestoreDocenti(archivio, orologio);
        ControlloDisponibilita controllo = new ControlloDisponibilita(archivio);
        GestorePrenotazioni gestorePrenotazioni = new GestorePrenotazioni(archivio, controllo, orologio);
        StatisticheOccupazione statistiche = new StatisticheOccupazione(archivio);

        //carica l'interfaccia grafica della finestra principale dal file FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("FinestraPrincipale.fxml"));
        Parent root = loader.load();

        //file css
        root.getStylesheets().add(
            getClass().getResource("stile.css").toExternalForm()
        );


        //passa tutti i servizi creati al controller principale
        FinestraPrincipaleController controller = loader.getController();
        controller.inizializza(gestoreAule, gestoreDocenti, gestorePrenotazioni, statistiche, servizioArchivio);

        stage.setTitle("Gestione prenotazioni aule - Gruppo 10");

        //icona della finestra e della barra delle applicazioni, in più dimensioni
        for (int dimensione : new int[] {16, 32, 48, 64, 128, 256}) {
            stage.getIcons().add(new Image(getClass().getResourceAsStream("icone/app-" + dimensione + ".png")));
        }

        stage.setScene(new Scene(root));

        //gestione chiusura finestra in casi limite(Errore di scrittura o File originale danneggiato non sovrascritto)
        stage.setOnCloseRequest(e -> {
            controller.salva();
            if (!Boolean.TRUE.equals(root.getUserData())) {
                Alert avviso = new Alert(Alert.AlertType.CONFIRMATION, "Uscire senza salvare?", ButtonType.OK, ButtonType.CANCEL);
                if (avviso.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
                    e.consume();
                }
            }
        });

        stage.show();

        if (servizioArchivio.isFileOriginaleCorrotto()) {
            new Alert(Alert.AlertType.WARNING, "Il file originale è danneggiato. È stato aperto un archivio vuoto. Il file non sarà sovrascritto senza conferma.").showAndWait();
        }

    }

}
