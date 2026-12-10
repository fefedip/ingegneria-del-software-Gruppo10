/**
 * @file ModuloDocenteController.java
 * @brief Controller della finestra per inserire o modificare un docente.
 * @author Federico Di Prete (commenti Doxygen)
 * @author Giada Primavera (implementazione)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.servizi.GestoreDocenti;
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
 * @brief Controller della finestra con i campi di un docente, usata sia per
 *        inserire sia per modificare.
 */
public class ModuloDocenteController {
    @FXML
    private Label labelTitolo;
    @FXML
    private TextField campoEmail;
    @FXML
    private TextField campoNome;
    @FXML
    private TextField campoCognome;
    @FXML
    private Label labelErrore;
    @FXML
    private Button btnAnnulla;
    @FXML
    private Button btnConferma;

    private GestoreDocenti gestore;
    /** Il docente da modificare, oppure null per un inserimento. */
    private Docente docente;

    /**
     * @brief Riceve il servizio dei docenti. Lo chiama DocentiController
     *        quando apre la finestra.
     * @param[in] gestore il servizio dei docenti.
     * @pre gestore non è null.
     * @post la finestra è pronta per inserire un nuovo docente.
     */
    public void inizializza(GestoreDocenti gestore) {
        this.gestore = gestore;
        this.docente = null;
    }

    /**
     * @brief Prepara la finestra per modificare un docente. Va chiamato dopo
     *        inizializza().
     * @param[in] docente il docente da modificare.
     * @pre docente non è null.
     * @post i campi mostrano i dati del docente e l'e-mail non si può
     *       modificare. Conferma modifica questo docente invece di crearne
     *       uno nuovo.
     */
    public void impostaDocente(Docente docente) {
        this.docente = docente;
        labelTitolo.setText("Modifica docente");
        campoEmail.setText(docente.getEmail());
        campoNome.setText(docente.getNome());
        campoCognome.setText(docente.getCognome());
        campoEmail.setDisable(true);
    }

    /**
     * @brief Pulsante "Conferma". Inserisce o modifica il docente con
     *        GestoreDocenti.
     *
     * @post se i dati sono validi, il docente è nell'archivio con i dati
     *       scritti e la finestra è chiusa. Se un dato non va bene, il campo
     *       sbagliato è evidenziato con il messaggio, la finestra resta aperta
     *       e l'archivio non cambia.
     */
    @FXML
    public void conferma() {
        labelErrore.setText("");
        campoEmail.setBorder(null);
        campoNome.setBorder(null);
        campoCognome.setBorder(null);
        try {
            if (docente == null) gestore.inserisci(campoEmail.getText(), campoNome.getText(), campoCognome.getText());
            else gestore.modifica(docente, campoNome.getText(), campoCognome.getText());
            new Alert(Alert.AlertType.INFORMATION, "Dati registrati nell’archivio.").showAndWait();
            btnConferma.getScene().getRoot().setUserData(Boolean.TRUE);
            ((Stage) btnConferma.getScene().getWindow()).close();
        } catch (DatiNonValidiException e) {
            evidenziaErrore(e);
        }
    }

    /**
     * @brief Pulsante "Annulla" chiude la finestra.
     * @post l'archivio non cambia.
     */
    @FXML
    public void annulla() {
        ((Stage) btnAnnulla.getScene().getWindow()).close();
    }

    /**
     * @brief Evidenzia il campo indicato dall'eccezione e mostra il messaggio.
     * @param[in] e l'eccezione lanciata dal gestore.
     */
    private void evidenziaErrore(DatiNonValidiException e) {
        labelErrore.setText(e.getMessage());
        Region campo = null;
        switch (e.getCampo()) {
            case "email": campo = campoEmail; break;
            case "nome": campo = campoNome; break;
            case "cognome": campo = campoCognome; break;
        }
        if (campo != null) {
            campo.setBorder(new Border(new BorderStroke(Color.FIREBRICK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, new BorderWidths(2))));
            campo.requestFocus();
        }
    }
}
