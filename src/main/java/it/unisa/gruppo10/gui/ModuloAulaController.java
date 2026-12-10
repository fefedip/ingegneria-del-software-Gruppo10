/**
 * @file ModuloAulaController.java
 * @brief Controller della finestra per inserire o modificare un'aula.
 * @author Federico Di Prete (commenti Doxygen)
 * @author Giada Primavera (implementazione classe)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.servizi.GestoreAule;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * @brief Controller della finestra con i campi di un'aula, usata sia per
 *        inserire sia per modificare.
 *
 *        Se riceve un'aula con impostaAula() la
 *        modifica, altrimenti ne inserisce una nuova.
 */
public class ModuloAulaController {
    @FXML
    private Label labelTitolo;
    @FXML
    private TextField campoCodice;
    @FXML
    private TextField campoNome;
    @FXML
    private TextField campoEdificio;
    @FXML
    private TextField campoPiano;
    @FXML
    private TextField campoCapienza;
    @FXML
    private Label labelErrore;
    @FXML
    private Button btnAnnulla;
    @FXML
    private Button btnConferma;

    private GestoreAule gestore;
    /** L'aula da modificare, oppure null per un inserimento. */
    private Aula aula;

    /**
     * @brief Riceve il servizio delle aule. Lo chiama AuleController quando
     *        apre la finestra.
     * @param[in] gestore il servizio delle aule.
     * @pre gestore non è null.
     * @post la finestra è pronta per inserire una nuova aula.
     */
    public void inizializza(GestoreAule gestore) {
        this.gestore = gestore;
        this.aula = null;
    }

    /**
     * @brief Prepara la finestra per modificare un'aula. Va chiamato dopo
     *        inizializza().
     * @param[in] aula l'aula da modificare.
     * @pre aula non è null.
     * @post i campi mostrano i dati dell'aula e il codice non si può
     *       modificare; Conferma modifica l'aula invece di crearne
     *       una nuova.
     */
    public void impostaAula(Aula aula) {
        this.aula = aula;
        labelTitolo.setText("Modifica aula");
        campoCodice.setText(aula.getCodice());
        campoNome.setText(aula.getNome());
        campoEdificio.setText(aula.getEdificio());
        campoPiano.setText(String.valueOf(aula.getPiano()));
        campoCapienza.setText(String.valueOf(aula.getCapienza()));
        campoCodice.setDisable(true);
    }

    /**
     * @brief Pulsante "Conferma". Inserisce o modifica l'aula con GestoreAule.
     *
     * @post se i dati sono validi, l'aula è nell'archivio con i dati scritti
     *       e la finestra è chiusa. Se un dato non va bene, il campo sbagliato è
     *       evidenziato con il messaggio, la finestra resta aperta e l'archivio non
     *       cambia.
     */
    @FXML
    public void conferma() {
        labelErrore.setText("");
        campoCodice.setBorder(null);
        campoNome.setBorder(null);
        campoEdificio.setBorder(null);
        campoPiano.setBorder(null);
        campoCapienza.setBorder(null);
        try {
            int piano;
            int capienza;
            try {
                piano = Integer.parseInt(campoPiano.getText().trim());
            } catch (NumberFormatException e) {
                throw new DatiNonValidiException("piano", "Il piano deve essere un numero intero tra -3 e 10.");
            }
            try {
                capienza = Integer.parseInt(campoCapienza.getText().trim());
            } catch (NumberFormatException e) {
                throw new DatiNonValidiException("capienza", "La capienza deve essere un numero intero tra 1 e 1000.");
            }
            if (aula == null) gestore.inserisci(campoCodice.getText(), campoNome.getText(), campoEdificio.getText(), piano, capienza);
            else gestore.modifica(aula, campoNome.getText(), campoEdificio.getText(), piano, capienza);
            new Alert(Alert.AlertType.INFORMATION, "Dati registrati nell’archivio.").showAndWait();
            btnConferma.getScene().getRoot().setUserData(Boolean.TRUE);
            ((Stage) btnConferma.getScene().getWindow()).close();
        } catch (DatiNonValidiException e) {
            evidenziaErrore(e);
        }
    }

    /**
     * @brief Pulsante "Annulla". Chiude la finestra.
     * @post l'archivio non cambia.
     */
    @FXML
    public void annulla() {
        ((Stage) btnAnnulla.getScene().getWindow()).close();
    }

    /**
     * @brief Evidenzia il campo indicato dall'eccezione e mostra il messaggio
     *
     * @param[in] e l'eccezione lanciata dal gestore.
     */
    private void evidenziaErrore(DatiNonValidiException e) {
        labelErrore.setText(e.getMessage());
        Region campo = null;
        switch (e.getCampo()) {
            case "codice": campo = campoCodice; break;
            case "nome": campo = campoNome; break;
            case "edificio": campo = campoEdificio; break;
            case "piano": campo = campoPiano; break;
            case "capienza": campo = campoCapienza; break;
        }
        if (campo != null) {
            campo.setBorder(new Border(new BorderStroke(Color.FIREBRICK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, new BorderWidths(2))));
            campo.requestFocus();
        }
    }
}
