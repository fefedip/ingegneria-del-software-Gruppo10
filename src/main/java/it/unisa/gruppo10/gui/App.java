package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.ServizioArchivio;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * @brief La classe con il main: avvia l'applicazione JavaFX.
 *
 * È l'unico punto in cui gli oggetti del programma vengono creati e collegati
 * tra loro: persistenza, ServizioArchivio, archivio, gestori e statistiche.
 * Le altre classi ricevono gli oggetti già pronti e non sanno come sono stati
 * costruiti, quindi se cambia la persistenza cambia solo questa classe.
 *
 * È anche l'unica classe del package gui che usa il package persistenza.
 */
public class App extends Application {

    /** Nome del file dell'archivio, salvato nella cartella dell'utente (ED5.2). */
    public static final String NOME_FILE_ARCHIVIO = "archivio-prenotazioni-aule.dat";

    private ServizioArchivio servizioArchivio;

    /**
     * @brief Punto di ingresso del programma: avvia JavaFX.
     * @param args argomenti da riga di comando, non usati.
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * @brief Avvia il programma (sequenza 3.4 del design).
     *
     * Crea PersistenzaSerializzata sul file nella cartella dell'utente e il
     * ServizioArchivio, carica l'archivio (FI5.1, FI5.4, FI5.5), crea i gestori
     * con l'orologio di sistema, carica FinestraPrincipale.fxml e passa i
     * servizi al suo controller. Se il file era danneggiato mostra un avviso.
     * Imposta anche il salvataggio alla chiusura della finestra (FI5.2), con
     * gli stessi passi del comando "Salva".
     *
     * @param stage la finestra principale creata da JavaFX.
     * @throws Exception se il file FXML della finestra non si riesce a caricare.
     */
    @Override
    public void start(Stage stage) throws Exception {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Chiamato da JavaFX quando l'applicazione termina.
     * @throws Exception se la chiusura non riesce.
     */
    @Override
    public void stop() throws Exception {
        throw new UnsupportedOperationException("Da implementare");
    }
}
