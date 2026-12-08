/**
 * @file StatisticheOccupazioneTest.java
 * @brief Test JUnit della classe StatisticheOccupazione.
 * @author Federico Di Prete
 */

package it.unisa.gruppo10.servizi;

import static org.junit.jupiter.api.Assertions.*;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.FasciaOraria;
import it.unisa.gruppo10.modello.Prenotazione;
import it.unisa.gruppo10.modello.SerieRicorrente;
import it.unisa.gruppo10.modello.TipoAttivita;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StatisticheOccupazioneTest {

    private static final LocalDate LUNEDI = LocalDate.of(2027, 1, 4);
    private static final LocalDate VENERDI = LUNEDI.plusDays(4);

    private Archivio archivio;
    private StatisticheOccupazione statistiche;
    private Aula f3;
    private Aula p1;
    private Aula p2;
    private Docente rossi;
    private Docente bianchi;

    @BeforeEach
    public void setUp() throws Exception {

        archivio = new Archivio();
        statistiche = new StatisticheOccupazione(archivio);

        f3 = new Aula("F3", "Aula F3", "Edificio F", 1, 100);
        p1 = new Aula("P1", "Aula P1", "Edificio P", 0, 200);
        p2 = new Aula("P2", "Aula P2", "Edificio P", 0, 150);

        rossi = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        bianchi = new Docente("anna.bianchi@unisa.it", "Anna", "Bianchi");

        archivio.aggiungiDocente(rossi);
        archivio.aggiungiDocente(bianchi);
    }

    /**
     * @brief Aggiunge all'archivio le aule ricevute.
     * @param aule le aule da aggiungere.
     */
    private void aggiungiAule(Aula... aule) throws Exception {

        for (Aula a : aule) {
            archivio.aggiungiAula(a);
        }
    }

    /**
     * @brief Inserisce una prenotazione singola nell'archivio.
     * @param aula      l'aula della prenotazione.
     * @param docente   il docente della prenotazione.
     * @param data      la data della prenotazione.
     * @param oraInizio l'ora di inizio.
     * @param oraFine   l'ora di fine.
     */
    private void prenota(Aula aula, Docente docente, LocalDate data, int oraInizio, int oraFine) throws Exception {

        FasciaOraria fascia = new FasciaOraria(data, LocalTime.of(oraInizio, 30), LocalTime.of(oraFine, 30));

        Prenotazione p = new Prenotazione(aula, docente, TipoAttivita.LEZIONE, "Corso", fascia, null);

        archivio.aggiungiPrenotazione(p);
    }

    /**
     * @brief Cerca l'occupazione relativa a una determinata aula.
     * @param aula      l'aula da cercare.
     * @param risultato la lista delle occupazioni.
     * @return l'occupazione dell'aula oppure null se assente.
     */
    private OccupazioneAula cercaOccupazione(Aula aula, List<OccupazioneAula> risultato) {

        for (OccupazioneAula o : risultato) {
            if (o.getAula().equals(aula)) {
                return o;
            }
        }

        return null;
    }

    // ==================== ARCHIVIO SENZA PRENOTAZIONI ====================

    @Test
    public void nessunaAula_listaVuota() {

        List<OccupazioneAula> risultato = statistiche.occupazioneSettimana(LUNEDI);

        assertNotNull(risultato);
        assertTrue(risultato.isEmpty());
    }

    @Test
    public void auleSenzaPrenotazioni_tutteAZero() throws Exception {

        aggiungiAule(f3, p1, p2);

        List<OccupazioneAula> risultato = statistiche.occupazioneSettimana(LUNEDI);

        assertEquals(3, risultato.size());
        assertNotNull(cercaOccupazione(f3, risultato));
        assertNotNull(cercaOccupazione(p1, risultato));
        assertNotNull(cercaOccupazione(p2, risultato));

        for (OccupazioneAula o : risultato) {
            assertEquals(0.0, o.getPercentuale());
        }
    }

    // ==================== CALCOLO DELLE ORE ====================

    @Test
    public void unaPrenotazioneDiUnOra_occupazioneMinima() throws Exception {

        aggiungiAule(f3);
        prenota(f3, rossi, LUNEDI, 8, 9);

        List<OccupazioneAula> risultato = statistiche.occupazioneSettimana(LUNEDI);

        assertEquals(1, risultato.size());
        assertEquals(2.0, risultato.get(0).getPercentuale());
    }

    @Test
    public void piuPrenotazioniStessaAula_oreSommate() throws Exception {

        aggiungiAule(f3);

        prenota(f3, rossi, LUNEDI, 9, 11);
        prenota(f3, bianchi, LUNEDI, 14, 17);
        prenota(f3, rossi, VENERDI, 8, 13);

        List<OccupazioneAula> risultato = statistiche.occupazioneSettimana(LUNEDI);

        assertEquals(1, risultato.size());
        assertEquals(20.0, risultato.get(0).getPercentuale());
    }

    @Test
    public void settimanaPiena_centoPerCento() throws Exception {

        aggiungiAule(f3);

        for (int giorno = 0; giorno < 5; giorno++) {
            prenota(f3, rossi, LUNEDI.plusDays(giorno), 8, 18);
        }

        List<OccupazioneAula> risultato = statistiche.occupazioneSettimana(LUNEDI);

        assertEquals(1, risultato.size());
        assertEquals(100.0, risultato.get(0).getPercentuale());
    }

    @Test
    public void prenotazioniDiAuleDiverse_nonSiMescolano() throws Exception {

        aggiungiAule(f3, p1, p2);

        prenota(f3, rossi, LUNEDI, 9, 11);
        prenota(p1, bianchi, LUNEDI, 9, 13);

        List<OccupazioneAula> risultato = statistiche.occupazioneSettimana(LUNEDI);

        OccupazioneAula occF3 = cercaOccupazione(f3, risultato);
        OccupazioneAula occP1 = cercaOccupazione(p1, risultato);
        OccupazioneAula occP2 = cercaOccupazione(p2, risultato);

        assertEquals(3, risultato.size());

        assertNotNull(occF3);
        assertNotNull(occP1);
        assertNotNull(occP2);

        assertEquals(4.0, occF3.getPercentuale());
        assertEquals(8.0, occP1.getPercentuale());
        assertEquals(0.0, occP2.getPercentuale());
    }

    // ==================== CONFINI DELLA SETTIMANA ====================

    @Test
    public void settimaneDiverse_contaSoloLePrenotazioniRichieste() throws Exception {

        aggiungiAule(f3);

        prenota(f3, rossi, LUNEDI.minusDays(3), 9, 11);
        prenota(f3, rossi, LUNEDI.plusDays(7), 9, 14);

        List<OccupazioneAula> risultato = statistiche.occupazioneSettimana(LUNEDI);
        List<OccupazioneAula> risultatoSuccessivo = statistiche.occupazioneSettimana(LUNEDI.plusDays(7));

        assertEquals(1, risultato.size());
        assertEquals(1, risultatoSuccessivo.size());

        assertEquals(0.0, risultato.get(0).getPercentuale());
        assertEquals(10.0, risultatoSuccessivo.get(0).getPercentuale());
    }

    // ==================== SERIE RICORRENTI ====================

    @Test
    public void occorrenzeDiSerie_contateComeLeAltre() throws Exception {

        aggiungiAule(f3);

        SerieRicorrente serie = new SerieRicorrente(LUNEDI, LUNEDI.plusDays(14),
                new HashSet<>(Arrays.asList(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY)));

        for (LocalDate data : serie.generaDate()) {

            FasciaOraria fascia = new FasciaOraria(data, LocalTime.of(9, 30), LocalTime.of(11, 30));

            Prenotazione p = new Prenotazione(f3, rossi, TipoAttivita.LEZIONE, "Ingegneria del Software", fascia,
                    serie);

            archivio.aggiungiPrenotazione(p);
        }

        List<OccupazioneAula> risultato = statistiche.occupazioneSettimana(LUNEDI);

        assertEquals(1, risultato.size());
        assertEquals(8.0, risultato.get(0).getPercentuale());
    }

    // ==================== ARCHIVIO INVARIATO ====================

    @Test
    public void archivioNonCambia() throws Exception {

        aggiungiAule(f3, p1);
        prenota(f3, rossi, LUNEDI, 9, 11);

        List<Aula> aulePrima = new ArrayList<>(archivio.getAule());
        List<Docente> docentiPrima = new ArrayList<>(archivio.getDocenti());
        List<Prenotazione> prenotazioniPrima = new ArrayList<>(archivio.getPrenotazioni());

        statistiche.occupazioneSettimana(LUNEDI);

        assertEquals(aulePrima, archivio.getAule());
        assertEquals(docentiPrima, archivio.getDocenti());
        assertEquals(prenotazioniPrima, archivio.getPrenotazioni());
    }
}