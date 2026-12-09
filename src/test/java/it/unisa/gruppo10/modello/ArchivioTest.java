/**
 * @file ArchivioTest.java
 * @brief Test per la classe Archivio.
 * @author Luca Fruncillo
 */

package it.unisa.gruppo10.modello;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ArchivioTest {

    private Archivio archivio;

    @BeforeEach
    public void setUp() {
        archivio = new Archivio();
    }

    @Test
    public void testArchivioAppenaCreatoEVuoto() {
        assertTrue(archivio.getAule().isEmpty());
        assertTrue(archivio.getDocenti().isEmpty());
        assertTrue(archivio.getPrenotazioni().isEmpty());
    }

    @Test
    public void testGetterRestituisconoListeNonModificabili() throws DatiNonValidiException {
        Aula aula = creaAula("F3");
        Docente docente = creaDocente("m.rossi@unisa.it");
        archivio.aggiungiAula(aula);
        archivio.aggiungiDocente(docente);
        Prenotazione p = creaPrenotazione(aula, docente, 9);
        archivio.aggiungiPrenotazione(p);

        assertThrows(UnsupportedOperationException.class, () -> archivio.getAule().clear());
        assertThrows(UnsupportedOperationException.class, () -> archivio.getDocenti().clear());
        assertThrows(UnsupportedOperationException.class, () -> archivio.getPrenotazioni().clear());
    }

    //test aule
    @Test
    public void testAggiungiECercaAula() throws DatiNonValidiException {
        Aula aula = creaAula("F3");

        archivio.aggiungiAula(aula);

        assertEquals(1, archivio.getAule().size());
        assertEquals(aula, archivio.cercaAula("F3"));
        assertEquals(aula, archivio.cercaAula("f3"));
        assertNull(archivio.cercaAula("INESISTENTE"));
        assertNull(archivio.cercaAula(null));
    }

    @Test
    public void testAggiungiAulaDuplicataLanciaEccezione() throws DatiNonValidiException {
        archivio.aggiungiAula(creaAula("F3"));
        Aula duplicata = creaAula("f3");

        DatiNonValidiException ex = assertThrows(
            DatiNonValidiException.class,
            () -> archivio.aggiungiAula(duplicata)
        );

        assertEquals("codice", ex.getCampo());
        assertEquals(1, archivio.getAule().size());
    }

    @Test
    public void testAggiungiAulaNullLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> archivio.aggiungiAula(null));
    }

    @Test
    public void testRimuoviAulaRimuoveAncheLeSuePrenotazioni() throws DatiNonValidiException {
        Aula aulaDaRimuovere = creaAula("F3");
        Aula altraAula = creaAula("P4");
        Docente docente = creaDocente("m.rossi@unisa.it");

        archivio.aggiungiAula(aulaDaRimuovere);
        archivio.aggiungiAula(altraAula);
        archivio.aggiungiDocente(docente);

        Prenotazione p1 = creaPrenotazione(aulaDaRimuovere, docente, 9);
        Prenotazione p2 = creaPrenotazione(altraAula, docente, 11);
        archivio.aggiungiPrenotazione(p1);
        archivio.aggiungiPrenotazione(p2);

        archivio.rimuoviAula(aulaDaRimuovere);

        assertNull(archivio.cercaAula("F3"));
        assertEquals(1, archivio.getAule().size());
        assertEquals(1, archivio.getPrenotazioni().size());
        assertTrue(archivio.getPrenotazioni().contains(p2));
    }

    @Test
    public void testRimuoviAulaNullLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> archivio.rimuoviAula(null));
    }

    //test docenti
    @Test
    public void testAggiungiECercaDocente() throws DatiNonValidiException {
        Docente docente = creaDocente("m.rossi@unisa.it");

        archivio.aggiungiDocente(docente);

        assertEquals(1, archivio.getDocenti().size());
        assertEquals(docente, archivio.cercaDocente("m.rossi@unisa.it"));
        assertEquals(docente, archivio.cercaDocente("M.ROSSI@UNISA.IT"));
        assertNull(archivio.cercaDocente("nessuno@unisa.it"));
        assertNull(archivio.cercaDocente(null));
    }

    @Test
    public void testAggiungiDocenteDuplicatoLanciaEccezione() throws DatiNonValidiException {
        archivio.aggiungiDocente(creaDocente("m.rossi@unisa.it"));
        Docente duplicato = creaDocente("M.ROSSI@UNISA.IT");

        DatiNonValidiException ex = assertThrows(
            DatiNonValidiException.class,
            () -> archivio.aggiungiDocente(duplicato)
        );

        assertEquals("email", ex.getCampo());
        assertEquals(1, archivio.getDocenti().size());
    }

    @Test
    public void testAggiungiDocenteNullLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> archivio.aggiungiDocente(null));
    }

    @Test
    public void testRimuoviDocenteRimuoveAncheLeSuePrenotazioni() throws DatiNonValidiException {
        Aula aula = creaAula("F3");
        Docente docenteDaRimuovere = creaDocente("m.rossi@unisa.it");
        Docente altroDocente = creaDocente("l.bianchi@unisa.it");

        archivio.aggiungiAula(aula);
        archivio.aggiungiDocente(docenteDaRimuovere);
        archivio.aggiungiDocente(altroDocente);

        Prenotazione p1 = creaPrenotazione(aula, docenteDaRimuovere, 9);
        Prenotazione p2 = creaPrenotazione(aula, altroDocente, 11);
        archivio.aggiungiPrenotazione(p1);
        archivio.aggiungiPrenotazione(p2);

        archivio.rimuoviDocente(docenteDaRimuovere);

        assertNull(archivio.cercaDocente("m.rossi@unisa.it"));
        assertEquals(1, archivio.getDocenti().size());
        assertEquals(1, archivio.getPrenotazioni().size());
        assertTrue(archivio.getPrenotazioni().contains(p2));
    }

    @Test
    public void testRimuoviDocenteNullLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> archivio.rimuoviDocente(null));
    }

    //test prenotazioni
    @Test
    public void testAggiungiERimuoviSingolaPrenotazione() throws DatiNonValidiException {
        Aula aula = creaAula("F3");
        Docente docente = creaDocente("m.rossi@unisa.it");
        archivio.aggiungiAula(aula);
        archivio.aggiungiDocente(docente);

        Prenotazione primaOccorrenza = creaPrenotazione(aula, docente, 9);
        Prenotazione secondaOccorrenza = creaPrenotazione(aula, docente, 11);

        archivio.aggiungiPrenotazione(primaOccorrenza);
        archivio.aggiungiPrenotazione(secondaOccorrenza);
        assertEquals(2, archivio.getPrenotazioni().size());

        archivio.rimuoviPrenotazione(primaOccorrenza);

        assertEquals(1, archivio.getPrenotazioni().size());
        assertFalse(archivio.getPrenotazioni().contains(primaOccorrenza));
        assertTrue(archivio.getPrenotazioni().contains(secondaOccorrenza));
    }

    @Test
    public void testAggiungiPrenotazionePrecondizioniViolate() throws DatiNonValidiException {
        Aula aulaInArchivio = creaAula("F3");
        Aula aulaEsterna = creaAula("P9");
        Docente docenteInArchivio = creaDocente("m.rossi@unisa.it");
        Docente docenteEsterno = creaDocente("esterno@unisa.it");

        archivio.aggiungiAula(aulaInArchivio);
        archivio.aggiungiDocente(docenteInArchivio);

        Prenotazione valida = creaPrenotazione(aulaInArchivio, docenteInArchivio, 9);
        archivio.aggiungiPrenotazione(valida);

        // 1. Prenotazione null
        assertThrows(IllegalArgumentException.class, () -> archivio.aggiungiPrenotazione(null));

        // 2. Stessa istanza già presente
        assertThrows(IllegalArgumentException.class, () -> archivio.aggiungiPrenotazione(valida));

        // 3. Aula non presente in archivio
        Prenotazione conAulaEsterna = creaPrenotazione(aulaEsterna, docenteInArchivio, 11);
        assertThrows(IllegalArgumentException.class, () -> archivio.aggiungiPrenotazione(conAulaEsterna));

        // 4. Docente non presente in archivio
        Prenotazione conDocenteEsterno = creaPrenotazione(aulaInArchivio, docenteEsterno, 13);
        assertThrows(IllegalArgumentException.class, () -> archivio.aggiungiPrenotazione(conDocenteEsterno));
    }

    @Test
    public void testRimuoviPrenotazioneNullLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> archivio.rimuoviPrenotazione(null));
    }


    // metodi di supporto per creare gli oggetti di prova
    private Aula creaAula(String codice) throws DatiNonValidiException {
        return new Aula(codice, "Aula " + codice, "Edificio F", 1, 100);
    }

    private Docente creaDocente(String email) throws DatiNonValidiException {
        return new Docente(email, "Mario", "Rossi");
    }

    private Prenotazione creaPrenotazione(Aula aula, Docente docente, int oraInizio) throws DatiNonValidiException {
        FasciaOraria fascia = new FasciaOraria(
            LocalDate.of(2026, 12, 15),
            LocalTime.of(oraInizio, 30),
            LocalTime.of(oraInizio + 2, 30)
        );
        return new Prenotazione(
            aula,
            docente,
            TipoAttivita.values()[0],
            "Ingegneria del Software",
            fascia,
            null
        );
    }
}