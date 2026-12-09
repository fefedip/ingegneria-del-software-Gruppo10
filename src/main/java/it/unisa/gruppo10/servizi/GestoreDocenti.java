/**
 * @file GestoreDocenti.java
 * @brief Classe dei servizi che gestisce le operazioni sui docenti.
 * @author Francesco Gargiulo (commenti Doxygen)
 * @author Giada Primavera (implementazione classe)
 */
package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import it.unisa.gruppo10.modello.Docente;
import it.unisa.gruppo10.modello.Prenotazione;
import java.time.*;
import java.util.*;

/**
 * @brief Le operazioni sui docenti: inserimento, modifica, eliminazione, elenco e ricerche.
 *
 * Stessa struttura di GestoreAule, con i dati e gli ordinamenti dei docenti.
 *
 * @invariant archivio e orologio non sono null.
 * @see GestoreAule
 * @see Archivio
 */
public class GestoreDocenti {

    private final Archivio archivio; ///< L'archivio su cui lavorare.
    private final Clock orologio; ///< Serve per contare le prenotazioni future prima dell'eliminazione.

    /**
     * @brief Crea il gestore.
     * @param[in] archivio l'archivio su cui lavorare.
     * @param[in] orologio l'orologio da cui leggere data e ora attuali.
     * @pre `archivio != null && orologio != null` archivio e orologio non sono
     *      null.
     * @post il gestore rispetta l'invariante e lavora su archivio e orologio
     *       ricevuti.
     */
    public GestoreDocenti(Archivio archivio, Clock orologio) {
        this.archivio = archivio;
        this.orologio = orologio;
    }

    /**
     * @brief Inserisce un nuovo docente.
     * @param[in] email e-mail istituzionale.
     * @param[in] nome nome.
     * @param[in] cognome cognome.
     * @return il docente inserito.
     * @post `cercaPerEmail(r.getEmail()) == r` dove r è il docente restituito:
     *       il docente è nell'archivio.
     * @throws DatiNonValidiException se uno dei dati inseriti non è valido,
     *         ad esempio vuoto o con e-mail non nel formato corretto, oppure
     *         se esiste già un docente con la stessa e-mail. L'archivio non cambia.
     */
    public Docente inserisci(String email, String nome, String cognome) throws DatiNonValidiException {
        Docente r= new Docente(email, nome, cognome);
        if(cercaPerEmail(r.getEmail())!=null){
            throw new DatiNonValidiException("email", "Esiste già un docente con la stessa email");
        }
        archivio.aggiungiDocente(r);
        return r;
    }

    /**
     * @brief Modifica nome e cognome di un docente.
     * @param[inout] docente il docente da modificare; alla fine ha i nuovi dati.
     * @param[in] nome nuovo nome.
     * @param[in] cognome nuovo cognome.
     * @pre `cercaPerEmail(docente.getEmail()) == docente` il docente è
     *      presente nell'archivio.
     * @post `docente.getNome().equals(nome)` e così il cognome; l'e-mail resta
     *       quella di prima.
     * @throws DatiNonValidiException se uno dei nuovi dati inseriti non è valido,
     *         ad esempio vuoto, il docente non cambia.
     */
    public void modifica(Docente docente, String nome, String cognome) throws DatiNonValidiException {
        docente.modifica(nome,cognome);
    }

    /**
     * @brief Conta le prenotazioni future di un docente, per il messaggio di conferma prima dell'eliminazione.
     * @param[in] docente il docente di cui contare le prenotazioni future.
     * @return il numero di prenotazioni del docente che iniziano dopo l'ora attuale.
     * @pre `cercaPerEmail(docente.getEmail()) == docente` il docente è
     *      presente nell'archivio.
     * @post l'archivio non cambia.
     */
    public int contaPrenotazioniFuture(Docente docente) {
        LocalDateTime adesso = LocalDateTime.now(orologio);
        int conta = 0;
        for (Prenotazione p : archivio.getPrenotazioni()) {
            if (docente.equals(p.getDocente()) && p.isFutura(adesso)) {
                conta++;
            }
        }
        return conta;
    }

    /**
     * @brief Elimina un docente e tutte le sue prenotazioni.
     *
     * La conferma dell'operatore la chiede il controller prima di chiamare
     * questo metodo.
     *
     * @param[in] docente il docente da eliminare.
     * @pre `cercaPerEmail(docente.getEmail()) == docente` il docente è
     *      presente nell'archivio.
     * @post `cercaPerEmail(docente.getEmail()) == null` il docente e tutte le
     *       sue prenotazioni non sono più nell'archivio.
     */
    public void elimina(Docente docente) {
        archivio.rimuoviDocente(docente);
    }

    /**
     * @brief Restituisce l'elenco di tutti i docenti.
     * @return i docenti ordinati per cognome e, a parità di cognome, per nome;
     *         lista vuota se non ci sono docenti.
     */
    public List<Docente> elenco() {
        List<Docente> docente= new ArrayList<>(archivio.getDocenti());
        Collections.sort(docente, new Comparator<Docente>() {
            @Override
            public int compare(Docente d1, Docente d2) {
                int cmpCognome = d1.getCognome().compareToIgnoreCase(d2.getCognome());
                if (cmpCognome != 0) {
                    return cmpCognome;
                }
                return d1.getNome().compareToIgnoreCase(d2.getNome());
            }
        });
        return docente;
    }

    /**
     * @brief Cerca i docenti per nome o cognome con ricerca parziale, senza distinguere maiuscole e minuscole.
     * @param[in] testo il testo da cercare.
     * @return i docenti il cui nome o cognome contiene testo, nello stesso
     *         ordine di elenco(); tutti se testo è null o vuoto; lista vuota
     *         se nessun docente corrisponde.
     */
    public List<Docente> cercaPerNomeOCognome(String testo) {
        if (testo == null || testo.trim().isEmpty()) {
            return elenco();
        }

        List<Docente> risultato = new ArrayList<>();

        for (Docente d : elenco()) {
            if (d.getNome() != null && d.getNome().toLowerCase().contains(testo.trim().toLowerCase())||d.getCognome() != null && d.getCognome().toLowerCase().contains(testo.trim().toLowerCase())) {
                risultato.add(d);
            }
        }

        return risultato;
    }

    /**
     * @brief Cerca un docente per e-mail, senza distinguere maiuscole e minuscole.
     * @param[in] email l'e-mail da cercare.
     * @return il docente con quell'e-mail, oppure null se non c'è.
     */
    public Docente cercaPerEmail(String email) {
        return archivio.cercaDocente(email);
    }
}
