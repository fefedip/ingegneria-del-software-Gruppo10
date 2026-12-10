/**
 * @file CalendarioController.java
 * @brief Controller della vista calendario settimanale dell'interfaccia grafica.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione): Luca Fruncillo
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.FasciaOraria;
import it.unisa.gruppo10.modello.Prenotazione;
import it.unisa.gruppo10.modello.TipoAttivita;
import it.unisa.gruppo10.servizi.GestoreAule;
import it.unisa.gruppo10.servizi.GestoreDocenti;
import it.unisa.gruppo10.servizi.GestorePrenotazioni;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.util.StringConverter;

/**
 * @brief Controller della vista calendario settimanale di un'aula o di un
 *        docente.
 */
public class CalendarioController {
    @FXML
    private ToggleGroup gruppoVista;
    @FXML
    private RadioButton radioAula;
    @FXML
    private ComboBox<Aula> comboAula; //menu a tendina aule
    @FXML
    private RadioButton radioDocente; 
    @FXML
    private ComboBox<Docente> comboDocente; //menu a tendina docenti
    @FXML
    private Button btnPrecedente;
    @FXML
    private Label labelSettimana;
    @FXML
    private Button btnSuccessiva;
    @FXML
    private ScrollPane scrollCalendario;
    @FXML
    private GridPane grigliaCalendario;
    @FXML
    private Label labelLunedi;
    @FXML
    private Label labelMartedi;
    @FXML
    private Label labelMercoledi;
    @FXML
    private Label labelGiovedi;
    @FXML
    private Label labelVenerdi;
    @FXML
    private Label labelSelezione;
    @FXML
    private Button btnDettagli;
    @FXML
    private Button btnCancella;
    @FXML
    private Button btnCancellaSerie;

    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu");
    private static final DateTimeFormatter ORA = DateTimeFormatter.ofPattern("HH:mm");

    private LocalDate settimana; //memorizza il lunedì della settimana che stiamo visualizzando
    private Prenotazione selezionata; //memorizza la prenotazione che l'utente ha selezionato cliccando su un blocco del calendario

    private final List<Button> blocchi = new ArrayList<>(); //lista blocchi delle prenotazioni inserite
    private final Color[] colori = {Color.LIGHTBLUE, Color.LIGHTPINK, Color.LIGHTGREEN, Color.KHAKI, Color.PLUM, Color.LIGHTGRAY}; //array colori per tipi di attività

    private GestorePrenotazioni gestore; //gestisce operazioni sulle prenotazioni
    private GestoreAule gestoreAule; //mi da l'elenco delle aule
    private GestoreDocenti gestoreDocenti; // elendo dei docenti

    /**
     * @brief Riceve i servizi e prepara la scelta dell'aula o del docente.
     *
     *        Riempie gli elenchi delle aule e dei docenti. Quando l'operatore ne
     *        sceglie uno mostra la settimana corrente.
     *
     * @param[in] gestore il servizio delle prenotazioni.
     * @param[in] gestoreAule il servizio delle aule, per scegliere l'aula.
     * @param[in] gestoreDocenti il servizio dei docenti, per scegliere il docente.
     * @pre i parametri non sono null.
     * @post gli elenchi mostrano le aule e i docenti; la griglia è vuota finché
     *       l'operatore non sceglie.
     */
    public void inizializza(GestorePrenotazioni gestore, GestoreAule gestoreAule, GestoreDocenti gestoreDocenti) {
        //faccio questo controllo perché alcune operazioni di configurazione devono essere eseguite solamente la prima volta che viene inizializzata la schermata.
        if (this.gestore == null) { 
            comboAula.setConverter(new StringConverter<Aula>() {
                @Override
                public String toString(Aula valore) {
                    return valore == null ? "" : valore.getCodice() + " - " + valore.getNome();
                }
                @Override
                public Aula fromString(String testo) {
                    return null; //sempre null perchè combobox è non modificabile
                }
            });

            comboDocente.setConverter(new StringConverter<Docente>() {
                @Override
                public String toString(Docente valore) {
                    return valore == null ? "" : valore.getNome() + " " + valore.getCognome() + " (" + valore.getEmail() + ")";
                }
                @Override
                public Docente fromString(String testo) {
                    return null;
                }
            });

            //disattiva menu a tendina se il bottone dell'aula non è selezionato
            comboAula.disableProperty().bind(
                radioAula.selectedProperty().not()
            );

            comboDocente.disableProperty().bind(
                radioDocente.selectedProperty().not()
            );
            
            settimana = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

            //trova il flowpane e associa a ciasciuna delle sue label il colore del relativo tipoattivita
            for (Node nodo : ((VBox) scrollCalendario.getParent()).getChildren()) {

                if (nodo instanceof FlowPane) {

                    for (Node voce : ((FlowPane) nodo).getChildren()) {
                        if (voce instanceof Label) {

                            Label label = (Label) voce;
                            TipoAttivita tipo = TipoAttivita.valueOf(label.getText().toUpperCase(Locale.ITALIAN));
                            label.setBackground(new Background(new BackgroundFill(colori[tipo.ordinal()], CornerRadii.EMPTY, Insets.EMPTY)));
                            label.setPadding(new Insets(4));

                        }
                    }
                }
            }

            //quando cambia il valore selezionato nella combobox ricostruisce il calendario
            comboAula.valueProperty().addListener(
                (obs, prima, scelta) -> mostraSettimana(settimana)
            );
            comboDocente.valueProperty().addListener(
                (obs, prima, scelta) -> mostraSettimana(settimana)
            );
            gruppoVista.selectedToggleProperty().addListener(
                (obs, prima, scelta) -> mostraSettimana(settimana)
            );

        }

        this.gestore = gestore;
        this.gestoreAule = gestoreAule;
        this.gestoreDocenti = gestoreDocenti;

        settimana = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

        comboAula.setValue(null);
        comboDocente.setValue(null);

        //assegna l'elenco delle aule al combobox
        comboAula.setItems(
            FXCollections.observableArrayList(gestoreAule.elenco())
        );
        comboDocente.setItems(
            FXCollections.observableArrayList(gestoreDocenti.elenco())
        );

        radioAula.setSelected(true);
        mostraSettimana(settimana);
    }

    /**
     * @brief Mostra la settimana che inizia con il lunedì indicato: un blocco
     *        colorato per tipo di attività per ogni prenotazione, lun-ven
     *        8:30-18:30.
     * @param[in] lunedi il lunedì della settimana da mostrare.
     * @pre lunedi non è null ed è un lunedì.
     * @post la griglia mostra le prenotazioni di quella settimana; è vuota se
     *       non ce ne sono o se non è ancora stato scelto né un'aula né un docente.
     */
    public void mostraSettimana(LocalDate lunedi) {
        this.settimana = lunedi;
        
        //aggiorna etichetta centrale della schermata
        labelSettimana.setText(
            lunedi.format(DATA) + " - " + lunedi.plusDays(4).format(DATA)
        );

        Label[] intestazioni = {labelLunedi, labelMartedi, labelMercoledi, labelGiovedi, labelVenerdi};

        String[] giorni = {"Lunedì", "Martedì", "Mercoledì", "Giovedì", "Venerdì"};

        //aggiorno le intestazioni dei giorni della settimana con nome e data corrispondente
        for (int i = 0; i < intestazioni.length; i++) {
            intestazioni[i].setText(
                giorni[i] + " " + lunedi.plusDays(i).format(DATA)
            );
        }


        grigliaCalendario.getChildren().removeAll(blocchi);
        blocchi.clear();

        selezionata = null; //null perchè quando cambio settimana non si deve salvare il riferimento
        labelSelezione.setText("Seleziona una prenotazione per vedere i dettagli.");
        btnDettagli.setDisable(true);
        btnCancella.setDisable(true);
        btnCancellaSerie.setDisable(true);

        //se è selezionato il bottone dell'aula recuperiamo aula scelta
        Aula aula = radioAula.isSelected() ? comboAula.getValue() : null;
        Docente docente = radioDocente.isSelected() ? comboDocente.getValue() : null;

        //non possiamo cercare prenotazioni se non utilizziamo un criterio di ricerca
        if (aula == null && docente == null) return;

        List<Prenotazione> prenotazioni = gestore.cerca(aula, docente, lunedi, lunedi.plusDays(4));
        for (Prenotazione p : prenotazioni) {
            FasciaOraria f = p.getFascia();

            int colonna = f.getData().getDayOfWeek().getValue(); //restituisce il numero della colonna dove inserire la prenotazione

            //f.getOraInizio().getHour() restituisce l'ora di inizio della prenotazione. 
            //FasciaOraria.INIZIO_GIORNATA.getHour() restituisce l'ora di inizio della giornata lavorativa.
            //+1 perchè la prima riga è occupata dall'intestazione dei giorni
            int riga = f.getOraInizio().getHour() - FasciaOraria.INIZIO_GIORNATA.getHour() + 1;

            Button blocco = new Button(
                p.getDenominazione() + "\n" + 
                p.getTipo().name() + " | " + 
                p.getAula().getCodice() + "\n" + 
                f.getOraInizio().format(ORA) + " - " + f.getOraFine().format(ORA)
            );
            
            blocco.setWrapText(true);
            blocco.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
            blocco.setMinSize(0, 0);

            //assegna il colore al blocco nel calendario in abse al tipo di attività
            blocco.setBackground(
                new Background(
                    new BackgroundFill(
                        colori[p.getTipo().ordinal()], 
                        CornerRadii.EMPTY, 
                        Insets.EMPTY
                    )
                )
             );

            blocco.setOnAction(e -> {
                selezionata = p; //memorizza prenotazione

                labelSelezione.setText(
                    p.getDenominazione() + " - " + f.getData().format(DATA)
                );

                btnDettagli.setDisable(false);
                btnCancella.setDisable(false);

                btnCancellaSerie.setDisable(
                    !p.isOccorrenzaDiSerie()
                );
            });

            blocco.setTooltip(
                new Tooltip(
                    p.getDenominazione() + " - " + 
                    p.getDocente().getNome() + " " 
                    + p.getDocente().getCognome())
                );

            grigliaCalendario.add(
                blocco, 
                colonna, 
                riga, 
                1, 
                f.getDurataOre()
            );

            blocchi.add(blocco);
        }
    }

    /**
     * @brief Pulsante "Settimana precedente" per passare alla settimana precedente.
     * @post Viene mostrata la settimana precedente
     */
    @FXML
    public void settimanaPrecedente() {
        mostraSettimana(settimana.minusWeeks(1));
    }

    /**
     * @brief Pulsante "Settimana successiva" per passare alla settimana successiva.
     * @post Viene mostrata la settimana successiva
     */
    @FXML
    public void settimanaSuccessiva() {
        mostraSettimana(settimana.plusWeeks(1));
    }

    /**
     * @brief Mostra i dettagli della prenotazione selezionata.
     * @post l'archivio non cambia
     */
    @FXML
    public void mostraDettagli() {
        if (selezionata == null) return;

        Prenotazione p = selezionata;
        FasciaOraria f = p.getFascia();

        String testo = 
        p.getDenominazione() + "\n" + 
        p.getTipo().name() + "\nAula: " + 
        p.getAula().getCodice() + " - " + 
        p.getAula().getNome() + "\nDocente: " + 
        p.getDocente().getNome() + " " + 
        p.getDocente().getCognome() + "\nData: " + 
        f.getData().format(DATA) + "\nOrario: " + 
        f.getOraInizio().format(ORA) + " - " + f.getOraFine().format(ORA) + "\n" + 
        (p.isOccorrenzaDiSerie() ? "Occorrenza di serie" : "Prenotazione singola");
        
        new Alert(Alert.AlertType.INFORMATION, testo).showAndWait();
    }

    /**
     * @brief Pulsante "Cancella". Cancella la prenotazione selezionata dopo una
     *        conferma.
     * @post se l'operatore ha confermato, la prenotazione non è più
     *       nell'archivio né nella griglia; le altre occorrenze della sua serie
     *       restano. Se ha annullato, non cambia niente.
     */
    @FXML
    public void cancella() {
        Prenotazione p = selezionata;

        if (p == null) return;
        
        Alert domanda = new Alert(Alert.AlertType.CONFIRMATION, "Cancellare la prenotazione " + p.getDenominazione() + "?", ButtonType.OK, ButtonType.CANCEL);
        if (domanda.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            gestore.cancella(p);
            mostraSettimana(settimana);
        }
    }

    /**
     * @brief Pulsante "Cancella serie". Cancella le occorrenze future della
     *        serie della prenotazione selezionata, dopo una conferma che stampa
     *        anche quante sono prima di confermare.
     * @post se l'operatore ha confermato, le occorrenze future della serie
     *       non sono più nell'archivio né nella griglia mentre quelle passate o in
     *       corso
     *       restano. Se ha annullato, non cambia niente. Se la prenotazione non fa
     *       parte di una serie, o la serie non ha occorrenze future, compare un
     *       messaggio che lo dice e non cambia niente.
     */
    @FXML
    public void cancellaSerie() {
        Prenotazione p = selezionata;

        //controlla se è una serie
        if (p == null || !p.isOccorrenzaDiSerie()) {
            new Alert(Alert.AlertType.INFORMATION, "Seleziona una prenotazione ricorrente.").showAndWait();
            return;
        }

        int n = gestore.contaFutureDellaSerie(p);

        if (n == 0) {
            new Alert(Alert.AlertType.INFORMATION, "La serie non ha occorrenze future.").showAndWait();
            return;
        }

        Alert domanda = new Alert(Alert.AlertType.CONFIRMATION, "Cancellare le " + n + " occorrenze future della serie?", ButtonType.OK, ButtonType.CANCEL);
        if (domanda.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            gestore.cancellaFutureDellaSerie(p);
            mostraSettimana(settimana);
        }
    }
}
