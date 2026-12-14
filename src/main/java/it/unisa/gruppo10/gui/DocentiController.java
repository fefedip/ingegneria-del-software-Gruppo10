/**
 * @file DocentiController.java
 * @brief Controller della scheda Docenti dell'interfaccia grafica.
 * @author Federico Di Prete (commenti Doxygen)
 * @author Giada Primavera (implementazione classe)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.servizi.GestoreDocenti;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * @brief Controller della scheda Docenti: tabella dei docenti, ricerca e
 *        pulsanti per inserire, modificare ed eliminare.
 * @see ModuloDocenteController
 */
public class DocentiController {
    @FXML
    private ComboBox<String> comboCriterio;
    @FXML
    private TextField campoRicerca;
    @FXML
    private Button btnCerca;
    @FXML
    private Label labelErroreRicerca;
    @FXML
    private TableView<Docente> tabellaDocenti;
    @FXML
    private TableColumn<Docente, String> colEmail;
    @FXML
    private TableColumn<Docente, String> colNome;
    @FXML
    private TableColumn<Docente, String> colCognome;
    @FXML
    private Button btnNuovo;
    @FXML
    private Button btnModifica;
    @FXML
    private Button btnElimina;
    @FXML
    private Label labelNumeroDocenti;

    private GestoreDocenti gestore;

    /**
     * @brief Riceve il servizio dei docenti e mostra l'elenco.
     * @param[in] gestore il servizio dei docenti.
     * @pre gestore non è null.
     * @post la tabella mostra tutti i docenti, ordinati per cognome e poi per nome.
     */
    public void inizializza(GestoreDocenti gestore) {
        if (this.gestore == null) {
            this.gestore = gestore;
            colEmail.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getEmail()));
            colNome.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getNome()));
            colCognome.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getCognome()));
            for (TableColumn<Docente, ?> colonna : tabellaDocenti.getColumns()) colonna.setSortable(false);
            btnModifica.disableProperty().bind(tabellaDocenti.getSelectionModel().selectedItemProperty().isNull());
            btnElimina.disableProperty().bind(tabellaDocenti.getSelectionModel().selectedItemProperty().isNull());
        }
        this.gestore = gestore;
        aggiornaTabella();
    }

    /**
     * @brief Pulsante "Nuovo docente". Apre il modulo vuoto per inserire un
     *        nuovo docente.
     * @post se l'operatore ha confermato, la tabella contiene il nuovo docente
     *       se ha annullato, l'archivio e la tabella sono come prima.
     */
    @FXML
    public void nuovo() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ModuloDocente.fxml"));
            Parent root = loader.load();
            ModuloDocenteController controller = loader.getController();
            controller.inizializza(gestore);
            Stage finestra = new Stage();
            finestra.initOwner(tabellaDocenti.getScene().getWindow());
            finestra.initModality(Modality.APPLICATION_MODAL);
            finestra.setTitle("Nuovo docente");
            root.getStylesheets().add(getClass().getResource("stile.css").toExternalForm());
            finestra.setScene(new Scene(root));
            finestra.showAndWait();
            if (Boolean.TRUE.equals(root.getUserData())) aggiornaTabella();
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Impossibile aprire il modulo: " + e.getMessage()).showAndWait();
        }
    }

    /**
     * @brief Pulsante "Modifica". Apre il modulo con il docente selezionato.
     * @post se l'operatore ha confermato, la tabella mostra il docente con i
     *       nuovi dati se ha annullato, l'archivio e la tabella sono come prima.
     */
    @FXML
    public void modifica() {
        Docente selezionato = tabellaDocenti.getSelectionModel().getSelectedItem();
        if (selezionato == null) return;
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ModuloDocente.fxml"));
            Parent root = loader.load();
            ModuloDocenteController controller = loader.getController();
            controller.inizializza(gestore);
            controller.impostaDocente(selezionato);
            Stage finestra = new Stage();
            finestra.initOwner(tabellaDocenti.getScene().getWindow());
            finestra.initModality(Modality.APPLICATION_MODAL);
            finestra.setTitle("Modifica docente");
            root.getStylesheets().add(getClass().getResource("stile.css").toExternalForm());
            finestra.setScene(new Scene(root));
            finestra.showAndWait();
            if (Boolean.TRUE.equals(root.getUserData())) aggiornaTabella();
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Impossibile aprire il modulo: " + e.getMessage()).showAndWait();
        }
    }

    /**
     * @brief Pulsante "Elimina". Elimina il docente selezionato dopo una
     *        conferma che stampa anche quante prenotazioni future ha.
     * @post se l'operatore ha confermato, il docente e tutte le sue prenotazioni
     *       non sono più nell'archivio né nella tabella. Se ha annullato, o se
     *       nessun docente era selezionato, non cambia niente.
     */
    @FXML
    public void elimina() {
        Docente selezionato = tabellaDocenti.getSelectionModel().getSelectedItem();
        if (selezionato == null) return;
        int future = gestore.contaPrenotazioniFuture(selezionato);
        Alert domanda = new Alert(Alert.AlertType.CONFIRMATION, "Eliminare docente e tutte le sue prenotazioni? Prenotazioni future: " + future, ButtonType.OK, ButtonType.CANCEL);
        if (domanda.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            gestore.elimina(selezionato);
            cerca();
        }
    }

    /**
     * @brief Pulsante "Cerca". Mostra solo i docenti che rispettano il criterio
     *        scelto
     * @post l'archivio non cambia. La tabella mostra i docenti trovati, con lo
     *       stesso ordinamento.
     *       Tutti i docenti se il criterio è vuoto,
     *       nessuno con anche il messaggio "Nessun docente trovato", se nessuno
     *       corrisponde
     */
    @FXML
    public void cerca() {
        labelErroreRicerca.setText("");
        campoRicerca.setBorder(null);
        String testo = campoRicerca.getText().trim();
        String criterio = comboCriterio.getValue();
        List<Docente> risultati;
        if ("E-mail".equals(criterio) && !testo.isEmpty()) {
            Docente trovato = gestore.cercaPerEmail(testo);
            risultati = new ArrayList<>();
            if (trovato != null) risultati.add(trovato);
        } else if ("Nome o cognome".equals(criterio) && !testo.isEmpty()) {
            risultati = gestore.cercaPerNomeOCognome(testo);
        } else {
            risultati = gestore.elenco();
        }
        tabellaDocenti.setItems(FXCollections.observableArrayList(risultati));
        tabellaDocenti.refresh();
        labelNumeroDocenti.setText(risultati.isEmpty() ? "Nessun docente trovato" : risultati.size() + " docenti");
    }

    /**
     * @brief Ricarica la tabella con l'elenco aggiornato.
     */
    private void aggiornaTabella() {
        comboCriterio.setValue("Tutti");
        campoRicerca.clear();
        cerca();
    }
}
