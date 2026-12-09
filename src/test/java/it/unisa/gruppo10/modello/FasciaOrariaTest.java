/**
 * @file FasciaOrariaTest.java
 * @brief Test JUnit della classe FasciaOraria.
 * @author Francesco Gargiulo
 */

package it.unisa.gruppo10.modello;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FasciaOrariaTest {

    @Test
    public void testCostruttoreValidoEGetter() throws DatiNonValidiException {
        LocalDate lunedi = LocalDate.of(2027, 1, 11);
        LocalTime inizio = LocalTime.of(8, 30);
        LocalTime fine = LocalTime.of(10, 30);

        FasciaOraria f = new FasciaOraria(lunedi, inizio, fine);

        assertEquals(lunedi, f.getData());
        assertEquals(inizio, f.getOraInizio());
        assertEquals(fine, f.getOraFine());
        assertEquals(2, f.getDurataOre());
        assertEquals(LocalDateTime.of(lunedi, inizio), f.getInizio());
    }

    @Test
    public void testCostruttoreParametriNull() {
        LocalDate lunedi = LocalDate.of(2027, 1, 11);
        LocalTime inizio = LocalTime.of(8, 30);
        LocalTime fine = LocalTime.of(10, 30);

        assertThrows(DatiNonValidiException.class, () -> new FasciaOraria(null, inizio, fine));
        assertThrows(DatiNonValidiException.class, () -> new FasciaOraria(lunedi, null, fine));
        assertThrows(DatiNonValidiException.class, () -> new FasciaOraria(lunedi, inizio, null));
    }

    @Test
    public void testCostruttoreWeekendNonAmmesso() {
        LocalDate sabato = LocalDate.of(2027, 1, 9);
        LocalDate domenica = LocalDate.of(2027, 1, 10);

        assertThrows(DatiNonValidiException.class,
                () -> new FasciaOraria(sabato, LocalTime.of(8, 30), LocalTime.of(10, 30)));
        assertThrows(DatiNonValidiException.class,
                () -> new FasciaOraria(domenica, LocalTime.of(8, 30), LocalTime.of(10, 30)));
    }

    @Test
    public void testCostruttoreOrariNonValidi() {
        LocalDate lunedi = LocalDate.of(2027, 1, 11);

        // Non "e mezza"
        assertThrows(DatiNonValidiException.class,
                () -> new FasciaOraria(lunedi, LocalTime.of(9, 0), LocalTime.of(10, 30)));
        assertThrows(DatiNonValidiException.class,
                () -> new FasciaOraria(lunedi, LocalTime.of(8, 30), LocalTime.of(10, 0)));

        // Fuori dai limiti INIZIO_GIORNATA (08:30) / FINE_GIORNATA (18:30)
        assertThrows(DatiNonValidiException.class,
                () -> new FasciaOraria(lunedi, LocalTime.of(7, 30), LocalTime.of(9, 30)));
        assertThrows(DatiNonValidiException.class,
                () -> new FasciaOraria(lunedi, LocalTime.of(17, 30), LocalTime.of(19, 30)));

        // oraFine non successiva a oraInizio
        assertThrows(DatiNonValidiException.class,
                () -> new FasciaOraria(lunedi, LocalTime.of(10, 30), LocalTime.of(10, 30)));
        assertThrows(DatiNonValidiException.class,
                () -> new FasciaOraria(lunedi, LocalTime.of(11, 30), LocalTime.of(9, 30)));
    }

    @Test
    public void testSovrapposizione() throws DatiNonValidiException {
        LocalDate lunedi = LocalDate.of(2027, 1, 11);
        LocalDate martedi = LocalDate.of(2027, 1, 12);

        FasciaOraria base = new FasciaOraria(lunedi, LocalTime.of(8, 30), LocalTime.of(10, 30));
        FasciaOraria sovrapposta = new FasciaOraria(lunedi, LocalTime.of(9, 30), LocalTime.of(11, 30));
        FasciaOraria adiacente = new FasciaOraria(lunedi, LocalTime.of(10, 30), LocalTime.of(12, 30));
        FasciaOraria altroGiorno = new FasciaOraria(martedi, LocalTime.of(8, 30), LocalTime.of(10, 30));

        assertTrue(base.sovrapponeA(sovrapposta));
        assertTrue(sovrapposta.sovrapponeA(base));
        assertFalse(base.sovrapponeA(adiacente));
        assertFalse(adiacente.sovrapponeA(base));
        assertFalse(base.sovrapponeA(altroGiorno));
        assertThrows(IllegalArgumentException.class, () -> base.sovrapponeA(null));
    }
}
