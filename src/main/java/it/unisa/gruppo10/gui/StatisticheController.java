/**
 * @file StatisticheController.java
 * @brief Controller della vista con le statistiche di occupazione delle aule.
 * @author Federico Di Prete (commenti Doxygen)
 * @author Francesco Gargiulo (implementazione)
 */
package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.OccupazioneAula;
import it.unisa.gruppo10.servizi.StatisticheOccupazione;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Locale;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.util.converter.LocalDateStringConverter;

/**
 * @brief Controller della vista con le statistiche di occupazione delle aule
 *        in una settimana.
 */
public class StatisticheController {
    @FXML
    private DatePicker dataSettimana;
    @FXML
    private Button btnMostraSettimana;
    @FXML
    private Label labelSettimana;
    @FXML
    private Label labelErrore;
    @FXML
    private TableView<OccupazioneAula> tabellaStatistiche;
    @FXML
    private TableColumn<OccupazioneAula, String> colCodice;
    @FXML
    private TableColumn<OccupazioneAula, String> colAula;
    @FXML
    private TableColumn<OccupazioneAula, String> colOrePrenotate;
    @FXML
    private TableColumn<OccupazioneAula, String> colOreDisponibili;
    @FXML
    private TableColumn<OccupazioneAula, String> colPercentuale;
    @FXML
    private Label labelEsito;
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu");

    private StatisticheOccupazione statistiche;

    /**
     * @brief Riceve il servizio delle statistiche e mostra la settimana corrente.
     * @param[in] statistiche il servizio delle statistiche.
     * @pre statistiche non è null.
     * @post la vista mostra l'occupazione delle aule nella settimana corrente.
     */
    public void inizializza(StatisticheOccupazione statistiche) {
        if (this.statistiche == null) {
            this.statistiche = statistiche;
            colCodice.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getAula().getCodice()));
            colAula.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getAula().getNome()));
            colOrePrenotate.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getOrePrenotate())));
            colOreDisponibili.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(StatisticheOccupazione.ORE_SETTIMANALI)));
            colPercentuale.setCellValueFactory(r -> new SimpleStringProperty(String.format(Locale.ITALIAN, "%.2f %%", r.getValue().getPercentuale())));
            for (TableColumn<OccupazioneAula, ?> c : tabellaStatistiche.getColumns()) c.setSortable(false);
            dataSettimana.setEditable(false);
            dataSettimana.setConverter(new LocalDateStringConverter(DATA, DATA));
            btnMostraSettimana.setOnAction(e -> {
                if (dataSettimana.getValue() == null) {
                    labelErrore.setText("Seleziona una data.");
                    dataSettimana.setBorder(new Border(new BorderStroke(Color.FIREBRICK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, new BorderWidths(2))));
                    return;
                }
                mostraSettimana(dataSettimana.getValue().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)));
            });
        }
        this.statistiche = statistiche;
        mostraSettimana(LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)));
    }

    /**
     * @brief Mostra l'occupazione delle aule nella settimana che inizia con il
     *        lunedì indicato.
     * @param[in] lunedi il lunedì della settimana.
     * @pre lunedi non è null ed è un lunedì.
     * @post l'archivio non cambia. Per ogni aula si vedono le ore prenotate e la
     *       percentuale sulle 50 ore disponibili della settimana, dalla più alta
     *       alla più bassa; un'aula senza prenotazioni ha 0%. Se non ci sono
     *       aule compare il messaggio "Nessuna aula presente".
     */
    public void mostraSettimana(LocalDate lunedi) {
        labelErrore.setText("");
        dataSettimana.setBorder(null);
        dataSettimana.setValue(lunedi);
        labelSettimana.setText(lunedi.format(DATA) + " - " + lunedi.plusDays(4).format(DATA));
        List<OccupazioneAula> risultati = statistiche.occupazioneSettimana(lunedi);
        tabellaStatistiche.setItems(FXCollections.observableArrayList(risultati));
        labelEsito.setText(risultati.isEmpty() ? "Nessuna aula presente" : risultati.size() + " aule");
    }
}
