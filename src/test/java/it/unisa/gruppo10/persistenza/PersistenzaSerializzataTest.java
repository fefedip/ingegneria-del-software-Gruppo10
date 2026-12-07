/**
 * @file PersistenzaSerializzataTest.java
 * @brief Test JUnit della classe PersistenzaSerializzata.
 * @author Luca Fruncillo
 */

package it.unisa.gruppo10.persistenza;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.FasciaOraria;
import it.unisa.gruppo10.modello.Prenotazione;
import it.unisa.gruppo10.modello.TipoAttivita;

public class PersistenzaSerializzataTest {
    
   @TempDir
    Path tempDir; //crea una cartella temporanea isolata per ogni metodo @Test e la cancella in automatico alla fine

   @Test
    void testCostruttoreFileNull() {
        assertThrows(IllegalArgumentException.class, () -> new PersistenzaSerializzata(null));
    }

    @Test
    void testEsisteFileInesistente() {
        File fileInesistente = tempDir.resolve("archivio_mancante.dat").toFile();
        PersistenzaSerializzata persistenza = new PersistenzaSerializzata(fileInesistente);

        assertFalse(persistenza.esiste());
    }

    @Test
    void testEsisteSuDirectory() {
        PersistenzaSerializzata persistenza = new PersistenzaSerializzata(tempDir.toFile());

        assertFalse(persistenza.esiste());
    }

    @Test
    void testSalvaArchivioNull() {
        File fileArchivio = tempDir.resolve("archivio.dat").toFile();
        PersistenzaSerializzata persistenza = new PersistenzaSerializzata(fileArchivio);

        assertThrows(IllegalArgumentException.class, () -> persistenza.salva(null));
    }

    @Test
    void testSalvaECaricaArchivioVuoto() throws Exception {
        File fileArchivio = tempDir.resolve("archivio_vuoto.dat").toFile();
        PersistenzaSerializzata persistenza = new PersistenzaSerializzata(fileArchivio);
        Archivio originale = new Archivio();

        persistenza.salva(originale);

        assertTrue(persistenza.esiste());
        Archivio caricato = persistenza.carica();
        assertNotNull(caricato);
        assertTrue(caricato.getAule().isEmpty());
        assertTrue(caricato.getDocenti().isEmpty());
        assertTrue(caricato.getPrenotazioni().isEmpty());
    }

    @Test
    void testSalvaECaricaArchivioConDatiERelazioni() throws Exception {
        File fileArchivio = tempDir.resolve("archivio_completo.dat").toFile();
        PersistenzaSerializzata persistenza = new PersistenzaSerializzata(fileArchivio);

        Archivio originale = new Archivio();
        Aula aula = new Aula("F3", "Aula F3", "Edificio F", 1, 120);
        Docente docente = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        FasciaOraria fascia = new FasciaOraria(
                LocalDate.of(2026, 12, 14),
                LocalTime.of(9, 30),
                LocalTime.of(11, 30));
        Prenotazione prenotazione = new Prenotazione(
                aula, docente, TipoAttivita.LEZIONE, "Ingegneria del Software", fascia, null);

        originale.aggiungiAula(aula);
        originale.aggiungiDocente(docente);
        originale.aggiungiPrenotazione(prenotazione);

        persistenza.salva(originale);
        Archivio caricato = persistenza.carica();

        assertNotNull(caricato);
        assertEquals(1, caricato.getAule().size());
        assertEquals(1, caricato.getDocenti().size());
        assertEquals(1, caricato.getPrenotazioni().size());

        Aula aulaCaricata = caricato.cercaAula("F3");
        Docente docenteCaricato = caricato.cercaDocente("mario.rossi@unisa.it");
        Prenotazione prenCaricata = caricato.getPrenotazioni().get(0);

        assertNotNull(aulaCaricata);
        assertNotNull(docenteCaricato);
        assertSame(aulaCaricata, prenCaricata.getAula());
        assertSame(docenteCaricato, prenCaricata.getDocente());
    }

    @Test
    void testSalvaCreaDirectoryMancanti() throws Exception {
        File fileInSottocartella = tempDir.resolve("cartella_utente/dati/archivio.dat").toFile();
        PersistenzaSerializzata persistenza = new PersistenzaSerializzata(fileInSottocartella);

        persistenza.salva(new Archivio());

        assertTrue(persistenza.esiste());
        assertNotNull(persistenza.carica());
    }

    @Test
    void testCaricaFileInesistenteLanciaEccezione() {
        File fileInesistente = tempDir.resolve("inesistente.dat").toFile();
        PersistenzaSerializzata persistenza = new PersistenzaSerializzata(fileInesistente);

        ArchivioCorrottoException ex = assertThrows(
                ArchivioCorrottoException.class, persistenza::carica);
        assertNotNull(ex.getCause());
    }

    @Test
    void testCaricaFileCorrottoLanciaEccezione() throws Exception {
    File fileCorrotto = tempDir.resolve("corrotto.dat").toFile();
    Files.write(fileCorrotto.toPath(), "dati casuali danneggiati".getBytes(StandardCharsets.UTF_8));
    PersistenzaSerializzata persistenza = new PersistenzaSerializzata(fileCorrotto);

    ArchivioCorrottoException ex = assertThrows(
            ArchivioCorrottoException.class, persistenza::carica);
    assertNotNull(ex.getCause());
    System.gc();
    }

    @Test
    void testSalvaSuDirectoryLanciaIOException() {
        PersistenzaSerializzata persistenza = new PersistenzaSerializzata(tempDir.toFile());

        assertThrows(IOException.class, () -> persistenza.salva(new Archivio()));
    }



}
