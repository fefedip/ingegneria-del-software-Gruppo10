/**
 * @file ConflittoTest.java
 * @brief Test JUnit della classe Conflitto.
 * @author Francesco Gargiulo
 */

package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OccupazioneAulaTest {

    @Test
    public void testBase() throws DatiNonValidiException {
        Aula aula = new Aula("F3", "Aula F3", "F", 1, 100);
        OccupazioneAula occ = new OccupazioneAula(aula, 10);

        assertEquals(aula, occ.getAula());
        assertEquals(10, occ.getOrePrenotate());
        assertEquals((10 * 100.0) / StatisticheOccupazione.ORE_SETTIMANALI, occ.getPercentuale());
    }

    @Test
    public void testErrori() throws DatiNonValidiException {
        Aula aula = new Aula("F3", "Aula F3", "F", 1, 100);

        assertThrows(IllegalArgumentException.class, () -> new OccupazioneAula(null, 5));
        assertThrows(IllegalArgumentException.class, () -> new OccupazioneAula(aula, -1));
        assertThrows(IllegalArgumentException.class, () -> new OccupazioneAula(aula, StatisticheOccupazione.ORE_SETTIMANALI + 1));
    }
}
