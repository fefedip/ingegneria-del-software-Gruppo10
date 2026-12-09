/**
 * @file GestoreAuleTest.java
 * @brief Test JUnit della classe GestoreAule.
 * @author Giada Primavera
 */

package it.unisa.gruppo10.servizi;

import static org.junit.jupiter.api.Assertions.*;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.modello.Prenotazione;
import java.time.*;
import java.util.*;
import org.junit.jupiter.api.Test;

public class GestoreAuleTest {

    private static final String CODICE_OK = "F3";
    private static final String NOME_OK = "Aula Informatica";
    private static final String EDIFICIO_OK = "Stecca F";
    private static final int PIANO_OK = 1;
    private static final int CAPIENZA_OK = 120;

    private static final Clock OROLOGIO_FISSO = Clock.fixed(
            Instant.parse("2026-12-08T10:00:00Z"), ZoneOffset.UTC);

    private static Archivio nuovoArchivioVuoto() {
        return new Archivio() {
            private final List<Aula> aule = new ArrayList<>();
            private final List<Prenotazione> prenotazioni = new ArrayList<>();

            @Override
            public void aggiungiAula(Aula aula) {
                aule.add(aula);
            }

            @Override
            public void rimuoviAula(Aula aula) {
                Iterator<Aula> itAule = aule.iterator();
                while (itAule.hasNext()) {
                    Aula a = itAule.next();
                    if (a.equals(aula)) {
                        itAule.remove();
                    }
                }

                Iterator<Prenotazione> itPrenotazioni = prenotazioni.iterator();
                while (itPrenotazioni.hasNext()) {
                    Prenotazione p = itPrenotazioni.next();
                    if (aula.equals(p.getAula())) {
                        itPrenotazioni.remove();
                    }
                }
            }

            @Override
            public Aula cercaAula(String codice) {
                if (codice == null) {
                    return null;
                }
                for (Aula a : aule) {
                    if (a.getCodice().equalsIgnoreCase(codice.trim())) {
                        return a;
                    }
                }
                return null;
            }

            @Override
            public List<Aula> getAule() {
                return Collections.unmodifiableList(aule);
            }

            @Override
            public List<Prenotazione> getPrenotazioni() {
                return Collections.unmodifiableList(prenotazioni);
            }
        };
    }

    private static GestoreAule creaGestoreConAula() throws DatiNonValidiException {
        GestoreAule gestore = new GestoreAule(nuovoArchivioVuoto(), OROLOGIO_FISSO);
        gestore.inserisci(CODICE_OK, NOME_OK, EDIFICIO_OK, PIANO_OK, CAPIENZA_OK);
        return gestore;
    }

    // ==================== INSERIMENTO ====================

    @Test
    public void testInserisciDatiValidi() throws DatiNonValidiException {
        GestoreAule gestore = new GestoreAule(nuovoArchivioVuoto(), OROLOGIO_FISSO);

        Aula inserita = gestore.inserisci("  A101  ", "  Laboratorio 1  ", "  Edificio A  ", 2, 80);

        assertEquals("A101", inserita.getCodice());
        assertEquals("Laboratorio 1", inserita.getNome());
        assertEquals("Edificio A", inserita.getEdificio());
        assertEquals(2, inserita.getPiano());
        assertEquals(80, inserita.getCapienza());
        assertEquals(inserita, gestore.cercaPerCodice("a101"));
    }

    @Test
    public void testInserisciDatiNonValidiODuplicati() throws DatiNonValidiException {
        GestoreAule gestore = creaGestoreConAula();

        DatiNonValidiException duplicato = assertThrows(DatiNonValidiException.class,
                () -> gestore.inserisci("f3", "Altra Aula", "Stecca G", 2, 90));
        assertEquals("codice", duplicato.getCampo());

        DatiNonValidiException nomeVuoto = assertThrows(DatiNonValidiException.class,
                () -> gestore.inserisci("G1", "", "Stecca G", 2, 90));
        assertEquals("nome", nomeVuoto.getCampo());
        assertNull(gestore.cercaPerCodice("G1"));
    }

    // ==================== MODIFICA ====================

    @Test
    public void testModificaDatiValidiAggiornaCampiEMantieneCodice() throws DatiNonValidiException {
        GestoreAule gestore = creaGestoreConAula();
        Aula aula = gestore.cercaPerCodice(CODICE_OK);

        gestore.modifica(aula, "  Aula Magna  ", "  Stecca B  ", 0, 250);

        assertEquals(CODICE_OK, aula.getCodice());
        assertEquals("Aula Magna", aula.getNome());
        assertEquals("Stecca B", aula.getEdificio());
        assertEquals(0, aula.getPiano());
        assertEquals(250, aula.getCapienza());
    }

    @Test
    public void testModificaDatiNonValidiOLasciaStatoInvariato() throws DatiNonValidiException {
        GestoreAule gestore = creaGestoreConAula();
        Aula aula = gestore.cercaPerCodice(CODICE_OK);

        DatiNonValidiException datoErrato = assertThrows(DatiNonValidiException.class,
                () -> gestore.modifica(aula, "Nuovo Nome", "Stecca G", 1, -1));
        assertEquals("capienza", datoErrato.getCampo());
        assertEquals(CAPIENZA_OK, aula.getCapienza());
    }

    // ==================== ELIMINAZIONE E PRENOTAZIONI FUTURE ====================

    @Test
    public void testEliminaValida() throws DatiNonValidiException {
        GestoreAule gestore = creaGestoreConAula();
        Aula aula = gestore.cercaPerCodice(CODICE_OK);

        gestore.elimina(aula);
        assertNull(gestore.cercaPerCodice(CODICE_OK));
    }

    @Test
    public void testContaPrenotazioniFuture() throws DatiNonValidiException {
        GestoreAule gestore = creaGestoreConAula();
        Aula aula = gestore.cercaPerCodice(CODICE_OK);

        assertEquals(0, gestore.contaPrenotazioniFuture(aula));
    }

    // ==================== ELENCO E RICERCHE ====================

    @Test
    public void testElencoOrdinatoPerCodice() throws DatiNonValidiException {
        GestoreAule gestore = new GestoreAule(nuovoArchivioVuoto(), OROLOGIO_FISSO);
        gestore.inserisci("B2", "Aula B", "Edificio 1", 1, 50);
        gestore.inserisci("a1", "Aula A", "Edificio 1", 1, 50);
        gestore.inserisci("C3", "Aula C", "Edificio 1", 1, 50);

        List<Aula> elenco = gestore.elenco();

        assertEquals(3, elenco.size());
        assertEquals("a1", elenco.get(0).getCodice());
        assertEquals("B2", elenco.get(1).getCodice());
        assertEquals("C3", elenco.get(2).getCodice());
    }

    @Test
    public void testRicerchePerNomeECapienza() throws DatiNonValidiException {
        GestoreAule gestore = new GestoreAule(nuovoArchivioVuoto(), OROLOGIO_FISSO);
        gestore.inserisci("A2", "Laboratorio Reti", "Edificio A", 1, 60);
        gestore.inserisci("A1", "Aula Studio", "Edificio A", 0, 90);
        gestore.inserisci("A3", "Laboratorio Chimica", "Edificio B", 2, 200);

        List<Aula> perNome = gestore.cercaPerNome("  LAB  ");
        assertEquals(2, perNome.size());
        assertEquals("A2", perNome.get(0).getCodice());
        assertEquals("A3", perNome.get(1).getCodice());

        assertEquals(3, gestore.cercaPerNome("").size());
        assertEquals(3, gestore.cercaPerNome(null).size());

        List<Aula> perCapienza = gestore.cercaPerCapienza(90);
        assertEquals(2, perCapienza.size());
        assertEquals("A1", perCapienza.get(0).getCodice());
        assertEquals("A3", perCapienza.get(1).getCodice());
    }
}
