/**
 * @file App.java
 * @brief Questa è la classe di avvio: crea e collega gli oggetti del programma e apre la finestra principale.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.ServizioArchivio;
import javafx.application.Application;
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
        throw new UnsupportedOperationException("Da implementare");
    }

}