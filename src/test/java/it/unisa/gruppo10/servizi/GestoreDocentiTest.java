/**
 * @file GestoreDocentiTest.java
 * @brief Test JUnit della classe GestoreDocenti.
 * @author Giada Primavera
 */

package it.unisa.gruppo10.servizi;

import static org.junit.jupiter.api.Assertions.*;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.Prenotazione;
import java.time.*;
import java.util.*;
import org.junit.jupiter.api.Test;

public class GestoreDocentiTest {

    private static final String EMAIL_OK = "m.rossi@unisa.it";
    private static final String NOME_OK = "Mario";
    private static final String COGNOME_OK = "Rossi";

    private static final Clock OROLOGIO_FISSO = Clock.fixed(
            Instant.parse("2026-12-08T10:00:00Z"), ZoneOffset.UTC);

    private static Archivio nuovoArchivio() {
        return new Archivio() {
            private final List<Docente> docenti = new ArrayList<>();
            private final List<Prenotazione> prenotazioni = new ArrayList<>();

            @Override
            public void aggiungiDocente(Docente docente) {
                docenti.add(docente);
            }

            @Override
            public void rimuoviDocente(Docente docente) {
                Iterator<Docente> itDocenti = docenti.iterator();
                while (itDocenti.hasNext()) {
                    Docente d = itDocenti.next();
                    if (d.equals(docente)) {
                        itDocenti.remove();
                    }
                }

                Iterator<Prenotazione> itPrenotazioni = prenotazioni.iterator();
                while (itPrenotazioni.hasNext()) {
                    Prenotazione p = itPrenotazioni.next();
                    if (docente.equals(p.getDocente())) {
                        itPrenotazioni.remove();
                    }
                }
            }

            @Override
            public Docente cercaDocente(String email) {
                if (email == null) {
                    return null;
                }
                for (Docente d : docenti) {
                    if (d.getEmail().equalsIgnoreCase(email.trim())) {
                        return d;
                    }
                }
                return null;
            }

            @Override
            public List<Docente> getDocenti() {
                return Collections.unmodifiableList(docenti);
            }

            @Override
            public List<Prenotazione> getPrenotazioni() {
                return Collections.unmodifiableList(prenotazioni);
            }
        };
    }

    private static GestoreDocenti creaGestoreConDocente() throws DatiNonValidiException {
        GestoreDocenti gestore = new GestoreDocenti(nuovoArchivio(), OROLOGIO_FISSO);
        gestore.inserisci(EMAIL_OK, NOME_OK, COGNOME_OK);
        return gestore;
    }

    // ==================== INSERIMENTO ====================

    @Test
    public void testInserisciDatiValidi() throws DatiNonValidiException {
        GestoreDocenti gestore = new GestoreDocenti(nuovoArchivio(), OROLOGIO_FISSO);

        Docente inserito = gestore.inserisci("  l.bianchi@unisa.it  ", "  Luca  ", "  Bianchi  ");

        assertEquals("l.bianchi@unisa.it", inserito.getEmail());
        assertEquals("Luca", inserito.getNome());
        assertEquals("Bianchi", inserito.getCognome());
        assertEquals(inserito, gestore.cercaPerEmail("L.BIANCHI@UNISA.IT"));
    }

    @Test
    public void testInserisciEmailDuplicataODatiNonValidi() throws DatiNonValidiException {
        GestoreDocenti gestore = creaGestoreConDocente();

        DatiNonValidiException duplicato = assertThrows(DatiNonValidiException.class,
                () -> gestore.inserisci("M.ROSSI@UNISA.IT", "Altro", "Cognome"));
        assertEquals("email", duplicato.getCampo());

        DatiNonValidiException datoErrato = assertThrows(DatiNonValidiException.class,
                () -> gestore.inserisci("g.verdi@unisa.it", "", "Verdi"));
        assertEquals("nome", datoErrato.getCampo());
        assertNull(gestore.cercaPerEmail("g.verdi@unisa.it"));
    }

    // ==================== MODIFICA ====================

    @Test
    public void testModificaDatiValidiAggiornaCampiEMantieneEmail() throws DatiNonValidiException {
        GestoreDocenti gestore = creaGestoreConDocente();
        Docente docente = gestore.cercaPerEmail(EMAIL_OK);

        gestore.modifica(docente, "  Anna  ", "  Verdi  ");

        assertEquals(EMAIL_OK, docente.getEmail());
        assertEquals("Anna", docente.getNome());
        assertEquals("Verdi", docente.getCognome());
    }

    @Test
    public void testModificaDatiNonValidiOLasciaStatoInvariato() throws DatiNonValidiException {
        GestoreDocenti gestore = creaGestoreConDocente();
        Docente docente = gestore.cercaPerEmail(EMAIL_OK);

        DatiNonValidiException cognomeVuoto = assertThrows(DatiNonValidiException.class,
                () -> gestore.modifica(docente, "Anna", "   "));
        assertEquals("cognome", cognomeVuoto.getCampo());
        assertEquals(NOME_OK, docente.getNome());
        assertEquals(COGNOME_OK, docente.getCognome());
    }

    // ==================== ELIMINAZIONE E PRENOTAZIONI FUTURE ====================

    @Test
    public void testEliminaValida() throws DatiNonValidiException {
        GestoreDocenti gestore = creaGestoreConDocente();
        Docente docente = gestore.cercaPerEmail(EMAIL_OK);

        gestore.elimina(docente);
        assertNull(gestore.cercaPerEmail(EMAIL_OK));
    }

    @Test
    public void testContaPrenotazioniFuture() throws DatiNonValidiException {
        GestoreDocenti gestore = creaGestoreConDocente();
        Docente docente = gestore.cercaPerEmail(EMAIL_OK);

        assertEquals(0, gestore.contaPrenotazioniFuture(docente));
    }

    // ==================== ELENCO E RICERCHE ====================

    @Test
    public void testElencoOrdinatoPerCognomeENome() throws DatiNonValidiException {
        GestoreDocenti gestore = new GestoreDocenti(nuovoArchivio(), OROLOGIO_FISSO);
        gestore.inserisci("b@unisa.it", "Luca", "Bianchi");
        gestore.inserisci("a2@unisa.it", "Paolo", "rossi");
        gestore.inserisci("a1@unisa.it", "Anna", "Rossi");

        List<Docente> elenco = gestore.elenco();

        assertEquals(3, elenco.size());
        assertEquals("b@unisa.it", elenco.get(0).getEmail());
        assertEquals("a1@unisa.it", elenco.get(1).getEmail());
        assertEquals("a2@unisa.it", elenco.get(2).getEmail());
    }

    @Test
    public void testCercaPerNomeOCognome() throws DatiNonValidiException {
        GestoreDocenti gestore = new GestoreDocenti(nuovoArchivio(), OROLOGIO_FISSO);
        gestore.inserisci("d1@unisa.it", "Marco", "Rossi");
        gestore.inserisci("d2@unisa.it", "rossella", "Bianchi");
        gestore.inserisci("d3@unisa.it", "Elena", "Verdi");

        List<Docente> trovati = gestore.cercaPerNomeOCognome("  ROSS  ");
        assertEquals(2, trovati.size());
        assertEquals("d2@unisa.it", trovati.get(0).getEmail());
        assertEquals("d1@unisa.it", trovati.get(1).getEmail());

        assertEquals(3, gestore.cercaPerNomeOCognome("").size());
        assertEquals(3, gestore.cercaPerNomeOCognome(null).size());
    }
}
