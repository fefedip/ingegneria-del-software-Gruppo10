/**
 * @file GestorePrenotazioniTest.java
 * @brief Test JUnit della classe GestorePrenotazioni.
 * @author Francesco Gargiulo
 */

package it.unisa.gruppo10.servizi;

import static org.junit.jupiter.api.Assertions.*;

import it.unisa.gruppo10.modello.*;
import java.time.*;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GestorePrenotazioniTest {

    private Archivio archivio;
    private ControlloDisponibilita controllo;
    private Clock orologioFisso;
    private GestorePrenotazioni gestore;

    private Aula aulaA1;
    private Aula aulaB2;
    private Docente docenteRossi;
    private Docente docenteBianchi;

    @BeforeEach
    public void setUp() throws Exception {
        Instant istanteFisso = LocalDateTime.of(2026, 12, 10, 10, 30).atZone(ZoneId.systemDefault()).toInstant();
        orologioFisso = Clock.fixed(istanteFisso, ZoneId.systemDefault()); // Imposto orologio fisso per i test

        archivio = new Archivio();
        controllo = new ControlloDisponibilita(archivio);
        gestore = new GestorePrenotazioni(archivio, controllo, orologioFisso);

        aulaA1 = new Aula("A1", "Aula A1", "Edificio F", 1, 50);
        aulaB2 = new Aula("B2", "Aula B2", "Edificio F", 2, 100);
        archivio.aggiungiAula(aulaA1);
        archivio.aggiungiAula(aulaB2);

        docenteRossi = new Docente("m.rossi@unisa.it", "Mario", "Rossi");
        docenteBianchi = new Docente("l.bianchi@unisa.it", "Luigi", "Bianchi");
        archivio.aggiungiDocente(docenteRossi);
        archivio.aggiungiDocente(docenteBianchi);
    }

    @Test
    public void testCercaAuleLibere() throws Exception {
        FasciaOraria fascia = new FasciaOraria(LocalDate.of(2026, 12, 11), LocalTime.of(9, 30), LocalTime.of(11, 30));

        List<Aula> tutte = gestore.cercaAuleLibere(fascia, 0);
        assertEquals(2, tutte.size());
        assertEquals(aulaA1, tutte.get(0));
        assertEquals(aulaB2, tutte.get(1));

        List<Aula> grandi = gestore.cercaAuleLibere(fascia, 80);
        assertEquals(1, grandi.size());
        assertEquals(aulaB2, grandi.get(0));

        assertThrows(DatiNonValidiException.class, () -> gestore.cercaAuleLibere(fascia, -1));
    }

    @Test
    public void testInserisciSingolaValidaEConflitto() throws Exception {
        FasciaOraria fascia = new FasciaOraria(LocalDate.of(2026, 12, 11), LocalTime.of(9, 30), LocalTime.of(11, 30));

        Prenotazione p = gestore.inserisciSingola(aulaA1, docenteRossi, TipoAttivita.LEZIONE, "Ingegneria del Software", fascia);
        assertTrue(archivio.getPrenotazioni().contains(p));

        assertThrows(ConflittoException.class, () -> gestore.inserisciSingola(aulaA1, docenteBianchi, TipoAttivita.LEZIONE, "Analisi", fascia));

        FasciaOraria fasciaPassata = new FasciaOraria(LocalDate.of(2026, 12, 10), LocalTime.of(8, 30), LocalTime.of(9, 30));
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciSingola(aulaB2, docenteBianchi, TipoAttivita.ESAME, "Esame", fasciaPassata));
    }

    @Test
    public void testCercaAuleLibereCasiLimite() throws Exception {
        Aula aulaC3 = new Aula("C3", "Aula C3", "Edificio F", 3, 50);
        archivio.aggiungiAula(aulaC3);

        FasciaOraria fascia = new FasciaOraria(LocalDate.of(2026, 12, 11), LocalTime.of(9, 30), LocalTime.of(11, 30));
        gestore.inserisciSingola(aulaA1, docenteRossi, TipoAttivita.LEZIONE, "Occupata", fascia);

        List<Aula> libere = gestore.cercaAuleLibere(fascia, 0);
        assertEquals(2, libere.size());
        assertEquals(aulaC3, libere.get(0));
        assertEquals(aulaB2, libere.get(1));
    }

    @Test
    public void testPreparaEConfermaSerie() throws Exception {

        SerieRicorrente serie = new SerieRicorrente(LocalDate.of(2026, 12, 11), LocalDate.of(2026, 12, 18), java.util.Collections.singleton(DayOfWeek.FRIDAY));

        FasciaOraria primoVenerdi = new FasciaOraria(LocalDate.of(2026, 12, 11), LocalTime.of(9, 30), LocalTime.of(11, 30));
        gestore.inserisciSingola(aulaA1, docenteBianchi, TipoAttivita.LEZIONE, "Conflitto", primoVenerdi);

        AnteprimaSerie anteprima = gestore.preparaSerie(aulaA1, docenteRossi, TipoAttivita.LEZIONE, "Reti", LocalTime.of(9, 30), LocalTime.of(11, 30), serie);

        assertEquals(1, anteprima.getLibere().size());
        assertEquals(1, anteprima.getConflitti().size());
        assertFalse(anteprima.tutteInConflitto());

        List<Prenotazione> inserite = gestore.confermaSerie(anteprima);
        assertEquals(1, inserite.size());
        assertEquals(serie, inserite.get(0).getSerie());
    }

    @Test
    public void testCercaTuttiIFiltri() throws Exception {
        LocalDate oggi = LocalDate.of(2026, 12, 10);
        LocalDate domani = LocalDate.of(2026, 12, 11);
        LocalDate dopodomani = LocalDate.of(2026, 12, 14);

        Prenotazione pOggi = gestore.inserisciSingola(aulaA1, docenteRossi, TipoAttivita.LEZIONE, "Oggi", new FasciaOraria(oggi, LocalTime.of(11, 30), LocalTime.of(13, 30)));
        Prenotazione pDomani = gestore.inserisciSingola(aulaB2, docenteBianchi, TipoAttivita.LEZIONE, "Domani", new FasciaOraria(domani, LocalTime.of(9, 30), LocalTime.of(11, 30)));
        Prenotazione pDopodomani = gestore.inserisciSingola(aulaA1, docenteRossi, TipoAttivita.ESAME, "Dopodomani", new FasciaOraria(dopodomani, LocalTime.of(9, 30), LocalTime.of(11, 30)));

        assertEquals(java.util.Collections.singletonList(pOggi), gestore.cerca(null, null, null, null));

        List<Prenotazione> daOggiAulaA1 = gestore.cerca(aulaA1, null, null, null);
        assertEquals(2, daOggiAulaA1.size());
        assertEquals(pOggi, daOggiAulaA1.get(0));
        assertEquals(pDopodomani, daOggiAulaA1.get(1));

        assertEquals(java.util.Collections.singletonList(pDomani), gestore.cerca(null, null, domani, null));

        assertEquals(2, gestore.cerca(null, null, oggi, domani).size());
    }

    @Test
    public void testCancellaESerieFuture() throws Exception {
        FasciaOraria fasciaSingola = new FasciaOraria(LocalDate.of(2026, 12, 11), LocalTime.of(9, 30), LocalTime.of(11, 30));
        Prenotazione singola = gestore.inserisciSingola(aulaA1, docenteRossi, TipoAttivita.LEZIONE, "Singola", fasciaSingola);

        gestore.cancella(singola);
        assertFalse(archivio.getPrenotazioni().contains(singola));

        SerieRicorrente serie = new SerieRicorrente(LocalDate.of(2026, 12, 11), LocalDate.of(2026, 12, 25), java.util.Collections.singleton(DayOfWeek.FRIDAY));
        AnteprimaSerie anteprima = gestore.preparaSerie(aulaB2, docenteBianchi, TipoAttivita.LEZIONE, "Serie", LocalTime.of(14, 30), LocalTime.of(16, 30), serie);
        List<Prenotazione> occorrenze = gestore.confermaSerie(anteprima);

        assertEquals(3, gestore.contaFutureDellaSerie(occorrenze.get(0)));

        gestore.cancella(occorrenze.get(0));
        assertEquals(2, gestore.contaFutureDellaSerie(occorrenze.get(1)));

        assertEquals(2, gestore.cancellaFutureDellaSerie(occorrenze.get(1)));
        assertTrue(archivio.getPrenotazioni().isEmpty());
    }

    @Test
    public void testModificaCompleto() throws Exception {
        FasciaOraria f1 = new FasciaOraria(LocalDate.of(2026, 12, 11), LocalTime.of(9, 30), LocalTime.of(11, 30));
        FasciaOraria f2 = new FasciaOraria(LocalDate.of(2026, 12, 11), LocalTime.of(11, 30), LocalTime.of(13, 30));
        FasciaOraria fPassata = new FasciaOraria(LocalDate.of(2026, 12, 10), LocalTime.of(8, 30), LocalTime.of(9, 30));

        Prenotazione p1 = gestore.inserisciSingola(aulaA1, docenteRossi, TipoAttivita.LEZIONE, "Corso 1", f1);
        Prenotazione p2 = gestore.inserisciSingola(aulaB2, docenteBianchi, TipoAttivita.LEZIONE, "Corso 2", f2);

        gestore.modifica(p1, aulaA1, docenteRossi, TipoAttivita.SEMINARIO, "Seminario", f2);
        assertEquals("Seminario", p1.getDenominazione());
        assertEquals(TipoAttivita.SEMINARIO, p1.getTipo());
        assertEquals(f2, p1.getFascia());

        assertThrows(ConflittoException.class, () -> gestore.modifica(p1, aulaB2, docenteRossi, TipoAttivita.SEMINARIO, "Altro", f2));
        assertEquals(aulaA1, p1.getAula());

        assertThrows(DatiNonValidiException.class, () -> gestore.modifica(p1, aulaA1, docenteRossi, TipoAttivita.SEMINARIO, "Seminario", fPassata));
        assertEquals(f2, p1.getFascia());
    }
}