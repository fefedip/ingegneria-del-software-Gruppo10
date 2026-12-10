/**
 * @file ReportConflittiController.java
 * @brief Controller della finestra con i conflitti di una prenotazione ricorrente.
 * @author Federico Di Prete (commenti Doxygen)
 * @author Francesco Gargiulo (implementazione)
 */
package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.AnteprimaSerie;
import it.unisa.gruppo10.servizi.Conflitto;
import it.unisa.gruppo10.servizi.MotivoConflitto;
import java.time.format.DateTimeFormatter;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

/**
 * @brief Controller della finestra con l'elenco delle occorrenze in conflitto
 *        di una serie e i pulsanti "Inserisci solo le libere" e "Annulla".
 */
public class ReportConflittiController {
    @FXML
    private Label labelRiepilogo;
    @FXML
    private TableView<Conflitto> tabellaConflitti;
    @FXML
    private TableColumn<Conflitto, String> colData;
    @FXML
    private TableColumn<Conflitto, String> colFascia;
    @FXML
    private TableColumn<Conflitto, String> colMotivo;
    @FXML
    private TableColumn<Conflitto, String> colAula;
    @FXML
    private TableColumn<Conflitto, String> colDocente;
    @FXML
    private TableColumn<Conflitto, String> colTipo;
    @FXML
    private TableColumn<Conflitto, String> colPrenotazione;
    @FXML
    private Button btnAnnulla;
    @FXML
    private Button btnSoloLibere;
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu");
    private static final DateTimeFormatter ORA = DateTimeFormatter.ofPattern("HH:mm");

    /** La scelta dell'operatore: true se vuole inserire solo le libere. */
    private boolean soloLibere;

    /**
     * @brief Mostra le occorrenze in conflitto e aspetta la scelta
     *        dell'operatore.
     *
     *        Per ogni occorrenza in conflitto si vedono la data, il motivo
     *        e la prenotazione con cui c'è il conflitto.
     *
     * @param[in] anteprima l'anteprima della serie, con i conflitti da mostrare.
     * @return true se l'operatore ha scelto "Inserisci solo le libere", false
     *         se ha scelto "Annulla" o ha chiuso la finestra.
     * @pre anteprima non è null, ha conflitti e non sono tutte in conflitto.
     * @post l'archivio non cambia e la finestra è chiusa.
     */
    public boolean mostra(AnteprimaSerie anteprima) {
        soloLibere = false;
        colData.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getCandidata().getFascia().getData().format(DATA)));
        colFascia.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getEsistente().getFascia().getOraInizio().format(ORA) + " - " + r.getValue().getEsistente().getFascia().getOraFine().format(ORA)));
        colMotivo.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getMotivo() == MotivoConflitto.AULA_OCCUPATA ? "Aula occupata" : "Docente impegnato"));
        colAula.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getEsistente().getAula().getCodice()));
        colDocente.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getEsistente().getDocente().getNome() + " " + r.getValue().getEsistente().getDocente().getCognome()));
        colTipo.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getEsistente().getTipo().name()));
        colPrenotazione.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getEsistente().getDenominazione()));
        tabellaConflitti.setItems(FXCollections.observableArrayList(anteprima.getConflitti()));
        labelRiepilogo.setText(anteprima.getNumeroOccorrenze() + " occorrenze libere su " + anteprima.getSerie().generaDate().size());
        Stage finestra = (Stage) tabellaConflitti.getScene().getWindow();
        finestra.showAndWait();
        return soloLibere;
    }

    /**
     * @brief Pulsante "Inserisci solo le libere". Chiude la finestra.
     * @post mostra() restituisce true.
     */
    @FXML
    public void inserisciSoloLibere() {
        soloLibere = true;
        ((Stage) btnSoloLibere.getScene().getWindow()).close();
    }

    /**
     * @brief Pulsante "Annulla". Chiude la finestra.
     * @post mostra() restituisce false.
     */
    @FXML
    public void annulla() {
        soloLibere = false;
        ((Stage) btnAnnulla.getScene().getWindow()).close();
    }
}
