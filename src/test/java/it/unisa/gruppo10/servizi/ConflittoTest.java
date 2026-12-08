/**
 * @file ConflittoTest.java
 * @brief Test JUnit della classe Conflitto.
 * @author Francesco Gargiulo
 */

package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.FasciaOraria;
import it.unisa.gruppo10.modello.Prenotazione;
import it.unisa.gruppo10.modello.TipoAttivita;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConflittoTest {

    private Prenotazione candidata;
    private Prenotazione esistente;
    private MotivoConflitto motivo;
    private Conflitto conflitto;

    @BeforeEach
    public void setUp() throws DatiNonValidiException {
        Aula aula = new Aula("F3", "Aula F3", "F", 1, 100);
        Docente docente = new Docente("m.rossi@unisa.it", "Mario", "Rossi");
        LocalDate giorno = LocalDate.of(2027, 1, 11);
        FasciaOraria f1 = new FasciaOraria(giorno, LocalTime.of(8, 30), LocalTime.of(10, 30));
        FasciaOraria f2 = new FasciaOraria(giorno, LocalTime.of(9, 30), LocalTime.of(11, 30));

        candidata = new Prenotazione(aula, docente, TipoAttivita.LEZIONE, "IS", f1, null);
        esistente = new Prenotazione(aula, docente, TipoAttivita.LEZIONE, "BD", f2, null);
        motivo = MotivoConflitto.AULA_OCCUPATA;
        conflitto = new Conflitto(candidata, esistente, motivo);
    }

    @Test
    public void testCostruttoreValoriValidi() {
        assertNotNull(conflitto);
        assertSame(candidata, conflitto.getCandidata());
        assertSame(esistente, conflitto.getEsistente());
        assertEquals(motivo, conflitto.getMotivo());
    }

    @Test
    public void testGetCandidata() {
        assertSame(candidata, conflitto.getCandidata());
    }

    @Test
    public void testGetEsistente() {
        assertSame(esistente, conflitto.getEsistente());
    }

    @Test
    public void testGetMotivo() {
        assertEquals(motivo, conflitto.getMotivo());
    }

    @Test
    public void testCostruttoreCandidataNull() {
        assertThrows(IllegalArgumentException.class, () -> new Conflitto(null, esistente, motivo));
    }

    @Test
    public void testCostruttoreEsistenteNull() {
        assertThrows(IllegalArgumentException.class, () -> new Conflitto(candidata, null, motivo));
    }

    @Test
    public void testCostruttoreMotivoNull() {
        assertThrows(IllegalArgumentException.class, () -> new Conflitto(candidata, esistente, null));
    }
}
