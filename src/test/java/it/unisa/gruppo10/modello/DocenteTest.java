/**
 * @file DocenteTest.java
 * @brief Test JUnit della classe Docente.
 * @author Giada Primavera
 */

package it.unisa.gruppo10.modello;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Collections;
import org.junit.jupiter.api.Test;

public class DocenteTest {

    private static final String EMAIL_OK = "m.rossi@unisa.it";
    private static final String NOME_OK = "Mario";
    private static final String COGNOME_OK = "Rossi";

    private static String ripeti(String s, int count) {
        return String.join("", Collections.nCopies(count, s));
    }

    private static void assertErroreCostruttore(String campoAtteso, String email,
            String nome, String cognome) {
        DatiNonValidiException e = assertThrows(DatiNonValidiException.class,
                () -> new Docente(email, nome, cognome));
        assertEquals(campoAtteso, e.getCampo());
    }

    private static void assertErroreModifica(String campoAtteso, Docente docente,
            String nome, String cognome) {
        DatiNonValidiException e = assertThrows(DatiNonValidiException.class,
                () -> docente.modifica(nome, cognome));
        assertEquals(campoAtteso, e.getCampo());
    }

    private static Docente creaDocenteValido() throws DatiNonValidiException {
        return new Docente(EMAIL_OK, NOME_OK, COGNOME_OK);
    }

    // ==================== CASI VALIDI E BOUNDARY ====================

    @Test
    public void testCostruttoreDatiValidi() throws DatiNonValidiException {
        Docente d = new Docente("  l.bianchi@unisa.it  ", "  Luca  ", "  Bianchi  ");

        assertEquals("l.bianchi@unisa.it", d.getEmail());
        assertEquals("Luca", d.getNome());
        assertEquals("Bianchi", d.getCognome());
    }

    @Test
    public void testCostruttoreLunghezzeMassimeAmmesse() throws DatiNonValidiException {
        String nomeMax = ripeti("N", Docente.TESTO_MAX_LUNGHEZZA);
        String cognomeMax = ripeti("C", Docente.TESTO_MAX_LUNGHEZZA);

        // Email lunga esattamente EMAIL_MAX_LUNGHEZZA caratteri: "a@b." (4) + dominio/estensione
        String dominio = "unisa.it"; // 8 caratteri
        String parteLocale = ripeti("a", Docente.EMAIL_MAX_LUNGHEZZA - 1 - dominio.length());
        String emailMax = parteLocale + "@" + dominio;
        assertEquals(Docente.EMAIL_MAX_LUNGHEZZA, emailMax.length());

        Docente d = new Docente(emailMax, nomeMax, cognomeMax);

        assertEquals(emailMax, d.getEmail());
        assertEquals(nomeMax, d.getNome());
        assertEquals(cognomeMax, d.getCognome());
    }

    // ==================== VALIDAZIONE EMAIL ====================

    @Test
    public void testCostruttoreEmailNonValida() {
        String dominio = "unisa.it";
        String parteLocaleOltreLimite = ripeti("a", Docente.EMAIL_MAX_LUNGHEZZA - dominio.length());
        String emailOltreLimite = parteLocaleOltreLimite + "@" + dominio;

        assertErroreCostruttore("email", null, NOME_OK, COGNOME_OK);
        assertErroreCostruttore("email", "", NOME_OK, COGNOME_OK);
        assertErroreCostruttore("email", "   ", NOME_OK, COGNOME_OK);
        assertErroreCostruttore("email", "mario.rossi", NOME_OK, COGNOME_OK);
        assertErroreCostruttore("email", "mario.rossi@unisa", NOME_OK, COGNOME_OK);
        assertErroreCostruttore("email", "@unisa.it", NOME_OK, COGNOME_OK);
        assertErroreCostruttore("email", "mario@unisa..it", NOME_OK, COGNOME_OK);
        assertErroreCostruttore("email", "mario @unisa.it", NOME_OK, COGNOME_OK);
        assertErroreCostruttore("email", emailOltreLimite, NOME_OK, COGNOME_OK);
    }

    // ==================== VALIDAZIONE NOME E COGNOME ====================

    @Test
    public void testCostruttoreNomeNonValido() {
        assertErroreCostruttore("nome", EMAIL_OK, null, COGNOME_OK);
        assertErroreCostruttore("nome", EMAIL_OK, "", COGNOME_OK);
        assertErroreCostruttore("nome", EMAIL_OK, "   ", COGNOME_OK);
        assertErroreCostruttore("nome", EMAIL_OK, ripeti("N", Docente.TESTO_MAX_LUNGHEZZA + 1),
                COGNOME_OK);
    }

    @Test
    public void testCostruttoreCognomeNonValido() {
        assertErroreCostruttore("cognome", EMAIL_OK, NOME_OK, null);
        assertErroreCostruttore("cognome", EMAIL_OK, NOME_OK, "");
        assertErroreCostruttore("cognome", EMAIL_OK, NOME_OK, "   ");
        assertErroreCostruttore("cognome", EMAIL_OK, NOME_OK,
                ripeti("C", Docente.TESTO_MAX_LUNGHEZZA + 1));
    }

    // ==================== MODIFICA ====================

    @Test
    public void testModificaDatiValidiAggiornaCampiEMantieneEmail() throws DatiNonValidiException {
        Docente d = creaDocenteValido();

        d.modifica("  Anna  ", "  Verdi  ");

        assertEquals(EMAIL_OK, d.getEmail());
        assertEquals("Anna", d.getNome());
        assertEquals("Verdi", d.getCognome());
    }

    @Test
    public void testModificaDatiNonValidiLanciaEccezioneELasciaStatoInvariato() throws DatiNonValidiException {
        Docente d = creaDocenteValido();

        assertErroreModifica("nome", d, "", "Verdi");
        assertErroreModifica("nome", d, null, "Verdi");
        assertErroreModifica("nome", d, ripeti("N", Docente.TESTO_MAX_LUNGHEZZA + 1), "Verdi");
        assertErroreModifica("cognome", d, "Anna", "");
        assertErroreModifica("cognome", d, "Anna", null);
        assertErroreModifica("cognome", d, "Anna", ripeti("C", Docente.TESTO_MAX_LUNGHEZZA + 1));

        assertEquals(EMAIL_OK, d.getEmail());
        assertEquals(NOME_OK, d.getNome());
        assertEquals(COGNOME_OK, d.getCognome());
    }

    // ==================== EQUALS E HASHCODE ====================

    @Test
    public void testEqualsEHashCode() throws DatiNonValidiException {
        Docente d1 = new Docente("m.rossi@unisa.it", "Mario", "Rossi");
        Docente d2 = new Docente("M.ROSSI@UNISA.IT", "Altro", "Cognome");

        assertEquals(d1, d1);
        assertEquals(d1, d2);
        assertEquals(d2, d1);
        assertEquals(d1.hashCode(), d2.hashCode());
    }

    @Test
    public void testEqualsDiversi() throws DatiNonValidiException {
        Docente d = creaDocenteValido();
        Docente altro = new Docente("altro@unisa.it", NOME_OK, COGNOME_OK);

        assertNotEquals(d, altro);
        assertNotEquals(null, d);
        assertNotEquals("m.rossi@unisa.it", d);
    }
}
