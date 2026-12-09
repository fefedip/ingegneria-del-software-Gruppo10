/**
 * @file AnteprimaSerieTest.java
 * @brief Test JUnit della classe AnteprimaSerie.
 * @author Federico Di Prete
 */

package it.unisa.gruppo10.servizi;

import static org.junit.jupiter.api.Assertions.*;

import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.DatiNonValidiException;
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

public class AnteprimaSerieTest {

    private static final LocalDate LUN_4 = LocalDate.of(2027, 1, 4);
    private static final LocalDate LUN_11 = LocalDate.of(2027, 1, 11);
    private static final LocalDate LUN_18 = LocalDate.of(2027, 1, 18);
    private static final LocalTime ORE_9_30 = LocalTime.of(9, 30);
    private static final LocalTime ORE_11_30 = LocalTime.of(11, 30);

    private Aula aula;
    private Docente docente;
    private Docente altroDocente;
    private SerieRicorrente serie;
    private Prenotazione occ4;
    private Prenotazione occ11;
    private Prenotazione occ18;

    @BeforeEach
    public void setUp() throws DatiNonValidiException {
        aula = new Aula("F3", "Aula F3", "Edificio F", 1, 100);
        docente = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        altroDocente = new Docente("anna.bianchi@unisa.it", "Anna", "Bianchi");
        serie = new SerieRicorrente(LUN_4, LUN_18, new HashSet<>(Arrays.asList(DayOfWeek.MONDAY)));

        occ4 = occorrenza(LUN_4);
        occ11 = occorrenza(LUN_11);
        occ18 = occorrenza(LUN_18);
    }

    private Prenotazione occorrenza(LocalDate data) throws DatiNonValidiException {
        FasciaOraria fascia = new FasciaOraria(data, ORE_9_30, ORE_11_30);
        return new Prenotazione(aula, docente, TipoAttivita.LEZIONE, "Ingegneria del Software", fascia, serie);
    }

    private Conflitto conflittoSu(Prenotazione candidata) throws DatiNonValidiException {
        Prenotazione esistente = new Prenotazione(aula, altroDocente, TipoAttivita.ESAME, "Analisi 1",
                candidata.getFascia(), null);
        return new Conflitto(candidata, esistente, MotivoConflitto.AULA_OCCUPATA);
    }

    // ==================== COSTRUTTORE E GETTER ====================

    @Test
    public void costruttore_impostaSerieEListe() throws DatiNonValidiException {
        Conflitto c = conflittoSu(occ11);
        AnteprimaSerie a = new AnteprimaSerie(serie, Arrays.asList(occ4, occ18), Arrays.asList(c));

        assertSame(serie, a.getSerie());
        assertEquals(Arrays.asList(occ4, occ18), a.getLibere());
        assertEquals(Arrays.asList(c), a.getConflitti());
    }

    // ==================== NESSUN CONFLITTO ====================

    @Test
    public void nessunConflitto_tutteLeOccorrenzeLibere() {
        AnteprimaSerie a = new AnteprimaSerie(serie, Arrays.asList(occ4, occ11, occ18), new ArrayList<>());

        assertFalse(a.haConflitti());
        assertFalse(a.tutteInConflitto());
        assertEquals(3, a.getNumeroOccorrenze());
        assertEquals(LUN_4, a.getPrimaData());
        assertEquals(LUN_18, a.getUltimaData());
        assertTrue(a.getConflitti().isEmpty());
    }

    // ==================== CONFLITTI PARZIALI ====================

    @Test
    public void alcuneInConflitto_contaSoloLeLibere() throws DatiNonValidiException {
        AnteprimaSerie a = new AnteprimaSerie(serie, Arrays.asList(occ4, occ18), Arrays.asList(conflittoSu(occ11)));

        assertTrue(a.haConflitti());
        assertFalse(a.tutteInConflitto());
        assertEquals(2, a.getNumeroOccorrenze());
    }

    // ==================== CASI LIMITE ====================

    @Test
    public void unaSolaLibera_primaEUltimaDataCoincidono() throws DatiNonValidiException {
        AnteprimaSerie a = new AnteprimaSerie(serie, Arrays.asList(occ11),
                Arrays.asList(conflittoSu(occ4), conflittoSu(occ18)));

        assertTrue(a.haConflitti());
        assertFalse(a.tutteInConflitto());
        assertEquals(1, a.getNumeroOccorrenze());
        assertEquals(LUN_11, a.getPrimaData());
        assertEquals(LUN_11, a.getUltimaData());
    }

    @Test
    public void tutteInConflitto_nessunaOccorrenzaLibera() throws DatiNonValidiException {
        AnteprimaSerie a = new AnteprimaSerie(serie, new ArrayList<>(),
                Arrays.asList(conflittoSu(occ4), conflittoSu(occ11), conflittoSu(occ18)));

        assertTrue(a.haConflitti());
        assertTrue(a.tutteInConflitto());
        assertEquals(0, a.getNumeroOccorrenze());
        assertEquals(3, a.getConflitti().size());
        assertTrue(a.getLibere().isEmpty());
    }

    @Test
    public void tutteInConflitto_dateNull() throws DatiNonValidiException {
        AnteprimaSerie a = new AnteprimaSerie(serie, new ArrayList<>(),
                Arrays.asList(conflittoSu(occ4), conflittoSu(occ11), conflittoSu(occ18)));

        assertNull(a.getPrimaData());
        assertNull(a.getUltimaData());
    }

    // ==================== INCAPSULAMENTO ====================

    @Test
    public void costruttore_copiaDifensivaDelleListe() throws DatiNonValidiException {
        Conflitto c = conflittoSu(occ11);
        List<Prenotazione> libere = new ArrayList<>(Arrays.asList(occ4, occ18));
        List<Conflitto> conflitti = new ArrayList<>(Arrays.asList(c));
        AnteprimaSerie a = new AnteprimaSerie(serie, libere, conflitti);

        libere.clear();
        conflitti.clear();

        assertEquals(Arrays.asList(occ4, occ18), a.getLibere());
        assertEquals(Arrays.asList(c), a.getConflitti());
    }

    @Test
    public void getLibere_listaNonModificabile() {
        AnteprimaSerie a = new AnteprimaSerie(serie, Arrays.asList(occ4, occ11, occ18), new ArrayList<>());

        assertThrows(UnsupportedOperationException.class, () -> a.getLibere().clear());
    }

    @Test
    public void getConflitti_listaNonModificabile() throws DatiNonValidiException {
        AnteprimaSerie a = new AnteprimaSerie(serie, Arrays.asList(occ4, occ18), Arrays.asList(conflittoSu(occ11)));

        assertThrows(UnsupportedOperationException.class, () -> a.getConflitti().clear());
    }
}