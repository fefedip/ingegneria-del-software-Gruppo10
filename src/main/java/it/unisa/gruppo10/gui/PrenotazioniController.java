/**
 * @file PrenotazioniController.java
 * @brief Controller della scheda Prenotazioni dell'interfaccia grafica.
 * @author Federico Di Prete (commenti Doxygen)
 * @author Federico Di Prete (implementazione)
 */
package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.FasciaOraria;
import it.unisa.gruppo10.modello.Prenotazione;
import it.unisa.gruppo10.servizi.GestoreAule;
import it.unisa.gruppo10.servizi.GestoreDocenti;
import it.unisa.gruppo10.servizi.GestorePrenotazioni;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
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
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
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
 * @brief Controller della scheda Prenotazioni: ricerca delle aule libere,
 *        elenco con i filtri, nuova prenotazione, modifica e cancellazione.
 * @see ModuloPrenotazioneController
 */
public class PrenotazioniController {

    private GestorePrenotazioni gestore;
    private GestoreAule gestoreAule;
    private GestoreDocenti gestoreDocenti;

    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu");
    private static final DateTimeFormatter ORA = DateTimeFormatter.ofPattern("HH:mm");

    // non faccio new perche' i componenti vengono creati dal loader e collegati
    // tramite fx:id
    @FXML
    private ComboBox<Aula> comboFiltroAula;
    @FXML
    private ComboBox<Docente> comboFiltroDocente;
    @FXML
    private DatePicker dataFiltroInizio;
    @FXML
    private DatePicker dataFiltroFine;
    @FXML
    private Button btnAzzeraFiltri;
    @FXML
    private Label labelErroreFiltri;
    @FXML
    private TableView<Prenotazione> tabellaPrenotazioni;
    @FXML
    private TableColumn<Prenotazione, String> colData;
    @FXML
    private TableColumn<Prenotazione, String> colOraInizio;
    @FXML
    private TableColumn<Prenotazione, String> colOraFine;
    @FXML
    private TableColumn<Prenotazione, String> colAula;
    @FXML
    private TableColumn<Prenotazione, String> colDocente;
    @FXML
    private TableColumn<Prenotazione, String> colTipo;
    @FXML
    private TableColumn<Prenotazione, String> colDenominazione;
    @FXML
    private TableColumn<Prenotazione, String> colSerie;
    @FXML
    private Button btnModifica;
    @FXML
    private Button btnCancella;
    @FXML
    private Button btnCancellaSerie;
    @FXML
    private Label labelNumeroPrenotazioni;
    @FXML
    private DatePicker dataRicerca;
    @FXML
    private ComboBox<LocalTime> comboRicercaInizio;
    @FXML
    private ComboBox<LocalTime> comboRicercaFine;
    @FXML
    private TextField campoCapienzaMinima;
    @FXML
    private Label labelErroreRicerca;
    @FXML
    private TableView<Aula> tabellaAuleLibere;
    @FXML
    private TableColumn<Aula, String> colCodiceAulaLibera;
    @FXML
    private TableColumn<Aula, String> colNomeAulaLibera;
    @FXML
    private TableColumn<Aula, String> colEdificioAulaLibera;
    @FXML
    private TableColumn<Aula, String> colPianoAulaLibera;
    @FXML
    private TableColumn<Aula, String> colCapienzaAulaLibera;
    @FXML
    private Label labelEsitoRicerca;

    /**
     * @brief Riceve i servizi e mostra l'elenco iniziale.
     * @param[in] gestore il servizio delle prenotazioni.
     * @param[in] gestoreAule il servizio delle aule, per i filtri e il modulo.
     * @param[in] gestoreDocenti il servizio dei docenti, per i filtri e il modulo.
     * @pre i parametri non sono null.
     * @post l'elenco mostra le prenotazioni di oggi, ordinate per ora di inizio.
     */
    public void inizializza(GestorePrenotazioni gestore, GestoreAule gestoreAule,
            GestoreDocenti gestoreDocenti) {
        // configuro queste cose solo la prima volta per non aggiungere piu' volte
        // listener e orari
        if (this.gestore == null) {

            // ogni riga contiene una Prenotazione, con getValue recupero l'oggetto e decido
            // cosa mostrare nella colonna
            // uso SimpleStringProperty perche' la factory vuole un valore osservabile e non
            // una String
            colData.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getFascia().getData().format(DATA)));
            colOraInizio.setCellValueFactory(
                    r -> new SimpleStringProperty(r.getValue().getFascia().getOraInizio().format(ORA)));
            colOraFine.setCellValueFactory(
                    r -> new SimpleStringProperty(r.getValue().getFascia().getOraFine().format(ORA)));
            colAula.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getAula().getCodice()));
            colDocente.setCellValueFactory(r -> new SimpleStringProperty(
                    r.getValue().getDocente().getNome() + " " + r.getValue().getDocente().getCognome()));
            colTipo.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getTipo().name()));
            colDenominazione.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getDenominazione()));
            colSerie.setCellValueFactory(
                    r -> new SimpleStringProperty(r.getValue().isOccorrenzaDiSerie() ? "Sì" : "No"));

            colCodiceAulaLibera.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getCodice()));
            colNomeAulaLibera.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getNome()));
            colEdificioAulaLibera.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getEdificio()));
            colPianoAulaLibera
                    .setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getPiano())));
            colCapienzaAulaLibera
                    .setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getCapienza())));

            // nella combo ho oggetti Aula ma decido io come mostrarli graficamente
            comboFiltroAula.setConverter(new StringConverter<Aula>() {
                @Override
                public String toString(Aula valore) {
                    return valore == null ? "" : valore.getCodice() + " - " + valore.getNome();
                }

                @Override
                public Aula fromString(String testo) {
                    return null; // non mi serve perche' non editabile ma devo implementarlo essendo astratto
                }
            });

            comboFiltroDocente.setConverter(new StringConverter<Docente>() {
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

            // decido il formato con cui mostrare e leggere le date, il valore rimane
            // comunque un LocalDate
            dataFiltroInizio.setConverter(new LocalDateStringConverter(DATA, DATA));
            dataFiltroFine.setConverter(new LocalDateStringConverter(DATA, DATA));

            // personalizzo le singole celle del calendario per non far scegliere date prima
            // di quella iniziale
            dataFiltroFine.setDayCellFactory(p -> new DateCell() {
                @Override
                public void updateItem(LocalDate giorno, boolean vuota) {
                    super.updateItem(giorno, vuota); // mantengo il comportamento originale della cella
                    setDisable(vuota || giorno == null || dataFiltroInizio.getValue() == null
                            || giorno.isBefore(dataFiltroInizio.getValue()));
                }
            });

            dataRicerca.setConverter(new LocalDateStringConverter(DATA, DATA));

            dataRicerca.setDayCellFactory(p -> new DateCell() {
                @Override
                public void updateItem(LocalDate giorno, boolean vuota) {
                    super.updateItem(giorno, vuota);
                    setDisable(vuota || giorno == null || giorno.getDayOfWeek().getValue() > 5); // sabato e domenica
                                                                                                 // valgono 6 e 7
                }
            });

            // prendo gli orari direttamente da FasciaOraria senza riscriverli qui
            for (LocalTime ora = FasciaOraria.INIZIO_GIORNATA; ora
                    .isBefore(FasciaOraria.FINE_GIORNATA); ora = ora.plusHours(1)) {
                comboRicercaInizio.getItems().add(ora);
            }

            // collego le due property, se non ho scelto l'inizio non posso scegliere la
            // fine
            comboRicercaFine.disableProperty().bind(comboRicercaInizio.valueProperty().isNull());

            // ogni volta che cambia l'orario iniziale ricostruisco quelli finali
            // disponibili
            comboRicercaInizio.valueProperty().addListener((obs, precedente, scelta) -> {
                LocalTime finePrecedente = comboRicercaFine.getValue();

                comboRicercaFine.getItems().clear();
                comboRicercaFine.setValue(null); // svuotare la lista non significa necessariamente azzerare il valore

                if (scelta != null) {
                    for (LocalTime ora = scelta.plusHours(1); !ora.isAfter(FasciaOraria.FINE_GIORNATA); ora = ora
                            .plusHours(1)) {
                        comboRicercaFine.getItems().add(ora);
                    }
                }

                // se la fine che avevo scelto prima va ancora bene la mantengo
                if (comboRicercaFine.getItems().contains(finePrecedente)) {
                    comboRicercaFine.setValue(finePrecedente);
                }
            });

            dataFiltroFine.disableProperty().bind(dataFiltroInizio.valueProperty().isNull());

            // il binding disabilita il campo ma non cancella una data gia' scelta che
            // magari ora non va piu' bene
            dataFiltroInizio.valueProperty().addListener((obs, prima, scelta) -> {
                if (scelta == null
                        || (dataFiltroFine.getValue() != null && dataFiltroFine.getValue().isBefore(scelta))) {
                    dataFiltroFine.setValue(null);
                }
            });

            // associo direttamente l'evento al pulsante senza creare un altro metodo
            btnAzzeraFiltri.setOnAction(e -> {
                comboFiltroAula.setValue(null);
                comboFiltroDocente.setValue(null);
                dataFiltroInizio.setValue(null);
                dataFiltroFine.setValue(null);
                filtra();
            });

            // quando cambia la riga selezionata decido quali operazioni puo' fare l'utente
            tabellaPrenotazioni.getSelectionModel().selectedItemProperty().addListener((obs, prima, scelta) -> {
                btnModifica.setDisable(scelta == null || !scelta.isFutura(LocalDateTime.now()));
                btnCancella.setDisable(scelta == null);
                btnCancellaSerie.setDisable(scelta == null || !scelta.isOccorrenzaDiSerie());
            });
        }

        // fuori dall'if per aggiornare aule, docenti e prenotazioni anche quando torno
        // sulla scheda
        this.gestore = gestore;
        this.gestoreAule = gestoreAule;
        this.gestoreDocenti = gestoreDocenti;

        // trasformo la lista normale in una osservabile per poterla passare alla combo
        comboFiltroAula.setItems(FXCollections.observableArrayList(gestoreAule.elenco()));
        comboFiltroDocente.setItems(FXCollections.observableArrayList(gestoreDocenti.elenco()));

        comboFiltroAula.setValue(null);
        comboFiltroDocente.setValue(null);
        dataFiltroInizio.setValue(null);
        dataFiltroFine.setValue(null);

        aggiornaTabella();
    }

    /**
     * @brief Pulsante "Cerca aule disponibili". Mostra le aule libere nella data
     *        e negli orari scelti, con la capienza minima se indicata.
     * @post l'archivio non cambia. Compaiono le aule libere, ordinate per
     *       capienza crescente e poi per codice. Se non ce ne sono, mostra il
     *       messaggio
     *       "Nessuna aula disponibile". Se la data, gli orari o la capienza
     *       minima non vanno bene compare invece un messaggio di errore.
     */
    @FXML
    public void cercaAuleLibere() {
        labelErroreRicerca.setText("");

        // tolgo eventuali bordi rossi della ricerca precedente
        dataRicerca.setBorder(null);
        comboRicercaInizio.setBorder(null);
        comboRicercaFine.setBorder(null);
        campoCapienzaMinima.setBorder(null);

        try {
            // lascio al costruttore di FasciaOraria il controllo dei dati
            FasciaOraria fascia = new FasciaOraria(dataRicerca.getValue(), comboRicercaInizio.getValue(),
                    comboRicercaFine.getValue());

            int minima = 0; // 0 perche' nel gestore indica nessun filtro sulla capienza

            if (!campoCapienzaMinima.getText().trim().isEmpty()) {
                try {
                    minima = Integer.parseInt(campoCapienzaMinima.getText().trim());
                } catch (NumberFormatException e) {
                    // rilancio come DatiNonValidiException cosi' gestisco tutti gli errori nello
                    // stesso catch
                    throw new DatiNonValidiException("capienzaMinima",
                            "La capienza minima deve essere un numero intero.");
                }
            }

            List<Aula> libere = gestore.cercaAuleLibere(fascia, minima);
            tabellaAuleLibere.setItems(FXCollections.observableArrayList(libere));
            labelEsitoRicerca
                    .setText(libere.isEmpty() ? "Nessuna aula disponibile" : libere.size() + " aule disponibili");

        } catch (DatiNonValidiException e) {
            labelErroreRicerca.setText(e.getMessage());

            Region campo = null; // tipo comune ai componenti su cui devo mettere il bordo

            // tramite getCampo capisco quale componente ha causato l'errore
            switch (e.getCampo()) {
                case "data":
                    campo = dataRicerca;
                    break;
                case "oraInizio":
                    campo = comboRicercaInizio;
                    break;
                case "oraFine":
                    campo = comboRicercaFine;
                    break;
                case "capienzaMinima":
                    campo = campoCapienzaMinima;
                    break;
            }

            if (campo != null) {
                campo.setBorder(new Border(new BorderStroke(Color.FIREBRICK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY,
                        new BorderWidths(2))));
                campo.requestFocus(); // porto il focus sul campo sbagliato
            }

            // non lascio a schermo i risultati di una ricerca precedente
            tabellaAuleLibere.getItems().clear();
            labelEsitoRicerca.setText("");
        }
    }

    /**
     * @brief Pulsante "Filtra". Mostra le prenotazioni che rispettano i filtri
     *        scelti: aula, docente, una data o un intervallo di date.
     * @post l'archivio non cambia. L'elenco mostra le prenotazioni che
     *       rispettano tutti i filtri, ordinate per data e ora, e segna quelle
     *       che fanno parte di una serie. Senza date mostra quelle di oggi, ma
     *       se è scelta un'aula o un docente mostra quelle da oggi in poi. Se
     *       nessuna corrisponde compare il messaggio "Nessuna prenotazione
     *       trovata".
     */

    @FXML
    public void filtra() {
        labelErroreFiltri.setText("");

        dataFiltroInizio.setBorder(null);
        dataFiltroFine.setBorder(null);

        LocalDate da = dataFiltroInizio.getValue();
        LocalDate a = dataFiltroFine.getValue();

        // sono io che chiamo il gestore quindi devo rispettare la sua precondizione
        // sulle date
        if (a != null && (da == null || a.isBefore(da))) {
            labelErroreFiltri.setText("Seleziona un intervallo di date valido.");
            dataFiltroFine.setBorder(new Border(new BorderStroke(Color.FIREBRICK, BorderStrokeStyle.SOLID,
                    CornerRadii.EMPTY, new BorderWidths(2))));
            return;
        }

        // posso passare anche null, il gestore sa gia' come comportarsi in base ai
        // filtri
        List<Prenotazione> risultati = gestore.cerca(comboFiltroAula.getValue(), comboFiltroDocente.getValue(), da, a);

        tabellaPrenotazioni.setItems(FXCollections.observableArrayList(risultati));
        tabellaPrenotazioni.getSelectionModel().clearSelection(); // non mantengo la selezione della ricerca precedente

        labelNumeroPrenotazioni
                .setText(risultati.isEmpty() ? "Nessuna prenotazione trovata" : risultati.size() + " prenotazioni");

        btnModifica.setDisable(true);
        btnCancella.setDisable(true);
        btnCancellaSerie.setDisable(true);
    }

    /**
     * @brief Pulsante "Nuova prenotazione". Apre il modulo vuoto e aspetta che
     *        venga chiuso.
     * @post se l'operatore ha confermato, la nuova prenotazione (o le
     *       occorrenze della serie) è nell'archivio e l'elenco è aggiornato; se
     *       ha annullato, non cambia niente.
     */
    @FXML
    public void nuova() {
        if (gestoreAule.elenco().isEmpty() || gestoreDocenti.elenco().isEmpty()) {
            new Alert(Alert.AlertType.INFORMATION, "Inserisci almeno un'aula e un docente.").showAndWait();
            return;
        }

        try {
            // il pom copia gli fxml nello stesso package delle classi compilate
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ModuloPrenotazione.fxml"));
            Parent root = loader.load(); // crea i componenti grafici e il controller
            ModuloPrenotazioneController controller = loader.getController(); // non faccio new perche' mi serve quello
                                                                              // collegato all'fxml

            // passo lo stesso gestore e le liste che servono per popolare il modulo
            controller.inizializza(gestore, gestoreAule.elenco(), gestoreDocenti.elenco());

            Stage finestra = new Stage();
            finestra.initOwner(tabellaPrenotazioni.getScene().getWindow()); // risalgo dalla tabella alla finestra
                                                                            // principale
            finestra.initModality(Modality.APPLICATION_MODAL); // ho scelto modale per non permettere all'utente di
                                                               // usare altre finestre senza chiudere questa
            finestra.setTitle("Nuova prenotazione");
            root.getStylesheets().add(getClass().getResource("stile.css").toExternalForm());
            finestra.setScene(new Scene(root));
            finestra.showAndWait(); // cosi' aggiorno la tabella solo quando chiudo questa finestra

            // il modulo salva in UserData le date solo se l'operazione e' andata a buon
            // fine
            if (root.getUserData() != null) {
                LocalDate[] date = (LocalDate[]) root.getUserData(); // cast perche' restituisce Object

                // cambio i filtri altrimenti se inserisco una prenotazione futura potrei non
                // vederla
                comboFiltroAula.setValue(null);
                comboFiltroDocente.setValue(null);
                dataFiltroInizio.setValue(date[0]);
                dataFiltroFine.setValue(date[1]);

                aggiornaTabella();
            }

        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Impossibile aprire il modulo: " + e.getMessage()).showAndWait();
        }
    }

    /**
     * @brief Pulsante "Modifica". Apre il modulo con la prenotazione
     *        selezionata e aspetta che venga chiuso.
     * @post se l'operatore ha confermato, l'elenco mostra la prenotazione con i
     *       nuovi dati; se ha annullato, o se nessuna prenotazione era
     *       selezionata, non cambia niente.
     */
    @FXML
    public void modifica() {
        Prenotazione p = tabellaPrenotazioni.getSelectionModel().getSelectedItem();

        if (p == null) {
            return;
        }

        // ricontrollo perche' dal momento della selezione a quello del click la
        // prenotazione potrebbe essere iniziata
        if (!p.isFutura(LocalDateTime.now())) {
            new Alert(Alert.AlertType.INFORMATION, "Si possono modificare soltanto prenotazioni future.").showAndWait();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ModuloPrenotazione.fxml"));
            Parent root = loader.load();
            ModuloPrenotazioneController controller = loader.getController();

            controller.inizializza(gestore, gestoreAule.elenco(), gestoreDocenti.elenco());
            controller.impostaPrenotazione(p); // uso lo stesso modulo di nuova ma gli passo la prenotazione da
                                               // modificare

            Stage finestra = new Stage();
            finestra.initOwner(tabellaPrenotazioni.getScene().getWindow());
            finestra.initModality(Modality.APPLICATION_MODAL);
            finestra.setTitle("Modifica prenotazione");
            root.getStylesheets().add(getClass().getResource("stile.css").toExternalForm());
            finestra.setScene(new Scene(root));
            finestra.showAndWait();

            if (root.getUserData() != null) {
                LocalDate[] date = (LocalDate[]) root.getUserData();

                // anche qui cambio i filtri perche' potrei aver cambiato la data della
                // prenotazione
                comboFiltroAula.setValue(null);
                comboFiltroDocente.setValue(null);
                dataFiltroInizio.setValue(date[0]);
                dataFiltroFine.setValue(date[1]);

                aggiornaTabella();
            }

        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Impossibile aprire il modulo: " + e.getMessage()).showAndWait();
        }
    }

    /**
     * @brief Pulsante "Cancella". Cancella la prenotazione selezionata dopo una
     *        conferma.
     * @post se l'operatore ha confermato, la prenotazione non è più
     *       nell'archivio né nell'elenco; le altre occorrenze della sua serie
     *       restano. Se ha annullato, o se nessuna prenotazione era selezionata,
     *       non cambia niente.
     */
    @FXML
    public void cancella() {
        Prenotazione p = tabellaPrenotazioni.getSelectionModel().getSelectedItem();

        if (p == null) {
            return;
        }

        Alert domanda = new Alert(Alert.AlertType.CONFIRMATION,
                "Cancellare la prenotazione " + p.getDenominazione() + "?", ButtonType.OK, ButtonType.CANCEL);

        // showAndWait restituisce un Optional, se vuoto considero l'operazione
        // annullata
        if (domanda.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            gestore.cancella(p); // cancello dall'archivio e non direttamente dalla tabella
            aggiornaTabella();
        }
    }

    /**
     * @brief Pulsante "Cancella serie". Cancella le occorrenze future della
     *        serie della prenotazione selezionata, dopo una conferma che dice
     *        quante sono.
     * @post se l'operatore ha confermato, le occorrenze future della serie non
     *       sono più nell'archivio né nell'elenco, mentre quelle passate o in
     *       corso restano. Se ha annullato, non cambia niente. Se la
     *       prenotazione non fa parte di una serie, o la serie non ha occorrenze
     *       future, compare un messaggio che lo dice e non cambia niente.
     */
    @FXML
    public void cancellaSerie() {
        Prenotazione p = tabellaPrenotazioni.getSelectionModel().getSelectedItem();

        if (p == null || !p.isOccorrenzaDiSerie()) {
            new Alert(Alert.AlertType.INFORMATION, "Seleziona una prenotazione ricorrente.").showAndWait();
            return;
        }

        // conto prima di cancellare per dire all'utente quante occorrenze sta per
        // eliminare
        int n = gestore.contaFutureDellaSerie(p);

        if (n == 0) {
            new Alert(Alert.AlertType.INFORMATION, "La serie non ha occorrenze future.").showAndWait();
            return;
        }

        Alert domanda = new Alert(Alert.AlertType.CONFIRMATION,
                "Cancellare le " + n + " occorrenze future della serie?", ButtonType.OK, ButtonType.CANCEL);

        if (domanda.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            gestore.cancellaFutureDellaSerie(p);
            aggiornaTabella();
        }
    }

    /**
     * @brief Ricarica l'elenco con i filtri attuali.
     */
    private void aggiornaTabella() {
        filtra();

        // svuoto anche la ricerca delle aule perche' dopo una modifica all'archivio
        // potrebbe non essere piu' attendibile
        tabellaAuleLibere.getItems().clear();
        labelEsitoRicerca.setText("");
    }
}