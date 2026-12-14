/**
 * @file AuleController.java
 * @brief Controller della scheda Aule dell'interfaccia grafica.
 * @author Federico Di Prete (commenti Doxygen)
 * @author Giada Primavera (implementazione classe)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.servizi.GestoreAule;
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
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * @brief Controller della scheda Aule: tabella delle aule, ricerca e pulsanti
 *        per inserire, modificare ed eliminare.
 *
 *        Visto che è un controller non contiene regole: legge i campi, chiama
 *        GestoreAule e mostra il risultato o eventualmente l'eccezione.
 */
public class AuleController {
    @FXML
    private ComboBox<String> comboCriterio;
    @FXML
    private TextField campoRicerca;
    @FXML
    private Button btnCerca;
    @FXML
    private Label labelErroreRicerca;
    @FXML
    private TableView<Aula> tabellaAule;
    @FXML
    private TableColumn<Aula, String> colCodice;
    @FXML
    private TableColumn<Aula, String> colNome;
    @FXML
    private TableColumn<Aula, String> colEdificio;
    @FXML
    private TableColumn<Aula, String> colPiano;
    @FXML
    private TableColumn<Aula, String> colCapienza;
    @FXML
    private Button btnNuova;
    @FXML
    private Button btnModifica;
    @FXML
    private Button btnElimina;
    @FXML
    private Label labelNumeroAule;

    private GestoreAule gestore;

    /**
     * @brief Riceve il servizio delle aule e mostra l'elenco.
     * @param[in] gestore il servizio delle aule.
     * @pre gestore non è null.
     * @post la tabella mostra tutte le aule, ordinate per codice
     */
    public void inizializza(GestoreAule gestore) {
        if (this.gestore == null) {
            this.gestore = gestore;
            colCodice.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getCodice()));
            colNome.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getNome()));
            colEdificio.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getEdificio()));
            colPiano.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getPiano())));
            colCapienza.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getCapienza())));
            for (TableColumn<Aula, ?> colonna : tabellaAule.getColumns()) colonna.setSortable(false);
            btnModifica.disableProperty().bind(tabellaAule.getSelectionModel().selectedItemProperty().isNull());
            btnElimina.disableProperty().bind(tabellaAule.getSelectionModel().selectedItemProperty().isNull());
        }
        this.gestore = gestore;
        aggiornaTabella();
    }

    /**
     * @brief Pulsante "Nuova aula": apre il modulo vuoto per creare una nuova aula.
     * @post se l'operatore ha confermato, la tabella contiene la nuova aula;
     *       se ha annullato, l'archivio e la tabella sono come prima.
     */
    @FXML
    public void nuova() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ModuloAula.fxml"));
            Parent root = loader.load();
            ModuloAulaController controller = loader.getController();
            controller.inizializza(gestore);
            Stage finestra = new Stage();
            finestra.initOwner(tabellaAule.getScene().getWindow());
            finestra.initModality(Modality.APPLICATION_MODAL);
            finestra.setTitle("Nuova aula");
            root.getStylesheets().add(getClass().getResource("stile.css").toExternalForm());
            finestra.setScene(new Scene(root));
            finestra.showAndWait();
            if (Boolean.TRUE.equals(root.getUserData())) aggiornaTabella();
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Impossibile aprire il modulo: " + e.getMessage()).showAndWait();
        }
    }

    /**
     * @brief Pulsante "Modifica": apre il modulo con l'aula selezionata.
     * @post se l'operatore ha confermato, la tabella mostra l'aula con i nuovi
     *       dati; se ha annullato o non ha selezionato aule, l'archivio e la
     *       tabella sono come prima.
     */
    @FXML
    public void modifica() {
        Aula selezionato = tabellaAule.getSelectionModel().getSelectedItem();
        if (selezionato == null) return;
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ModuloAula.fxml"));
            Parent root = loader.load();
            ModuloAulaController controller = loader.getController();
            controller.inizializza(gestore);
            controller.impostaAula(selezionato);
            Stage finestra = new Stage();
            finestra.initOwner(tabellaAule.getScene().getWindow());
            finestra.initModality(Modality.APPLICATION_MODAL);
            finestra.setTitle("Modifica aula");
            root.getStylesheets().add(getClass().getResource("stile.css").toExternalForm());
            finestra.setScene(new Scene(root));
            finestra.showAndWait();
            if (Boolean.TRUE.equals(root.getUserData())) aggiornaTabella();
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Impossibile aprire il modulo: " + e.getMessage()).showAndWait();
        }
    }

    /**
     * @brief Pulsante "Elimina".
     *
     *        Chiede al gestore quante prenotazioni future ha l'aula, chiede
     *        conferma
     *        mostrando quel numero e, se l'operatore conferma, elimina l'aula.
     * 
     * @post se l'operatore ha confermato, l'aula e tutte le sue prenotazioni
     *       non sono più nell'archivio né nella tabella; se ha annullato, o se
     *       nessuna aula era selezionata (in questo caso compare un messaggio),
     *       l'archivio e la tabella sono come prima.
     */
    @FXML
    public void elimina() {
        Aula selezionato = tabellaAule.getSelectionModel().getSelectedItem();
        if (selezionato == null) return;
        int future = gestore.contaPrenotazioniFuture(selezionato);
        Alert domanda = new Alert(Alert.AlertType.CONFIRMATION, "Eliminare aula e tutte le sue prenotazioni? Prenotazioni future: " + future, ButtonType.OK, ButtonType.CANCEL);
        if (domanda.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            gestore.elimina(selezionato);
            cerca();
        }
    }

    /**
     * @brief Pulsante "Cerca": mostra solo le aule che rispettano il criterio
     *        scelto
     * 
     * @post l'archivio non cambia. La tabella mostra le aule che rispettano
     *       il criterio, ordinate per codice; tutte le aule se il criterio è vuoto;
     *       nessuna, con il messaggio "Nessuna aula trovata", se nessuna
     *       corrisponde.
     *       Se la capienza minima non è un numero valido quindi positivo ed intero
     *       compare un
     *       messaggio di errore e la tabella resta come prima.
     * 
     */
    @FXML
    public void cerca() {
        labelErroreRicerca.setText("");
        campoRicerca.setBorder(null);
        String testo = campoRicerca.getText().trim();
        String criterio = comboCriterio.getValue();
        List<Aula> risultati;
        if ("Codice".equals(criterio) && !testo.isEmpty()) {
            Aula trovata = gestore.cercaPerCodice(testo);
            risultati = new ArrayList<>();
            if (trovata != null) risultati.add(trovata);
        } else if ("Capienza minima".equals(criterio) && !testo.isEmpty()) {
            try {
                int minima = Integer.parseInt(testo);
                if (minima <= 0) throw new NumberFormatException();
                risultati = gestore.cercaPerCapienza(minima);
            } catch (NumberFormatException e) {
                labelErroreRicerca.setText("La capienza minima deve essere un numero intero positivo.");
                campoRicerca.setBorder(new Border(new BorderStroke(Color.FIREBRICK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, new BorderWidths(2))));
                return;
            }
        } else if ("Nome".equals(criterio) && !testo.isEmpty()) {
            risultati = gestore.cercaPerNome(testo);
        } else {
            risultati = gestore.elenco();
        }
        tabellaAule.setItems(FXCollections.observableArrayList(risultati));
        tabellaAule.refresh();
        labelNumeroAule.setText(risultati.isEmpty() ? "Nessuna aula trovata" : risultati.size() + " aule");
    }

    /**
     * @brief Ricarica la tabella con l'elenco aggiornato.
     * @pre inizializza() è già stato chiamato.
     * @post la tabella mostra tutte le aule, ordinate per codice.
     */
    private void aggiornaTabella() {
        comboCriterio.setValue("Tutte");
        campoRicerca.clear();
        cerca();
    }
}
