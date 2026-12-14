/**
 * @file ModuloPrenotazioneController.java
 * @brief Controller della finestra per inserire o modificare una prenotazione.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione) Federico Di Prete
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.FasciaOraria;
import it.unisa.gruppo10.modello.Prenotazione;
import it.unisa.gruppo10.modello.SerieRicorrente;
import it.unisa.gruppo10.modello.TipoAttivita;
import it.unisa.gruppo10.servizi.AnteprimaSerie;
import it.unisa.gruppo10.servizi.Conflitto;
import it.unisa.gruppo10.servizi.ConflittoException;
import it.unisa.gruppo10.servizi.GestorePrenotazioni;
import it.unisa.gruppo10.servizi.MotivoConflitto;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import javafx.util.converter.LocalDateStringConverter;

/**
 * @brief Controller della finestra per una prenotazione singola o ricorrente,
 *        usata anche per la modifica.
 *
 *        Aula e docente si scelgono da un elenco, orari e date da controlli che
 *        permettono solo i valori ammessi, così l'operatore non scrive a mano
 *        codici, e-mail o orari.
 * @see ReportConflittiController
 */
public class ModuloPrenotazioneController {

    private GestorePrenotazioni gestore;
    /** La prenotazione da modificare, oppure null per un inserimento. */
    private Prenotazione prenotazione;

    // gli oggetti li crea FXMLLoader e me li collega con fx:id
    @FXML
    private Label labelTitolo;
    @FXML
    private RadioButton radioSingola;
    @FXML
    private RadioButton radioRicorrente;
    @FXML
    private ComboBox<Aula> comboAula;
    @FXML
    private ComboBox<Docente> comboDocente;
    @FXML
    private ComboBox<TipoAttivita> comboTipoAttivita;
    @FXML
    private TextField campoDenominazione;
    @FXML
    private Label labelDataInizio;
    @FXML
    private DatePicker dataInizio;
    @FXML
    private ComboBox<LocalTime> comboOraInizio;
    @FXML
    private ComboBox<LocalTime> comboOraFine;
    @FXML
    private TitledPane pannelloRicorrenza;
    @FXML
    private DatePicker dataFine;
    @FXML
    private CheckBox checkLunedi;
    @FXML
    private CheckBox checkMartedi;
    @FXML
    private CheckBox checkMercoledi;
    @FXML
    private CheckBox checkGiovedi;
    @FXML
    private CheckBox checkVenerdi;
    @FXML
    private Label labelErrore;
    @FXML
    private Button btnAnnulla;
    @FXML
    private Button btnConferma;
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu");
    private static final DateTimeFormatter ORA = DateTimeFormatter.ofPattern("HH:mm");

    /**
     * @brief Riceve il gestore e gli elenchi aggiornati di aule e docenti.
     *        Lo chiama PrenotazioniController quando apre la finestra.
     * @param[in] gestore il servizio delle prenotazioni.
     * @param[in] aule le aule tra cui scegliere.
     * @param[in] docenti i docenti tra cui scegliere.
     * @pre i parametri non sono null.
     * @post la finestra è pronta per una nuova prenotazione, con le aule e i
     *       docenti ricevuti negli elenchi.
     */

    public void inizializza(GestorePrenotazioni gestore, List<Aula> aule, List<Docente> docenti) {
        this.gestore = gestore;
        this.prenotazione = null; // null se devo inserire e non modificare

        // scelgo come mostrare gli oggetti nelle combo senza cambiare il modello
        comboAula.setConverter(new StringConverter<Aula>() {
            @Override
            public String toString(Aula valore) {
                return valore == null ? "" : valore.getCodice() + " - " + valore.getNome();
            }

            @Override
            public Aula fromString(String testo) {
                return null; // non editabile ma devo implementarlo perche' astratto
            }
        });

        comboDocente.setConverter(new StringConverter<Docente>() {
            @Override
            public String toString(Docente valore) {
                return valore == null ? ""
                        : valore.getNome() + " " + valore.getCognome() + " (" + valore.getEmail() + ")";
            }

            @Override
            public Docente fromString(String testo) {
                return null;
            }
        });

        comboAula.setItems(FXCollections.observableArrayList(aule));
        comboDocente.setItems(FXCollections.observableArrayList(docenti));
        // prendo direttamente tutti i valori dell'enum
        comboTipoAttivita.setItems(FXCollections.observableArrayList(TipoAttivita.values()));
        comboTipoAttivita.setValue(TipoAttivita.LEZIONE);

        // formato delle date e giorni selezionabili, il valore resta LocalDate
        dataInizio.setConverter(new LocalDateStringConverter(DATA, DATA));
        dataInizio.setDayCellFactory(p -> new DateCell() {
            @Override
            public void updateItem(LocalDate giorno, boolean vuota) {
                super.updateItem(giorno, vuota);
                setDisable(vuota || giorno == null || giorno.getDayOfWeek().getValue() > 5
                        || giorno.isBefore(LocalDate.now()));
            }
        });

        dataFine.setConverter(new LocalDateStringConverter(DATA, DATA));
        // per la serie la fine deve essere dopo l'inizio ed entro i mesi previsti
        dataFine.setDayCellFactory(p -> new DateCell() {
            @Override
            public void updateItem(LocalDate giorno, boolean vuota) {
                super.updateItem(giorno, vuota);
                setDisable(vuota || giorno == null || giorno.getDayOfWeek().getValue() > 5
                        || dataInizio.getValue() == null || !giorno.isAfter(dataInizio.getValue())
                        || giorno.isAfter(dataInizio.getValue().plusMonths(SerieRicorrente.DURATA_MAX_MESI)));
            }
        });

        for (LocalTime ora = FasciaOraria.INIZIO_GIORNATA; ora
                .isBefore(FasciaOraria.FINE_GIORNATA); ora = ora.plusHours(1)) {
            comboOraInizio.getItems().add(ora);
        }

        // se non ho scelto l'inizio non posso scegliere la fine
        comboOraFine.disableProperty().bind(comboOraInizio.valueProperty().isNull());
        // ricostruisco gli orari finali quando cambia l'inizio
        comboOraInizio.valueProperty().addListener((obs, precedente, scelta) -> {
            LocalTime finePrecedente = comboOraFine.getValue();
            comboOraFine.getItems().clear();
            comboOraFine.setValue(null);
            if (scelta != null) {
                for (LocalTime ora = scelta.plusHours(1); !ora.isAfter(FasciaOraria.FINE_GIORNATA); ora = ora
                        .plusHours(1)) {
                    comboOraFine.getItems().add(ora);
                }
            }
            // mantengo la fine precedente se ancora valida
            if (comboOraFine.getItems().contains(finePrecedente)) {
                comboOraFine.setValue(finePrecedente);
            }
        });

        dataFine.disableProperty().bind(dataInizio.valueProperty().isNull());
        // il binding disabilita ma non cancella una data gia' scelta diventata non
        // valida
        dataInizio.valueProperty().addListener((obs, prima, scelta) -> {
            LocalDate fine = dataFine.getValue();
            if (scelta == null || (fine != null
                    && (!fine.isAfter(scelta) || fine.isAfter(scelta.plusMonths(SerieRicorrente.DURATA_MAX_MESI))))) {
                dataFine.setValue(null);
            }
        });

        // abilito il pannello solo se seleziono ricorrente
        pannelloRicorrenza.disableProperty().bind(radioRicorrente.selectedProperty().not());
        radioRicorrente.selectedProperty()
                .addListener((obs, prima, scelta) -> labelDataInizio.setText(scelta ? "Data di inizio" : "Data"));
    }

    /**
     * @brief Prepara la finestra per modificare una prenotazione. Va chiamato
     *        dopo inizializza().
     * @param[in] p la prenotazione da modificare.
     * @pre p non è null.
     * @post i campi mostrano i dati della prenotazione e la parte ricorrente è
     *       nascosta: si modifica una sola prenotazione alla volta.
     */
    public void impostaPrenotazione(Prenotazione p) {
        this.prenotazione = p;
        labelTitolo.setText("Modifica prenotazione");
        radioSingola.setSelected(true);
        radioSingola.setDisable(true);
        radioRicorrente.setDisable(true);
        pannelloRicorrenza.setVisible(false);
        pannelloRicorrenza.setManaged(false); // oltre a nasconderlo non voglio che occupi spazio

        // precompilo i campi con la prenotazione che mi hanno passato
        comboAula.setValue(p.getAula());
        comboDocente.setValue(p.getDocente());
        comboTipoAttivita.setValue(p.getTipo());
        campoDenominazione.setText(p.getDenominazione());
        dataInizio.setValue(p.getFascia().getData());
        comboOraInizio.setValue(p.getFascia().getOraInizio());
        comboOraFine.setValue(p.getFascia().getOraFine());
    }

    /**
     * @brief Pulsante "Conferma". Inserisce una prenotazione singola o
     *        ricorrente, oppure salva la modifica.
     *
     * @post se tutto va bene, la prenotazione (o le occorrenze libere della
     *       serie) è nell'archivio, compare un messaggio di conferma e la
     *       finestra è chiusa. In tutti gli altri casi l'archivio non cambia e
     *       la finestra resta aperta:
     *       - un dato non va bene: il campo sbagliato è evidenziato con il
     *       messaggio;
     *       - la prenotazione singola o modificata è in conflitto: compare con
     *       quale prenotazione;
     *       - tutte le occorrenze della serie sono in conflitto: compare un
     *       messaggio di errore;
     *       - alcune occorrenze sono in conflitto: si apre il report e
     *       l'operatore sceglie se inserire solo le libere o annullare;
     *       - l'operatore annulla nel report o non conferma il riepilogo;
     *       - la prenotazione da modificare è già iniziata o passata: compare un
     *       messaggio e non si può modificare.
     */
    @FXML
    public void conferma() {
        labelErrore.setText("");

        // tolgo i bordi degli errori del tentativo precedente
        comboAula.setBorder(null);
        comboDocente.setBorder(null);
        comboTipoAttivita.setBorder(null);
        campoDenominazione.setBorder(null);
        dataInizio.setBorder(null);
        comboOraInizio.setBorder(null);
        comboOraFine.setBorder(null);
        dataFine.setBorder(null);
        pannelloRicorrenza.setBorder(null);

        try {
            Aula aula = comboAula.getValue();
            Docente docente = comboDocente.getValue();
            TipoAttivita tipo = comboTipoAttivita.getValue();
            String denominazione = campoDenominazione.getText();
            LocalDate inizio = dataInizio.getValue();
            LocalTime oraInizio = comboOraInizio.getValue();
            LocalTime oraFine = comboOraFine.getValue();

            // faccio validare data e orari dal modello
            FasciaOraria fascia = new FasciaOraria(inizio, oraInizio, oraFine);
            // per la singola prima e ultima data coincidono, per la serie le prendo
            // dall'anteprima
            LocalDate prima = inizio;
            LocalDate ultima = inizio;

            // se ho una prenotazione sto modificando, altrimenti inserisco
            if (prenotazione != null) {
                gestore.modifica(prenotazione, aula, docente, tipo, denominazione, fascia);
            } else if (radioRicorrente.isSelected()) {
                // raccolgo i giorni spuntati per passarli alla SerieRicorrente
                Set<DayOfWeek> giorni = new HashSet<>();
                if (checkLunedi.isSelected()) {
                    giorni.add(DayOfWeek.MONDAY);
                }
                if (checkMartedi.isSelected()) {
                    giorni.add(DayOfWeek.TUESDAY);
                }
                if (checkMercoledi.isSelected()) {
                    giorni.add(DayOfWeek.WEDNESDAY);
                }
                if (checkGiovedi.isSelected()) {
                    giorni.add(DayOfWeek.THURSDAY);
                }
                if (checkVenerdi.isSelected()) {
                    giorni.add(DayOfWeek.FRIDAY);
                }

                SerieRicorrente serie = new SerieRicorrente(inizio, dataFine.getValue(), giorni);
                // controllo anche l'inizio della serie che potrebbe non essere un giorno
                // selezionato
                if (!fascia.getInizio().isAfter(LocalDateTime.now())) {
                    throw new DatiNonValidiException("dataInizio", "La data e l'ora di inizio devono essere future.");
                }

                // preparaSerie non inserisce ancora niente nell'archivio
                AnteprimaSerie anteprima = gestore.preparaSerie(aula, docente, tipo, denominazione, oraInizio, oraFine,
                        serie);
                if (anteprima.tutteInConflitto()) {
                    new Alert(Alert.AlertType.ERROR, "Tutte le occorrenze sono in conflitto. Nessuna inserita.")
                            .showAndWait();
                    return;
                }

                if (anteprima.haConflitti()) {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("ReportConflitti.fxml"));
                    Parent root = loader.load();
                    ReportConflittiController controller = loader.getController();
                    Stage finestra = new Stage();
                    finestra.initOwner(btnConferma.getScene().getWindow());
                    finestra.initModality(Modality.APPLICATION_MODAL);
                    finestra.setTitle("Conflitti della serie");
                    root.getStylesheets().add(getClass().getResource("stile.css").toExternalForm());
                    finestra.setScene(new Scene(root));
                    // mostra aspetta la scelta, se annulla esco senza inserire
                    if (!controller.mostra(anteprima)) {
                        return;
                    }
                }

                // solo le date libere che verranno effettivamente inserite
                prima = anteprima.getPrimaData();
                ultima = anteprima.getUltimaData();
                String riepilogo = "Inserire " + anteprima.getNumeroOccorrenze() + " occorrenze?\nPrima: "
                        + prima.format(DATA) + "\nUltima: " + ultima.format(DATA);
                Alert domanda = new Alert(Alert.AlertType.CONFIRMATION, riepilogo, ButtonType.OK, ButtonType.CANCEL);
                if (domanda.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
                    return;
                }
                // nel frattempo l'utente potrebbe aver lasciato aperto il riepilogo
                if (!fascia.getInizio().isAfter(LocalDateTime.now())) {
                    throw new DatiNonValidiException("dataInizio", "L'inizio della serie non è più futuro.");
                }
                // solo adesso inserisco le occorrenze libere
                gestore.confermaSerie(anteprima);
            } else {
                gestore.inserisciSingola(aula, docente, tipo, denominazione, fascia);
            }

            new Alert(Alert.AlertType.INFORMATION,
                    "Prenotazione registrata nell'archivio. I dati saranno salvati su file con Salva o alla chiusura.")
                    .showAndWait();
            // passo al primo controller le date da mettere nei filtri dopo la chiusura
            btnConferma.getScene().getRoot().setUserData(new LocalDate[] { prima, ultima });
            ((Stage) btnConferma.getScene().getWindow()).close();
        } catch (DatiNonValidiException e) {
            evidenziaErrore(e);
        } catch (ConflittoException e) {
            mostraConflitti(e);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Impossibile aprire il report: " + e.getMessage()).showAndWait();
        }
    }

    /**
     * @brief Pulsante "Annulla". Chiude la finestra.
     * @post l'archivio non cambia.
     */
    @FXML
    public void annulla() {
        ((Stage) btnAnnulla.getScene().getWindow()).close(); // chiudo senza chiamare il gestore
    }

    /**
     * @brief Mostra con quali prenotazioni c'è il conflitto e perché: aula
     *        occupata o docente impegnato.
     * @param[in] e l'eccezione con i conflitti.
     */
    private void mostraConflitti(ConflittoException e) {
        String messaggio = "Prenotazione non disponibile.\n";
        // uso i conflitti gia' trovati dal gestore per spiegare con cosa collide
        for (Conflitto c : e.getConflitti()) {
            Prenotazione p = c.getEsistente();
            FasciaOraria f = p.getFascia();
            String motivo = c.getMotivo() == MotivoConflitto.AULA_OCCUPATA ? "Aula occupata" : "Docente impegnato";
            messaggio += motivo + ": " + f.getData().format(DATA) + " " + f.getOraInizio().format(ORA) + " - "
                    + f.getOraFine().format(ORA) + " | " + p.getAula().getCodice() + " | " + p.getDocente().getNome()
                    + " " + p.getDocente().getCognome() + " | " + p.getDenominazione() + "\n";
        }
        new Alert(Alert.AlertType.ERROR, messaggio).showAndWait();
    }

    /**
     * @brief Evidenzia il campo indicato dall'eccezione e mostra il messaggio.
     * @param[in] e l'eccezione lanciata dal gestore o da un oggetto del modello.
     */
    private void evidenziaErrore(DatiNonValidiException e) {
        labelErrore.setText(e.getMessage());
        Region campo = null; // tipo comune ai componenti su cui metto il bordo

        // getCampo mi dice quale componente evidenziare
        switch (e.getCampo()) {
            case "aula":
                campo = comboAula;
                break;
            case "docente":
                campo = comboDocente;
                break;
            case "tipo":
                campo = comboTipoAttivita;
                break;
            case "denominazione":
                campo = campoDenominazione;
                break;
            case "data":
            case "dataInizio":
            case "fascia":
                campo = dataInizio;
                break;
            case "oraInizio":
                campo = comboOraInizio;
                break;
            case "oraFine":
                campo = comboOraFine;
                break;
            case "dataFine":
                campo = dataFine;
                break;
            case "giorni":
                campo = pannelloRicorrenza;
                break;
        }

        if (campo != null) {
            campo.setBorder(new Border(new BorderStroke(Color.FIREBRICK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY,
                    new BorderWidths(2))));
            campo.requestFocus();
        }
    }
}