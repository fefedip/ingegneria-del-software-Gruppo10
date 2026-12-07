/**
 * @file SerieRicorrenteTest.java
 * @brief Test JUnit della classe SerieRicorrente.
 * @author Federico Di Prete
 */

package it.unisa.gruppo10.modello;

import static org.junit.jupiter.api.Assertions.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

public class SerieRicorrenteTest {

    private static final LocalDate LUN = LocalDate.of(2027, 1, 4);
    private static final LocalDate MAR = LocalDate.of(2027, 1, 5);
    private static final LocalDate VEN = LocalDate.of(2027, 1, 8);
    private static final LocalDate SAB = LocalDate.of(2027, 1, 9);
    private static final LocalDate DOM = LocalDate.of(2027, 1, 10);
    private static final LocalDate VEN_SETTIMANA_DOPO = LocalDate.of(2027, 1, 15);

    private static Set<DayOfWeek> giorni(DayOfWeek... g) {
        return new HashSet<>(Arrays.asList(g));
    }

    private static void assertErroreSu(String campoAtteso, LocalDate inizio, LocalDate fine, Set<DayOfWeek> giorni) {
        DatiNonValidiException e = assertThrows(DatiNonValidiException.class,
                () -> new SerieRicorrente(inizio, fine, giorni));
        assertEquals(campoAtteso, e.getCampo());
    }

    // ==================== CASI VALIDI ====================

    @Test
    public void costruttore_datiValidi_impostaICampi() throws DatiNonValidiException {
        SerieRicorrente s = new SerieRicorrente(LUN, VEN_SETTIMANA_DOPO, giorni(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY));

        assertEquals(LUN, s.getDataInizio());
        assertEquals(VEN_SETTIMANA_DOPO, s.getDataFine());
        assertEquals(giorni(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY), s.getGiorni());
    }

    @Test
    public void costruttore_fineUnGiornoDopoInizio_valida() throws DatiNonValidiException {
        SerieRicorrente s = new SerieRicorrente(LUN, MAR, giorni(DayOfWeek.MONDAY));

        assertEquals(Arrays.asList(LUN), s.generaDate());
    }

    @Test
    public void costruttore_durataEsattamenteMassima_valida() throws DatiNonValidiException {
        LocalDate limite = LUN.plusMonths(SerieRicorrente.DURATA_MAX_MESI);
        SerieRicorrente s = new SerieRicorrente(LUN, limite, giorni(DayOfWeek.TUESDAY));

        assertEquals(limite, s.getDataFine());
    }

    @Test
    public void costruttore_tuttiIGiorniFeriali_valida() throws DatiNonValidiException {
        SerieRicorrente s = new SerieRicorrente(LUN, VEN,
                giorni(DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY));

        assertEquals(5, s.generaDate().size());
    }

    // ==================== VALORI NULL ====================

    @Test
    public void costruttore_dataInizioNull_errore() {
        assertErroreSu("dataInizio", null, VEN, giorni(DayOfWeek.MONDAY));
    }

    @Test
    public void costruttore_dataFineNull_errore() {
        assertErroreSu("dataFine", LUN, null, giorni(DayOfWeek.MONDAY));
    }

    @Test
    public void costruttore_giorniNull_errore() {
        assertErroreSu("giorni", LUN, VEN, null);
    }

    @Test
    public void costruttore_giorniConElementoNull_errore() {
        assertErroreSu("giorni", LUN, VEN, giorni(DayOfWeek.MONDAY, null));
    }

    // ==================== WEEKEND ====================

    @Test
    public void costruttore_dataInizioSabato_errore() {
        assertErroreSu("dataInizio", SAB, VEN_SETTIMANA_DOPO, giorni(DayOfWeek.MONDAY));
    }

    @Test
    public void costruttore_dataInizioDomenica_errore() {
        assertErroreSu("dataInizio", DOM, VEN_SETTIMANA_DOPO, giorni(DayOfWeek.MONDAY));
    }

    @Test
    public void costruttore_dataFineSabato_errore() {
        assertErroreSu("dataFine", LUN, SAB, giorni(DayOfWeek.MONDAY));
    }

    @Test
    public void costruttore_dataFineDomenica_errore() {
        assertErroreSu("dataFine", LUN, DOM, giorni(DayOfWeek.MONDAY));
    }

    // ==================== ORDINE E DURATA ====================

    @Test
    public void costruttore_fineUgualeInizio_errore() {
        assertErroreSu("dataFine", LUN, LUN, giorni(DayOfWeek.MONDAY));
    }

    @Test
    public void costruttore_finePrimaDiInizio_errore() {
        assertErroreSu("dataFine", VEN, LUN, giorni(DayOfWeek.MONDAY));
    }

    @Test
    public void costruttore_durataUnGiornoOltreMassima_errore() {
        LocalDate oltre = LUN.plusMonths(SerieRicorrente.DURATA_MAX_MESI).plusDays(1);

        assertErroreSu("dataFine", LUN, oltre, giorni(DayOfWeek.MONDAY));
    }

    // ==================== GIORNI ====================

    @Test
    public void costruttore_giorniVuoto_errore() {
        assertErroreSu("giorni", LUN, VEN, giorni());
    }

    @Test
    public void costruttore_giorniConSabato_errore() {
        assertErroreSu("giorni", LUN, VEN, giorni(DayOfWeek.MONDAY, DayOfWeek.SATURDAY));
    }

    @Test
    public void costruttore_giorniConDomenica_errore() {
        assertErroreSu("giorni", LUN, VEN, giorni(DayOfWeek.SUNDAY));
    }

    @Test
    public void costruttore_nessunaOccorrenza_errore() {
        assertErroreSu("giorni", LUN, MAR, giorni(DayOfWeek.FRIDAY));
    }

    // ==================== GENERAZIONE DATE ====================

    @Test
    public void generaDate_lunMerVen_dateCorretteInOrdine() throws DatiNonValidiException {
        SerieRicorrente s = new SerieRicorrente(LUN, VEN_SETTIMANA_DOPO,
                giorni(DayOfWeek.FRIDAY, DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY));

        List<LocalDate> attese = Arrays.asList(LocalDate.of(2027, 1, 4), LocalDate.of(2027, 1, 6),
                LocalDate.of(2027, 1, 8), LocalDate.of(2027, 1, 11), LocalDate.of(2027, 1, 13),
                LocalDate.of(2027, 1, 15));

        assertEquals(attese, s.generaDate());
    }

    // ==================== INCAPSULAMENTO ====================

    @Test
    public void costruttore_copiaIGiorni_modificheEsterneNonCambianoLaSerie() throws DatiNonValidiException {
        Set<DayOfWeek> originali = giorni(DayOfWeek.MONDAY);
        SerieRicorrente s = new SerieRicorrente(LUN, VEN, originali);

        originali.add(DayOfWeek.FRIDAY);

        assertEquals(giorni(DayOfWeek.MONDAY), s.getGiorni());
        assertEquals(Arrays.asList(LUN), s.generaDate());
    }

    @Test
    public void getGiorni_nonModificabile() throws DatiNonValidiException {
        SerieRicorrente s = new SerieRicorrente(LUN, VEN, giorni(DayOfWeek.MONDAY));

        assertThrows(UnsupportedOperationException.class, () -> s.getGiorni().add(DayOfWeek.FRIDAY));
    }

}