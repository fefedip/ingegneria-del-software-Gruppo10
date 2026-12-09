/**
 * @file GestorePrenotazioni.java
 * @brief Classe dei servizi che gestisce le operazioni sulle prenotazioni.
 * @author Francesco Gargiulo (commenti Doxygen)
 */

package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.FasciaOraria;
import it.unisa.gruppo10.modello.Prenotazione;
import it.unisa.gruppo10.modello.SerieRicorrente;
import it.unisa.gruppo10.modello.TipoAttivita;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
* @brief Gestisce le operazioni sulle prenotazioni: ricerca delle aule libere,
 *       inserimento singolo e ricorrente, elenco con filtri, cancellazione e modifica.
 *
 *
 * Il calcolo dei conflitti lo fa ControlloDisponibilita. Qui si controlla
 * anche che le nuove prenotazioni non siano nel passato (verificaFutura),
 * perché la regola vale solo al momento dell'inserimento o della modifica.
 *
 * Archivio, controllo e orologio arrivano dal costruttore: nei test si
 * possono passare un archivio preparato apposta e un orologio fermo.
 *
 * Regola comune a tutti i metodi che modificano l'archivio: se viene lanciata
 * un'eccezione, l'archivio resta invariato.
 *
 * @invariant archivio, controllo e orologio non sono null.
 * @invariant nessuna operazione del gestore lascia nell'archivio due
 *            prenotazioni in conflitto tra loro.
 * @see ControlloDisponibilita
 * @see AnteprimaSerie
 * @see Archivio
 */
public class GestorePrenotazioni {

    private final Archivio archivio; ///< L'archivio su cui lavorare.
    private final ControlloDisponibilita controllo; ///< Il controllo dei conflitti sullo stesso archivio.
    private final Clock orologio; ///< Fornisce data e ora attuali (orologio di sistema o fisso nei test).

    /**
     * @brief Crea il gestore.
     * @param[in] archivio l'archivio su cui lavorare.
     * @param[in] controllo il controllo dei conflitti sullo stesso archivio.
     * @param[in] orologio l'orologio da cui leggere data e ora attuali.
     * @pre i tre parametri non sono null e controllo lavora su archivio.
     * @post il gestore rispetta gli invarianti e lavora sui componenti ricevuti.
     */
    public GestorePrenotazioni(Archivio archivio, ControlloDisponibilita controllo, Clock orologio) {
        if (archivio == null || controllo == null || orologio == null)
            throw new IllegalArgumentException("Parametri null");
        this.archivio = archivio;
        this.controllo = controllo;
        this.orologio = orologio;
    }

    /**
     * @brief Cerca le aule libere in una fascia oraria.
     * @param[in] fascia giorno e orario richiesti.
     * @param[in] capienzaMinima numero minimo di posti; 0 indica nessun filtro.
     * @return le aule senza prenotazioni sovrapposte alla fascia e con capienza
     *         almeno pari a capienzaMinima, ordinate per capienza crescente e,
     *         a parità di capienza, per codice.
     * @pre `fascia != null`
     * @post l'archivio non cambia.
     * @throws DatiNonValidiException se capienzaMinima è negativa.
     */
        public List<Aula> cercaAuleLibere(FasciaOraria fascia, int capienzaMinima) throws DatiNonValidiException {
        if(fascia == null)
            throw new IllegalArgumentException("La fascia oraria non può essere null."); 
        if (capienzaMinima < 0) 
            throw new DatiNonValidiException("capienzaMinima", "La capienza minima non può essere negativa.");
    
        List<Aula> aule = new ArrayList<>();
        for (Aula aula : archivio.getAule()){
            if(aula.getCapienza() >= capienzaMinima){
                boolean occupato = false;
                for (Prenotazione p : archivio.getPrenotazioni()) {
                    if (p.getAula().equals(aula) && p.getFascia().sovrapponeA(fascia)) {
                        occupato = true;
                        break;
                    }
                }
                if(!occupato)
                    aule.add(aula);
            }
        }    
        
        Collections.sort(aule, new Comparator<Aula>() {
        @Override
            public int compare(Aula a1, Aula a2) {
                int cmpCapienza = Integer.compare(a1.getCapienza(), a2.getCapienza());
                if (cmpCapienza != 0) 
                    return cmpCapienza;
                return a1.getCodice().compareToIgnoreCase(a2.getCodice());
            }
        });

        return aule;
    }

    /**
     * @brief Inserisce una prenotazione singola nell'archivio.
     * @param[in] aula aula scelta per la prenotazione.
     * @param[in] docente docente assegnato alla prenotazione.
     * @param[in] tipo tipo di attività.
     * @param[in] denominazione nome dell'attività.
     * @param[in] fascia giorno e orario della prenotazione.
     * @return la prenotazione inserita.
     * @pre `fascia != null`; se aula e docente non sono null, sono presenti
     *      nell'archivio.
     * @post la prenotazione è nell'archivio, è futura e non è in conflitto con
     *       nessun'altra.
     * @throws DatiNonValidiException se data e ora di inizio non sono successive
     *         all'ora attuale oppure se uno dei dati inseriti non è valido
     *         (ad esempio vuoto o null). L'archivio non cambia.
     * @throws ConflittoException se l'aula o il docente sono già impegnati in
     *         una fascia che si sovrappone; contiene i conflitti trovati.
     *         L'archivio non cambia.
     */
    public Prenotazione inserisciSingola(Aula aula, Docente docente, TipoAttivita tipo, String denominazione, FasciaOraria fascia) throws DatiNonValidiException, ConflittoException {
        if(fascia == null)
            throw new IllegalArgumentException("La fascia oraria non può essere nulla.");
        verificaFutura(fascia);

        Prenotazione p = new Prenotazione(aula, docente, tipo, denominazione, fascia, null);

        List<Conflitto> conflitti = controllo.trovaConflitti(p , null);
        if(!conflitti.isEmpty())
            throw new ConflittoException(conflitti);

        archivio.aggiungiPrenotazione(p);
        return p;
    }

    /**
     * @brief Prepara una serie ricorrente generando le occorrenze e dividendole
     *        tra libere e in conflitto, senza modificare l'archivio.
     * @param[in] aula aula scelta per la serie.
     * @param[in] docente docente assegnato alla serie.
     * @param[in] tipo tipo di attività.
     * @param[in] denominazione nome dell'attività.
     * @param[in] oraInizio ora di inizio di ogni occorrenza.
     * @param[in] oraFine ora di fine di ogni occorrenza.
     * @param[in] serie regola di ripetizione della serie.
     * @return l'anteprima con occorrenze libere, conflitti e dati per il riepilogo.
     * @pre `serie != null`; se aula e docente non sono null, sono presenti
     *      nell'archivio.
     * @post l'archivio non cambia; ogni occorrenza dell'anteprima ha come serie
     *       il parametro serie.
     * @throws DatiNonValidiException se gli orari non sono validi, se
     *         un'occorrenza cade nel passato oppure se uno dei dati inseriti
     *         non è valido (ad esempio vuoto o null).
     */
    public AnteprimaSerie preparaSerie(Aula aula, Docente docente, TipoAttivita tipo, String denominazione, LocalTime oraInizio, LocalTime oraFine, SerieRicorrente serie)
            throws DatiNonValidiException {
        if (serie == null)
            throw new IllegalArgumentException("La serie ricorrente non può essere null.");

        List<Prenotazione> libere = new ArrayList<>();
        List<Conflitto> conflitti = new ArrayList<>();

        for (LocalDate data : serie.generaDate()) {
            FasciaOraria fascia = new FasciaOraria(data, oraInizio, oraFine);
            verificaFutura(fascia);

            Prenotazione candidata = new Prenotazione(aula, docente, tipo, denominazione, fascia, serie);
            List<Conflitto> conflittiOccorrenza = controllo.trovaConflitti(candidata, null);

            if (conflittiOccorrenza.isEmpty()) {
                libere.add(candidata);
            } else {
                conflitti.addAll(conflittiOccorrenza);
            }
        }

        return new AnteprimaSerie(serie, libere, conflitti);
    }

    /**
     * @brief Conferma l'inserimento di una serie salvando nell'archivio tutte
     *        le occorrenze libere dell'anteprima.
     * @param[in] anteprima l'anteprima restituita da preparaSerie().
     * @return le occorrenze effettivamente inserite.
     * @pre anteprima proviene da preparaSerie() su questo gestore, l'archivio non
     *      è cambiato nel frattempo e `!anteprima.tutteInConflitto()`.
     * @post tutte le occorrenze libere dell'anteprima sono nell'archivio.
     */
    public List<Prenotazione> confermaSerie(AnteprimaSerie anteprima) {
        if (anteprima == null)
            throw new IllegalArgumentException("L'anteprima non può essere null.");
        if (anteprima.tutteInConflitto())
            throw new IllegalArgumentException("Non ci sono occorrenze libere da confermare.");

        List<Prenotazione> inserite = new ArrayList<>();
        for (Prenotazione p : anteprima.getLibere()) {
            archivio.aggiungiPrenotazione(p);
            inserite.add(p);
        }
        return inserite;    
    }

    /**
     * @brief Restituisce l'elenco delle prenotazioni filtrato per aula, docente e intervallo di date.
     *
     * Se da e a sono entrambe null valgono le seguenti regole di default: senza
     * filtro su aula o docente vengono restituite le prenotazioni di oggi,
     * mentre con un filtro su aula o docente quelle da oggi in poi. Se è
     * specificata solo la data da, vengono restituite le prenotazioni di quel
     * singolo giorno.
     *
     * @param[in] aula filtro per aula, oppure null.
     * @param[in] docente filtro per docente, oppure null.
     * @param[in] da prima data dell'intervallo (compresa), oppure null.
     * @param[in] a ultima data dell'intervallo (compresa), oppure null.
     * @return le prenotazioni che rispettano tutti i filtri, ordinate per data e
     *         ora di inizio.
     * @pre se da e a non sono null, da non è successiva ad a; se a non è null,
     *      anche da non è null.
     * @post l'archivio non cambia.
     */
    public List<Prenotazione> cerca(Aula aula, Docente docente, LocalDate da, LocalDate a) {
        if (da != null && a != null && da.isAfter(a))
            throw new IllegalArgumentException("La data di inizio non può essere successiva a quella di fine.");
        if (a != null && da == null)
            throw new IllegalArgumentException("Se è specificata la data di fine, deve esserlo anche quella di inizio.");

        LocalDate oggi = LocalDate.now(orologio);
        LocalDate inizio;
        LocalDate fine;

        if (da == null && a == null) {
            inizio = oggi;
            if (aula == null && docente == null) {
                fine = oggi;
            } else {
                fine = null;
            }
        } else if (a == null) {
            inizio = da;
            fine = da;
        } else {
            inizio = da;
            fine = a;
        }

        List<Prenotazione> risultato = new ArrayList<>();
        for (Prenotazione p : archivio.getPrenotazioni()) {
            if (aula != null && !p.getAula().equals(aula))
                continue;
            if (docente != null && !p.getDocente().equals(docente))
                continue;

            LocalDate dataP = p.getFascia().getData();
            if (dataP.isBefore(inizio))
                continue;
            if (fine != null && dataP.isAfter(fine))
            continue;

            risultato.add(p);
        }

        Collections.sort(risultato, new Comparator<Prenotazione>() {
            @Override
            public int compare(Prenotazione p1, Prenotazione p2) {
                int cmpData = p1.getFascia().getData().compareTo(p2.getFascia().getData());
                if (cmpData != 0)
                    return cmpData;
                return p1.getFascia().getOraInizio().compareTo(p2.getFascia().getOraInizio());
            }
        });

        return risultato;
    }

    /**
     * @brief Cancella una singola prenotazione, anche se appartiene a una serie.
     * @param[in] p la prenotazione da cancellare.
     * @pre p è presente nell'archivio.
     * @post p non è più nell'archivio; le eventuali altre occorrenze della serie
     *       restano invariate.
     */
    public void cancella(Prenotazione p) {
        if (p == null)
            throw new IllegalArgumentException("La prenotazione non può essere null.");
        if (!archivio.getPrenotazioni().contains(p))
            throw new IllegalArgumentException("La prenotazione non è presente nell'archivio.");

        archivio.rimuoviPrenotazione(p);
    }

    /**
     * @brief Conta le occorrenze future della serie a cui appartiene una prenotazione.
     * @param[in] p un'occorrenza della serie.
     * @return il numero di occorrenze della stessa serie che iniziano dopo
     *         l'ora attuale.
     * @pre p è presente nell'archivio e `p.isOccorrenzaDiSerie()` è true.
     * @post l'archivio non cambia.
     */
    public int contaFutureDellaSerie(Prenotazione p) {
        if (p == null)
            throw new IllegalArgumentException("La prenotazione non può essere null.");
        if (!archivio.getPrenotazioni().contains(p))
            throw new IllegalArgumentException("La prenotazione non è presente nell'archivio.");
        if (!p.isOccorrenzaDiSerie())
            throw new IllegalArgumentException("La prenotazione non appartiene a una serie.");

        int count = 0;
        LocalDate oggi = LocalDate.now(orologio);
        LocalTime oraAttuale = LocalTime.now(orologio);

        for (Prenotazione occorrenza : archivio.getPrenotazioni()) {
            if (occorrenza.isOccorrenzaDiSerie() && occorrenza.getSerie().equals(p.getSerie())) {
                FasciaOraria fascia = occorrenza.getFascia();
                if (fascia.getData().isAfter(oggi) || (fascia.getData().isEqual(oggi) && fascia.getOraInizio().isAfter(oraAttuale))) {
                    count++;
                }
            }
        }

        return count;
    }

    /**
     * @brief Cancella tutte le occorrenze future della serie a cui appartiene una prenotazione.
     * @param[in] p un'occorrenza della serie.
     * @return il numero di occorrenze cancellate.
     * @pre p è presente nell'archivio e `p.isOccorrenzaDiSerie()` è true.
     * @post le occorrenze della serie che iniziavano dopo l'ora attuale non sono
     *       più nell'archivio; quelle già iniziate o concluse restano invariate.
     */
    public int cancellaFutureDellaSerie(Prenotazione p) {
        if (p == null)
            throw new IllegalArgumentException("La prenotazione non può essere null.");
        if (!archivio.getPrenotazioni().contains(p))
            throw new IllegalArgumentException("La prenotazione non è presente nell'archivio.");
        if (!p.isOccorrenzaDiSerie())
            throw new IllegalArgumentException("La prenotazione non appartiene a una serie.");

        LocalDate oggi = LocalDate.now(orologio);
        LocalTime oraAttuale = LocalTime.now(orologio);
        List<Prenotazione> daRimuovere = new ArrayList<>();

        for (Prenotazione occorrenza : archivio.getPrenotazioni()) {
            if (occorrenza.isOccorrenzaDiSerie() && occorrenza.getSerie().equals(p.getSerie())) {
                FasciaOraria fascia = occorrenza.getFascia();
                if (fascia.getData().isAfter(oggi) || (fascia.getData().isEqual(oggi) && fascia.getOraInizio().isAfter(oraAttuale))) {
                    daRimuovere.add(occorrenza);
                }
            }
        }

        for (Prenotazione occorrenza : daRimuovere) {
            archivio.rimuoviPrenotazione(occorrenza);
        }

        return daRimuovere.size();
    }

    /**
     * @brief Modifica una prenotazione futura.
     * @param[inout] p la prenotazione da modificare; alla fine contiene i nuovi dati.
     * @param[in] aula nuova aula.
     * @param[in] docente nuovo docente.
     * @param[in] tipo nuovo tipo di attività.
     * @param[in] denominazione nuova denominazione.
     * @param[in] fascia nuovo giorno e orario.
     * @pre p è presente nell'archivio; `fascia != null`; se aula e docente non
     *      sono null, sono presenti nell'archivio.
     * @post p ha i nuovi dati, resta nella sua serie, è futura e non è in
     *       conflitto con nessun'altra prenotazione.
     * @throws DatiNonValidiException se p non è futura, se la nuova fascia è nel
     *         passato oppure se uno dei dati inseriti non è valido (ad esempio
     *         vuoto o null). L'archivio e p non cambiano.
     * @throws ConflittoException se i nuovi dati sono in conflitto con altre
     *         prenotazioni; p non viene considerata in conflitto con sé stessa.
     *         L'archivio e p non cambiano.
     */
    public void modifica(Prenotazione p, Aula aula, Docente docente, TipoAttivita tipo, String denominazione, FasciaOraria fascia)
            throws DatiNonValidiException, ConflittoException {
        if (p == null)
            throw new IllegalArgumentException("La prenotazione non può essere null.");
        if (!archivio.getPrenotazioni().contains(p))
            throw new IllegalArgumentException("La prenotazione non è presente nell'archivio.");
        if (fascia == null)
            throw new IllegalArgumentException("La fascia oraria non può essere null.");
        if (aula != null && !archivio.getAule().contains(aula))
            throw new IllegalArgumentException("L'aula non è presente nell'archivio.");
        if (docente != null && !archivio.getDocenti().contains(docente))
            throw new IllegalArgumentException("Il docente non è presente nell'archivio.");

        verificaFutura(p.getFascia());
        verificaFutura(fascia);

        Prenotazione candidata = new Prenotazione(aula, docente, tipo, denominazione, fascia, p.getSerie());

        List<Conflitto> conflitti = controllo.trovaConflitti(candidata, p);
        if (!conflitti.isEmpty()) {
            throw new ConflittoException(conflitti);
        }

        p.modifica(aula, docente, tipo, denominazione, fascia);
    }

    /**
     * @brief Controlla che una fascia oraria inizi dopo l'ora attuale.
     * @param[in] fascia la fascia da controllare.
     * @throws DatiNonValidiException se data e ora di inizio non sono
     *         successive all'ora attuale.
     */
    private void verificaFutura(FasciaOraria fascia) throws DatiNonValidiException {
        LocalDate oggi = LocalDate.now(orologio);
        LocalTime oraAttuale = LocalTime.now(orologio);

        if (fascia.getData().isBefore(oggi) || (fascia.getData().isEqual(oggi) && !fascia.getOraInizio().isAfter(oraAttuale))) {
                throw new DatiNonValidiException("fascia", "La fascia oraria deve iniziare dopo l'ora attuale.");
        }
    }
}
