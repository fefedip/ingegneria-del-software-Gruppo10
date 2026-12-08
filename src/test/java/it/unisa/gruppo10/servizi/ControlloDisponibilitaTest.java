/**
 * @file ControlloDisponibilitaTest.java
 * @brief Test JUnit della classe ControlloDisponibilita.
 * @author Francesco Gargiulo
 */

package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.FasciaOraria;
import it.unisa.gruppo10.modello.Prenotazione;
import it.unisa.gruppo10.modello.TipoAttivita;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ControlloDisponibilitaTest {

    private Archivio archivio;
    private ControlloDisponibilita controllo;
    private Aula aulaF3;
    private Aula aulaF4;
    private Docente rossi;
    private Docente bianchi;
    private LocalDate giorno;

    @BeforeEach
    public void setUp() throws DatiNonValidiException {
        archivio = new Archivio();
        controllo = new ControlloDisponibilita(archivio);

        aulaF3 = new Aula("F3", "Aula F3", "F", 1, 100);
        aulaF4 = new Aula("F4", "Aula F4", "F", 1, 80);
        rossi = new Docente("m.rossi@unisa.it", "Mario", "Rossi");
        bianchi = new Docente("l.bianchi@unisa.it", "Luigi", "Bianchi");
        giorno = LocalDate.of(2027, 1, 11);

        // Prenotazione base dalle 09:30 alle 11:30 in F3 con Rossi
        FasciaOraria f1 = new FasciaOraria(giorno, LocalTime.of(9, 30), LocalTime.of(11, 30));
        Prenotazione esistente = new Prenotazione(aulaF3, rossi, TipoAttivita.LEZIONE, "BD", f1, null);
        archivio.aggiungiPrenotazione(esistente);
    }

    @Test
    public void testCostruttoreArchivioNull() {
        assertThrows(IllegalArgumentException.class, () -> new ControlloDisponibilita(null));
    }

    @Test
    public void testTrovaConflittiCandidataNull() {
        assertThrows(IllegalArgumentException.class, () -> controllo.trovaConflitti(null, null));
    }

    @Test
    public void testNessunConflitto() throws DatiNonValidiException {
        // Orario adiacente (11:30 - 13:30): non deve dare conflitto
        FasciaOraria f2 = new FasciaOraria(giorno, LocalTime.of(11, 30), LocalTime.of(13, 30));
        Prenotazione candidata = new Prenotazione(aulaF3, rossi, TipoAttivita.LEZIONE, "IS", f2, null);

        assertTrue(controllo.trovaConflitti(candidata, null).isEmpty());
    }

    @Test
    public void testConflittoAulaOccupata() throws DatiNonValidiException {
        // Stessa aula (F3) e orario sovrapposto (10:30 - 12:30), ma docente diverso
        FasciaOraria f2 = new FasciaOraria(giorno, LocalTime.of(10, 30), LocalTime.of(12, 30));
        Prenotazione candidata = new Prenotazione(aulaF3, bianchi, TipoAttivita.LEZIONE, "IS", f2, null);

        List<Conflitto> conflitti = controllo.trovaConflitti(candidata, null);
        assertEquals(1, conflitti.size());
        assertEquals(MotivoConflitto.AULA_OCCUPATA, conflitti.get(0).getMotivo());
    }

    @Test
    public void testConflittoDocenteImpegnato() throws DatiNonValidiException {
        // Stesso docente (Rossi) e orario sovrapposto (10:30 - 12:30), ma aula diversa
        FasciaOraria f2 = new FasciaOraria(giorno, LocalTime.of(10, 30), LocalTime.of(12, 30));
        Prenotazione candidata = new Prenotazione(aulaF4, rossi, TipoAttivita.LEZIONE, "IS", f2, null);

        List<Conflitto> conflitti = controllo.trovaConflitti(candidata, null);
        assertEquals(1, conflitti.size());
        assertEquals(MotivoConflitto.DOCENTE_IMPEGNATO, conflitti.get(0).getMotivo());
    }
}
