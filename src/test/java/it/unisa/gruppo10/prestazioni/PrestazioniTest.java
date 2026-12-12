package it.unisa.gruppo10.prestazioni;

import static org.junit.jupiter.api.Assertions.assertEquals;

import it.unisa.gruppo10.servizi.GestorePrenotazioni;
import it.unisa.gruppo10.servizi.ControlloDisponibilita;
import it.unisa.gruppo10.servizi.AnteprimaSerie;
import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.FasciaOraria;
import it.unisa.gruppo10.modello.SerieRicorrente;
import it.unisa.gruppo10.modello.TipoAttivita;
import java.time.Clock;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * @brief Test temporizzati dei requisiti di prestazione NF1 e NF2 dell'SRS.
 *
 *        I test girano sull'archivio di riferimento definito nella sezione 3
 *        dell'SRS:
 *        8 aule, 12 docenti e 40 prenotazioni. I test di prestazione hanno un
 *        timeout
 *        di 1 secondo. Il tempo del setUp() non viene contato.
 *
 * @author Federico Di Prete
 */
public class PrestazioniTest {

    private Archivio archivio;
    private GestorePrenotazioni gestore;
    private Aula[] aule = new Aula[8];
    private Docente[] docenti = new Docente[12];

    /**
     * @brief Crea l'archivio di riferimento: 8 aule, 12 docenti, 40 prenotazioni.
     *
     *        Le 40 prenotazioni vanno da lunedì 11/01/2027 a venerdì 15/01/2027,
     *        8 al giorno, tutte dalle 8:30 alle 10:30. Non ci sono conflitti perché
     *        nello stesso giorno le aule e i docenti sono tutti diversi.
     */
    @BeforeEach
    public void setUp() throws Exception {
        // orologio fisso cosi' le prenotazioni del test sono sempre future
        Instant istanteFisso = LocalDateTime.of(2026, 12, 10, 10, 30).atZone(ZoneId.systemDefault()).toInstant();
        Clock orologioFisso = Clock.fixed(istanteFisso, ZoneId.systemDefault());

        archivio = new Archivio();
        gestore = new GestorePrenotazioni(archivio, new ControlloDisponibilita(archivio), orologioFisso);

        // creo le 8 aule
        for (int i = 0; i < 8; i++) {
            aule[i] = new Aula("A" + (i + 1), "Aula " + (i + 1), "Edificio F", 1, 50);
            archivio.aggiungiAula(aule[i]);
        }

        // creo i 12 docenti
        for (int i = 0; i < 12; i++) {
            docenti[i] = new Docente("docente" + (i + 1) + "@unisa.it", "Nome" + (i + 1), "Cognome" + (i + 1));
            archivio.aggiungiDocente(docenti[i]);
        }

        // con i / 8 cambio giorno ogni 8 prenotazioni, con il modulo distribuisco aule
        // e docenti
        LocalDate lunedi = LocalDate.of(2027, 1, 11);

        for (int i = 0; i < 40; i++) {
            FasciaOraria fascia = new FasciaOraria(lunedi.plusDays(i / 8), LocalTime.of(8, 30), LocalTime.of(10, 30));
            gestore.inserisciSingola(aule[i % 8], docenti[i % 12], TipoAttivita.LEZIONE, "Corso " + (i + 1), fascia);
        }
    }

    /**
     * @brief Controlla che l'archivio di riferimento sia quello dichiarato
     *        nell'SRS.
     */
    @Test
    public void testArchivioDiRiferimento() {
        assertEquals(8, archivio.getAule().size());
        assertEquals(12, archivio.getDocenti().size());
        assertEquals(40, archivio.getPrenotazioni().size());
    }

    /**
     * @brief NF1: la ricerca delle aule libere finisce entro 1 secondo.
     *
     *        Mercoledì 13/01/2027 dalle 14:30 alle 16:30 non c'è nessuna
     *        prenotazione,
     *        quindi tutte le 8 aule devono risultare libere.
     */
    @Test
    @Timeout(value = 1, unit = TimeUnit.SECONDS)
    public void testNF1RicercaAuleLibereEntroUnSecondo() throws Exception {
        FasciaOraria fascia = new FasciaOraria(LocalDate.of(2027, 1, 13), LocalTime.of(14, 30), LocalTime.of(16, 30));

        List<Aula> libere = gestore.cercaAuleLibere(fascia, 0); // 0 perche' non filtro per capienza

        assertEquals(8, libere.size());
    }

    /**
     * @brief NF2: una serie di 12 mesi su 3 giorni settimanali (circa 150
     *        occorrenze), con il controllo dei conflitti, si prepara entro 1
     *        secondo.
     *
     *        Serie lunedì, mercoledì e venerdì dall'11/01/2027 all'11/01/2028: 157
     *        date.
     *        L'aula A1 è già occupata nella fascia scelta l'11, il 13 e il 15
     *        gennaio,
     *        quindi le occorrenze libere sono 154.
     */
    @Test
    @Timeout(value = 1, unit = TimeUnit.SECONDS)
    public void testNF2PreparazioneSerieEntroUnSecondo() throws Exception {
        Set<DayOfWeek> giorni = new HashSet<>();
        giorni.add(DayOfWeek.MONDAY);
        giorni.add(DayOfWeek.WEDNESDAY);
        giorni.add(DayOfWeek.FRIDAY);

        LocalDate inizio = LocalDate.of(2027, 1, 11);
        SerieRicorrente serie = new SerieRicorrente(inizio, inizio.plusMonths(12), giorni);

        // preparo la serie controllando i conflitti, non devo ancora inserirla
        AnteprimaSerie anteprima = gestore.preparaSerie(aule[0], docenti[0], TipoAttivita.LEZIONE, "Serie annuale",
                LocalTime.of(8, 30), LocalTime.of(10, 30), serie);

        assertEquals(157, serie.generaDate().size());
        assertEquals(154, anteprima.getNumeroOccorrenze());
    }

}