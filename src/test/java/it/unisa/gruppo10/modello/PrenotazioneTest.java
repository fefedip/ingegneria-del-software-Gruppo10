/**
 * @file PrenotazioneTest.java
 * @brief Test JUnit della classe Prenotazione.
 * @author Federico Di Prete
 */

package it.unisa.gruppo10.modello;

import static org.junit.jupiter.api.Assertions.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PrenotazioneTest {

    private static final LocalDate LUNEDI = LocalDate.of(2027, 1, 4);
    private static final LocalTime ORE_9_30 = LocalTime.of(9, 30);
    private static final LocalTime ORE_11_30 = LocalTime.of(11, 30);
    private static final String DENOMINAZIONE = "Ingegneria del Software";

    private Aula aula;
    private Aula altraAula;
    private Docente docente;
    private Docente altroDocente;
    private FasciaOraria fascia;
    private FasciaOraria altraFascia;

    @BeforeEach
    public void setUp() throws DatiNonValidiException {
        aula = new Aula("F3", "Aula F3", "Edificio F", 1, 100);
        altraAula = new Aula("P1", "Aula P1", "Edificio P", 0, 200);
        docente = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        altroDocente = new Docente("anna.bianchi@unisa.it", "Anna", "Bianchi");
        fascia = new FasciaOraria(LUNEDI, ORE_9_30, ORE_11_30);
        altraFascia = new FasciaOraria(LUNEDI.plusDays(1), LocalTime.of(14, 30), LocalTime.of(16, 30));
    }

    private static Set<DayOfWeek> giorni(DayOfWeek... g) {
        return new HashSet<>(Arrays.asList(g));
    }

    private Prenotazione singola() throws DatiNonValidiException {
        return new Prenotazione(aula, docente, TipoAttivita.LEZIONE, DENOMINAZIONE, fascia, null);
    }

    private static String stringaLunga(int n) {
        String s = "";

        for (int i = 0; i < n; i++) {
            s += "a";
        }

        return s;
    }

    private void assertErroreCostruttore(String campoAtteso, Aula aula, Docente docente, TipoAttivita tipo,
            String denominazione, FasciaOraria fascia) {
        DatiNonValidiException e = assertThrows(DatiNonValidiException.class,
                () -> new Prenotazione(aula, docente, tipo, denominazione, fascia, null));
        assertEquals(campoAtteso, e.getCampo());
    }

    private void assertDatiOriginali(Prenotazione p) {
        assertSame(aula, p.getAula());
        assertSame(docente, p.getDocente());
        assertEquals(TipoAttivita.LEZIONE, p.getTipo());
        assertEquals(DENOMINAZIONE, p.getDenominazione());
        assertSame(fascia, p.getFascia());
        assertNull(p.getSerie());
    }

    // ==================== CASI VALIDI ====================

    @Test
    public void costruttore_singolaValida_impostaICampi() throws DatiNonValidiException {
        Prenotazione p = singola();

        assertDatiOriginali(p);
        assertFalse(p.isOccorrenzaDiSerie());
    }

    @Test
    public void costruttore_occorrenzaDiSerie_conosceLaSerie() throws DatiNonValidiException {
        SerieRicorrente serie = new SerieRicorrente(LUNEDI, LUNEDI.plusDays(14), giorni(DayOfWeek.MONDAY));
        Prenotazione p = new Prenotazione(aula, docente, TipoAttivita.LEZIONE, DENOMINAZIONE, fascia, serie);

        assertSame(serie, p.getSerie());
        assertTrue(p.isOccorrenzaDiSerie());
    }

    // ==================== VALORI NULL ====================

    @Test
    public void costruttore_aulaNull_errore() {
        assertErroreCostruttore("aula", null, docente, TipoAttivita.LEZIONE, DENOMINAZIONE, fascia);
    }

    @Test
    public void costruttore_docenteNull_errore() {
        assertErroreCostruttore("docente", aula, null, TipoAttivita.LEZIONE, DENOMINAZIONE, fascia);
    }

    @Test
    public void costruttore_tipoNull_errore() {
        assertErroreCostruttore("tipo", aula, docente, null, DENOMINAZIONE, fascia);
    }

    @Test
    public void costruttore_fasciaNull_errore() {
        assertErroreCostruttore("fascia", aula, docente, TipoAttivita.LEZIONE, DENOMINAZIONE, null);
    }

    @Test
    public void costruttore_denominazioneNull_errore() {
        assertErroreCostruttore("denominazione", aula, docente, TipoAttivita.LEZIONE, null, fascia);
    }

    // ==================== DENOMINAZIONE ====================

    @Test
    public void costruttore_denominazioneVuota_errore() {
        assertErroreCostruttore("denominazione", aula, docente, TipoAttivita.LEZIONE, "", fascia);
    }

    @Test
    public void costruttore_denominazioneSoloSpazi_errore() {
        assertErroreCostruttore("denominazione", aula, docente, TipoAttivita.LEZIONE, "   ", fascia);
    }

    @Test
    public void costruttore_denominazioneUnCarattere_valida() throws DatiNonValidiException {
        Prenotazione p = new Prenotazione(aula, docente, TipoAttivita.ESAME, "X", fascia, null);

        assertEquals("X", p.getDenominazione());
    }

    @Test
    public void costruttore_denominazioneLunghezzaMassima_valida() throws DatiNonValidiException {
        String limite = stringaLunga(Prenotazione.DENOMINAZIONE_MAX_LUNGHEZZA);
        Prenotazione p = new Prenotazione(aula, docente, TipoAttivita.SEMINARIO, limite, fascia, null);

        assertEquals(limite, p.getDenominazione());
    }

    @Test
    public void costruttore_denominazioneUnCarattereOltreMassimo_errore() {
        String oltre = stringaLunga(Prenotazione.DENOMINAZIONE_MAX_LUNGHEZZA + 1);

        assertErroreCostruttore("denominazione", aula, docente, TipoAttivita.SEMINARIO, oltre, fascia);
    }

    // ==================== MODIFICA ====================

    @Test
    public void modifica_datiValidi_aggiornaTuttiICampi() throws DatiNonValidiException {
        Prenotazione p = singola();

        p.modifica(altraAula, altroDocente, TipoAttivita.ESAME, "Analisi 1", altraFascia);

        assertSame(altraAula, p.getAula());
        assertSame(altroDocente, p.getDocente());
        assertEquals(TipoAttivita.ESAME, p.getTipo());
        assertEquals("Analisi 1", p.getDenominazione());
        assertSame(altraFascia, p.getFascia());
        assertNull(p.getSerie());
    }

    @Test
    public void modifica_occorrenza_restaNellaSuaSerie() throws DatiNonValidiException {
        SerieRicorrente serie = new SerieRicorrente(LUNEDI, LUNEDI.plusDays(14), giorni(DayOfWeek.MONDAY));
        Prenotazione p = new Prenotazione(aula, docente, TipoAttivita.LEZIONE, DENOMINAZIONE, fascia, serie);

        p.modifica(altraAula, docente, TipoAttivita.LEZIONE, DENOMINAZIONE, altraFascia);

        assertSame(serie, p.getSerie());
        assertTrue(p.isOccorrenzaDiSerie());
    }

    @Test
    public void modifica_denominazioneNonValida_prenotazioneInvariata() throws DatiNonValidiException {
        Prenotazione p = singola();

        DatiNonValidiException e = assertThrows(DatiNonValidiException.class,
                () -> p.modifica(altraAula, altroDocente, TipoAttivita.ESAME, "", altraFascia));

        assertEquals("denominazione", e.getCampo());
        assertDatiOriginali(p);
    }

    // ==================== PRENOTAZIONE FUTURA ====================

    @Test
    public void isFutura_primaDellInizio_true() throws DatiNonValidiException {
        LocalDateTime unMinutoPrima = LocalDateTime.of(LUNEDI, ORE_9_30).minusMinutes(1);

        assertTrue(singola().isFutura(unMinutoPrima));
    }

    @Test
    public void isFutura_esattamenteAllInizio_false() throws DatiNonValidiException {
        assertFalse(singola().isFutura(LocalDateTime.of(LUNEDI, ORE_9_30)));
    }

    @Test
    public void isFutura_inCorso_false() throws DatiNonValidiException {
        assertFalse(singola().isFutura(LocalDateTime.of(LUNEDI, LocalTime.of(10, 30))));
    }

    @Test
    public void isFutura_terminata_false() throws DatiNonValidiException {
        assertFalse(singola().isFutura(LocalDateTime.of(LUNEDI, ORE_11_30).plusDays(1)));
    }

}