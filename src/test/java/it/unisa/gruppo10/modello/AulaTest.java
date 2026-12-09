/**
 * @file AulaTest.java
 * @brief Test JUnit della classe Aula.
 * @author Giada Primavera
 */

package it.unisa.gruppo10.modello;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Collections;
import org.junit.jupiter.api.Test;

public class AulaTest {

    private static final String CODICE_OK = "F3";
    private static final String NOME_OK = "Aula Informatica";
    private static final String EDIFICIO_OK = "Stecca F";
    private static final int PIANO_OK = 1;
    private static final int CAPIENZA_OK = 120;

    private static String ripeti(String s, int count) {
        return String.join("", Collections.nCopies(count, s));
    }

    private static void assertErroreCostruttore(String campoAtteso, String codice, String nome,
            String edificio, int piano, int capienza) {
        DatiNonValidiException e = assertThrows(DatiNonValidiException.class,
                () -> new Aula(codice, nome, edificio, piano, capienza));
        assertEquals(campoAtteso, e.getCampo());
    }

    private static void assertErroreModifica(String campoAtteso, Aula aula, String nome,
            String edificio, int piano, int capienza) {
        DatiNonValidiException e = assertThrows(DatiNonValidiException.class,
                () -> aula.modifica(nome, edificio, piano, capienza));
        assertEquals(campoAtteso, e.getCampo());
    }

    private static Aula creaAulaValida() throws DatiNonValidiException {
        return new Aula(CODICE_OK, NOME_OK, EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);
    }

    // ==================== CASI VALIDI E BOUNDARY ====================

    @Test
    public void testCostruttoreDatiValidi() throws DatiNonValidiException {
        Aula aula = new Aula("  A101  ", "  Laboratorio 1  ", "  Edificio A  ", 2, 80);

        assertEquals("A101", aula.getCodice());
        assertEquals("Laboratorio 1", aula.getNome());
        assertEquals("Edificio A", aula.getEdificio());
        assertEquals(2, aula.getPiano());
        assertEquals(80, aula.getCapienza());
    }

    @Test
    public void testCostruttoreLimitiAmmessi() throws DatiNonValidiException {
        String codiceMax = ripeti("A", Aula.CODICE_MAX_LUNGHEZZA);
        String nomeMax = ripeti("N", Aula.TESTO_MAX_LUNGHEZZA);
        String edificioMax = ripeti("E", Aula.TESTO_MAX_LUNGHEZZA);

        Aula minAula = new Aula("1", "A", "B", Aula.PIANO_MIN, Aula.CAPIENZA_MIN);
        assertEquals("1", minAula.getCodice());
        assertEquals(Aula.PIANO_MIN, minAula.getPiano());
        assertEquals(Aula.CAPIENZA_MIN, minAula.getCapienza());

        Aula maxAula = new Aula(codiceMax, nomeMax, edificioMax, Aula.PIANO_MAX, Aula.CAPIENZA_MAX);
        assertEquals(codiceMax, maxAula.getCodice());
        assertEquals(nomeMax, maxAula.getNome());
        assertEquals(edificioMax, maxAula.getEdificio());
        assertEquals(Aula.PIANO_MAX, maxAula.getPiano());
        assertEquals(Aula.CAPIENZA_MAX, maxAula.getCapienza());
    }

    // ==================== VALIDAZIONE CODICE ====================

    @Test
    public void testCostruttoreCodiceNonValido() {
        assertErroreCostruttore("codice", null, NOME_OK, EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);
        assertErroreCostruttore("codice", "", NOME_OK, EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);
        assertErroreCostruttore("codice", "   ", NOME_OK, EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);
        assertErroreCostruttore("codice", "A-1", NOME_OK, EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);
        assertErroreCostruttore("codice", ripeti("A", Aula.CODICE_MAX_LUNGHEZZA + 1),
                NOME_OK, EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);
    }

    // ==================== VALIDAZIONE NOME E EDIFICIO ====================

    @Test
    public void testCostruttoreNomeNonValido() {
        assertErroreCostruttore("nome", CODICE_OK, null, EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);
        assertErroreCostruttore("nome", CODICE_OK, "", EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);
        assertErroreCostruttore("nome", CODICE_OK, "   ", EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);
        assertErroreCostruttore("nome", CODICE_OK, ripeti("N", Aula.TESTO_MAX_LUNGHEZZA + 1),
                EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);
    }

    @Test
    public void testCostruttoreEdificioNonValido() {
        assertErroreCostruttore("edificio", CODICE_OK, NOME_OK, null, PIANO_OK, CAPIENZA_OK);
        assertErroreCostruttore("edificio", CODICE_OK, NOME_OK, "", PIANO_OK, CAPIENZA_OK);
        assertErroreCostruttore("edificio", CODICE_OK, NOME_OK, "   ", PIANO_OK, CAPIENZA_OK);
        assertErroreCostruttore("edificio", CODICE_OK, NOME_OK, ripeti("E", Aula.TESTO_MAX_LUNGHEZZA + 1),
                PIANO_OK, CAPIENZA_OK);
    }

    // ==================== VALIDAZIONE PIANO E CAPIENZA ====================

    @Test
    public void testCostruttorePianoFuoriIntervallo() {
        assertErroreCostruttore("piano", CODICE_OK, NOME_OK, EDIFICIO_OK,
                Aula.PIANO_MIN - 1, CAPIENZA_OK);
        assertErroreCostruttore("piano", CODICE_OK, NOME_OK, EDIFICIO_OK,
                Aula.PIANO_MAX + 1, CAPIENZA_OK);
    }

    @Test
    public void testCostruttoreCapienzaFuoriIntervallo() {
        assertErroreCostruttore("capienza", CODICE_OK, NOME_OK, EDIFICIO_OK,
                PIANO_OK, Aula.CAPIENZA_MIN - 1);
        assertErroreCostruttore("capienza", CODICE_OK, NOME_OK, EDIFICIO_OK,
                PIANO_OK, Aula.CAPIENZA_MAX + 1);
    }

    // ==================== MODIFICA ====================

    @Test
    public void testModificaDatiValidiAggiornaCampiEMantieneCodice() throws DatiNonValidiException {
        Aula aula = creaAulaValida();

        aula.modifica("  Aula Magna  ", "  Edificio B  ", 0, 250);

        assertEquals(CODICE_OK, aula.getCodice());
        assertEquals("Aula Magna", aula.getNome());
        assertEquals("Edificio B", aula.getEdificio());
        assertEquals(0, aula.getPiano());
        assertEquals(250, aula.getCapienza());
    }

    @Test
    public void testModificaDatiNonValidiLanciaEccezioneELasciaStatoInvariato() throws DatiNonValidiException {
        Aula aula = creaAulaValida();

        assertErroreModifica("nome", aula, "", "Nuovo Edificio", 2, 100);
        assertErroreModifica("edificio", aula, "Nuovo Nome", null, 2, 100);
        assertErroreModifica("piano", aula, "Nuovo Nome", "Nuovo Edificio", Aula.PIANO_MAX + 1, 100);
        assertErroreModifica("capienza", aula, "Nuovo Nome", "Nuovo Edificio", 2, Aula.CAPIENZA_MIN - 1);

        assertEquals(CODICE_OK, aula.getCodice());
        assertEquals(NOME_OK, aula.getNome());
        assertEquals(EDIFICIO_OK, aula.getEdificio());
        assertEquals(PIANO_OK, aula.getPiano());
        assertEquals(CAPIENZA_OK, aula.getCapienza());
    }

    // ==================== EQUALS E HASHCODE ====================

    @Test
    public void testEqualsEHashCode() throws DatiNonValidiException {
        Aula a1 = new Aula("f3", "Nome 1", "Edificio 1", 1, 50);
        Aula a2 = new Aula("F3", "Nome 2", "Edificio 2", -1, 300);

        assertEquals(a1, a1);
        assertEquals(a1, a2);
        assertEquals(a2, a1);
        assertEquals(a1.hashCode(), a2.hashCode());
    }

    @Test
    public void testEqualsDiversi() throws DatiNonValidiException {
        Aula aula = creaAulaValida();
        Aula diversa = new Aula("G1", NOME_OK, EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);

        assertNotEquals(aula, diversa);
        assertNotEquals(null, aula);
        assertNotEquals("F3", aula);
    }
}
