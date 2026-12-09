/**
 * @file ServizioArchivioTest.java
 * @brief Suite di test JUnit 5 per la classe ServizioArchivio.
 * @author Luca Fruncillo
 */

package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.FasciaOraria;
import it.unisa.gruppo10.modello.Prenotazione;
import it.unisa.gruppo10.modello.TipoAttivita;
import it.unisa.gruppo10.persistenza.ArchivioCorrottoException;
import it.unisa.gruppo10.persistenza.PersistenzaArchivio;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ServizioArchivioTest {

    private PersistenzaFinta persistenza;
    private ServizioArchivio servizio;

    private static class PersistenzaFinta implements PersistenzaArchivio {

        private Archivio dati;
        private boolean corrotto;
        private boolean erroreScrittura;

        public void impostaArchivioEsistente(Archivio archivio) {
            this.dati = archivio;
            this.corrotto = false;
        }

        public void impostaFileCorrotto() {
            this.dati = null;
            this.corrotto = true;
        }

        public void impostaErroreScrittura(boolean erroreScrittura) {
            this.erroreScrittura = erroreScrittura;
        }

        @Override
        public boolean esiste() {
            return dati != null || corrotto;
        }

        @Override
        public Archivio carica() throws ArchivioCorrottoException {
            if (corrotto) {
                throw new ArchivioCorrottoException("File di archivio danneggiato", null);
            }
            return dati;
        }

        @Override
        public void salva(Archivio archivio) throws IOException {
            if (erroreScrittura) {
                throw new IOException("Errore simulato durante il salvataggio");
            }
            this.dati = archivio;
            this.corrotto = false;
        }
    }

    @BeforeEach
    public void setUp() {
        persistenza = new PersistenzaFinta();
        servizio = new ServizioArchivio(persistenza);
    }

    // Stato iniziale prima del caricamento
    @Test
    public void testStatoInizialePrimaDiCarica() {
        assertNull(servizio.getArchivio());
        assertFalse(servizio.isFileOriginaleCorrotto());
    }

    // Caricamento dell'archivio (primo avvio, file valido, file corrotto)
    @Test
    public void testCaricaPrimoAvvioFileNonEsistente() {
        Archivio caricato = servizio.carica();

        assertNotNull(caricato);
        assertSame(caricato, servizio.getArchivio());
        assertTrue(caricato.getAule().isEmpty());
        assertTrue(caricato.getDocenti().isEmpty());
        assertTrue(caricato.getPrenotazioni().isEmpty());
        assertFalse(servizio.isFileOriginaleCorrotto());
    }

    @Test
    public void testCaricaArchivioEsistenteValido() throws Exception {
        Archivio esistente = new Archivio();
        Aula aula = new Aula("F3", "Aula F3", "Edificio F", 0, 120);
        Docente docente = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        FasciaOraria fascia = new FasciaOraria(LocalDate.of(2026, 12, 14), LocalTime.of(9, 30), LocalTime.of(11, 30));
        Prenotazione prenotazione = new Prenotazione(aula, docente, TipoAttivita.LEZIONE, "Ingegneria del Software", fascia, null);

        esistente.aggiungiAula(aula);
        esistente.aggiungiDocente(docente);
        esistente.aggiungiPrenotazione(prenotazione);
        persistenza.impostaArchivioEsistente(esistente);

        Archivio caricato = servizio.carica();

        assertSame(esistente, caricato);
        assertSame(caricato, servizio.getArchivio());
        assertEquals(1, caricato.getAule().size());
        assertEquals(aula, caricato.cercaAula("F3"));
        assertEquals(1, caricato.getDocenti().size());
        assertEquals(docente, caricato.cercaDocente("mario.rossi@unisa.it"));
        assertEquals(1, caricato.getPrenotazioni().size());
        assertSame(prenotazione, caricato.getPrenotazioni().get(0));
        assertFalse(servizio.isFileOriginaleCorrotto());
    }

    @Test
    public void testCaricaFileCorrotto() {
        persistenza.impostaFileCorrotto();

        Archivio caricato = assertDoesNotThrow(() -> servizio.carica());

        assertNotNull(caricato);
        assertSame(caricato, servizio.getArchivio());
        assertTrue(caricato.getAule().isEmpty());
        assertTrue(caricato.getDocenti().isEmpty());
        assertTrue(caricato.getPrenotazioni().isEmpty());
        assertTrue(servizio.isFileOriginaleCorrotto());
    }

    // Conferma sovrascrittura
    @Test
    public void testConfermaSovrascrittura() {
        persistenza.impostaFileCorrotto();
        servizio.carica();
        assertTrue(servizio.isFileOriginaleCorrotto());

        servizio.confermaSovrascrittura();

        assertFalse(servizio.isFileOriginaleCorrotto());
    }

    // Salvataggio dell'archivio (riuscito ed errore di I/O)
    @Test
    public void testSalvaArchivioRiuscito() throws Exception {
        Archivio archivio = servizio.carica();
        Aula aula = new Aula("A1", "Aula A1", "Edificio A", 1, 80);
        Docente docente = new Docente("luigi.verdi@unisa.it", "Luigi", "Verdi");
        FasciaOraria fascia = new FasciaOraria(LocalDate.of(2026, 12, 15), LocalTime.of(14, 30), LocalTime.of(16, 30));
        Prenotazione prenotazione = new Prenotazione(aula, docente, TipoAttivita.ESAME, "Appello OOP", fascia, null);

        archivio.aggiungiAula(aula);
        archivio.aggiungiDocente(docente);
        archivio.aggiungiPrenotazione(prenotazione);

        servizio.salva();

        assertTrue(persistenza.esiste());
        ServizioArchivio nuovoServizio = new ServizioArchivio(persistenza);
        Archivio ricaricato = nuovoServizio.carica();
        assertEquals(1, ricaricato.getAule().size());
        assertEquals(aula, ricaricato.cercaAula("A1"));
        assertEquals(1, ricaricato.getDocenti().size());
        assertEquals(docente, ricaricato.cercaDocente("luigi.verdi@unisa.it"));
        assertEquals(1, ricaricato.getPrenotazioni().size());
        assertSame(prenotazione, ricaricato.getPrenotazioni().get(0));
    }

    @Test
    public void testSalvaPropagaIOExceptionEMantieneDatiInMemoria() throws Exception {
        Archivio archivio = servizio.carica();
        Aula aula = new Aula("B2", "Aula B2", "Edificio B", 2, 60);
        archivio.aggiungiAula(aula);
        persistenza.impostaErroreScrittura(true);

        assertThrows(IOException.class, () -> servizio.salva());
        assertEquals(1, servizio.getArchivio().getAule().size());
        assertEquals(aula, servizio.getArchivio().cercaAula("B2"));
    }

    @Test
    public void testSalvaDopoConfermaSovrascrittura() throws Exception {
        persistenza.impostaFileCorrotto();
        Archivio archivio = servizio.carica();
        Aula aula = new Aula("C3", "Aula C3", "Edificio C", 0, 50);
        archivio.aggiungiAula(aula);

        servizio.confermaSovrascrittura();
        servizio.salva();

        assertFalse(servizio.isFileOriginaleCorrotto());
        ServizioArchivio nuovoServizio = new ServizioArchivio(persistenza);
        Archivio ricaricato = nuovoServizio.carica();
        assertEquals(1, ricaricato.getAule().size());
        assertEquals(aula, ricaricato.cercaAula("C3"));
    }
}