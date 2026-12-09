/**
 * @file Archivio.java
 * @brief Classe del modello che contiene tutte le aule, i docenti e le prenotazioni.
 * @author commenti Doxygen: Luca Fruncillo
 * @author implementazione: Luca Fruncillo
 */

package it.unisa.gruppo10.modello;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @brief Contiene tutte le aule, i docenti e le prenotazioni. 
 *
 * È l'oggetto che viene salvato su file e garantisce le regole sull'insieme
 * dei dati: codici ed e-mail non ripetuti e nessuna prenotazione legata a
 * un'aula o a un docente che non esiste più. Per questo rimuoviAula() e
 * rimuoviDocente() tolgono anche le prenotazioni collegate.
 *
 * Le serie non hanno una lista propria: si raggiungono attraverso le
 * occorrenze, quindi una serie senza occorrenze non è più nell'archivio.
 *
 * L'assenza di conflitti tra prenotazioni non la controlla l'archivio ma
 * ControlloDisponibilita: è una precondizione di aggiungiPrenotazione().
 *
 * @invariant non ci sono due aule con lo stesso codice, né due docenti con la
 * stessa e-mail, senza distinguere maiuscole e minuscole.
 * @invariant ogni prenotazione ha un'aula e un docente presenti nell'archivio.
 * @invariant ogni prenotazione compare una sola volta.
 */
public class Archivio implements Serializable {

    private static final long serialVersionUID = 1L;

    // Nell'implementazione le liste sono ArrayList, che è Serializable.

    /** Composizione: le aule esistono solo dentro l'archivio. */
    private final List<Aula> aule;
    /** Composizione: i docenti esistono solo dentro l'archivio. */
    private final List<Docente> docenti;
    /** Composizione: le prenotazioni esistono solo dentro l'archivio. */
    private final List<Prenotazione> prenotazioni;

    /**
     * @brief Crea un archivio vuoto.
     * 
     * @post getAule(), getDocenti() e getPrenotazioni() sono vuote.
     */
    public Archivio() {

        this.aule = new ArrayList<>();
        this.docenti = new ArrayList<>();
        this.prenotazioni = new ArrayList<>();

    }

    /**
     * @brief Aggiunge un'aula.
     * 
     * @param[in] aula l'aula da aggiungere.
     * 
     * @pre aula non è null.
     * 
     * @post l'aula è nell'archivio.
     * 
     * @throws DatiNonValidiException se c'è già un'aula con lo
     * stesso codice l'archivio non cambia.
     */
    public void aggiungiAula(Aula aula) throws DatiNonValidiException {

        if (aula == null) {
            throw new IllegalArgumentException("L'aula non può essere null");
        }

        if(cercaAula(aula.getCodice()) == null) {

            aule.add(aula);

        } else {
            throw new DatiNonValidiException("codice", "Esiste già un'aula con codice: " + aula.getCodice());
        }

    }

    /**
     * @brief Toglie un'aula e tutte le sue prenotazioni: passate, in corso e future.
     * 
     * @param[in] aula l'aula da togliere.
     * 
     * @pre aula è presente nell'archivio.
     * 
     * @post l'aula non è più nell'archivio e nessuna prenotazione la usa. 
     * Le serie rimaste senza occorrenze non sono più raggiungibili.
     */
    public void rimuoviAula(Aula aula) {
        if (aula == null) {
            throw new IllegalArgumentException("L'aula non può essere null");
        }

        rimuoviPrenotazioniDi(aula);
        aule.remove(aula);
    }

    /**
     * @brief Cerca un'aula per codice, senza distinguere maiuscole e minuscole.
     * 
     * @param[in] codice il codice da cercare.
     * 
     * @return l'aula con quel codice, oppure null se non c'è.
     */
    public Aula cercaAula(String codice) {
        
        if(codice == null) {
            return null;
        }

        for (Aula a : aule) {
            if (a.getCodice().equalsIgnoreCase(codice)) {
                return a;
            }
        }

        return null;
        
    }

    /**
     * @brief Restituisce tutte le aule dell'archivio.
     * 
     * @return una lista non modificabile: per cambiare l'archivio si passa dai
     * suoi metodi, così l'invariante non si può aggirare.
     */
    public List<Aula> getAule() {
        return Collections.unmodifiableList(aule);
    }

    /**
     * @brief Aggiunge un docente.
     * 
     * @param[in] docente il docente da aggiungere.
     * 
     * @pre docente non è null.
     * 
     * @post il docente è nell'archivio.
     * 
     * @throws DatiNonValidiException se c'è già un docente con
     * la stessa e-mail l'archivio non cambia.
     */
    public void aggiungiDocente(Docente docente) throws DatiNonValidiException {
        
        if(docente == null) {
            throw new IllegalArgumentException("Il docente non può essere null");
        }

        if(cercaDocente(docente.getEmail()) == null) {
            docenti.add(docente);
        } else {
            throw new DatiNonValidiException("email", "Esiste già un docente con email: " + docente.getEmail());
        }

    }

    /**
     * @brief Toglie un docente e tutte le sue prenotazioni.
     * 
     * @param[in] docente il docente da togliere.
     * 
     * @pre docente è presente nell'archivio.
     * 
     * @post il docente non è più nell'archivio e nessuna prenotazione lo usa.
     */
    public void rimuoviDocente(Docente docente) {
        
        if(docente == null) {
            throw new IllegalArgumentException("Il docente non può essere null");
        }

        rimuoviPrenotazioniDi(docente);
        docenti.remove(docente);

    }

    /**
     * @brief Cerca un docente per e-mail, senza distinguere maiuscole e minuscole.
     * 
     * @param[in] email l'e-mail da cercare.
     * 
     * @return il docente con quell'e-mail, oppure null se non c'è.
     */
    public Docente cercaDocente(String email) {
        if(email == null) {
            return null;
        }

        for (Docente d : docenti) {
            if (d.getEmail().equalsIgnoreCase(email)) {
                return d;
            }
        }

        return null;
    }

    /**
     * @brief Restituisce tutti i docenti dell'archivio.
     * 
     * @return una lista non modificabile.
     */
    public List<Docente> getDocenti() {
        return Collections.unmodifiableList(docenti);
    }

    /**
     * @brief Aggiunge una prenotazione all'archivio.
     * 
     * @param[in] p la prenotazione da aggiungere.
     * 
     * @pre p non è null e non è già nell'archivio.
     * @pre aula e docente di p sono presenti nell'archivio.
     * @pre p non è in conflitto con le prenotazioni dell'archivio: lo verifica
     * chi chiama, con ControlloDisponibilita.
     * 
     * @post p è nell'archivio.
     */
    public void aggiungiPrenotazione(Prenotazione p) {

        if (p == null) {
            throw new IllegalArgumentException("La prenotazione non può essere null");
        }
        if (prenotazioni.contains(p)) {
            throw new IllegalArgumentException("La prenotazione è già presente nell'archivio");
        }
        if (!aule.contains(p.getAula())) {
            throw new IllegalArgumentException("L'aula della prenotazione non è presente nell'archivio");
        }
        if (!docenti.contains(p.getDocente())) {
            throw new IllegalArgumentException("Il docente della prenotazione non è presente nell'archivio");
        }

        prenotazioni.add(p);
    
    }

    /**
     * @brief Toglie una prenotazione dall'archivio (anche una sola occorrenza di una serie).
     * 
     * @param[in] p la prenotazione da togliere dall'archivio.
     * 
     * @pre p è presente nell'archivio.
     * 
     * @post p non è più nell'archivio; 
     * le altre occorrenze della sua serie restano invariate.
     */
    public void rimuoviPrenotazione(Prenotazione p) {
        
        if (p == null) {
            throw new IllegalArgumentException("La prenotazione non può essere null");
        }

        prenotazioni.remove(p);
        
    }

    /**
     * @brief Restituisce tutte le prenotazioni dell'archivio.
     * 
     * @return una lista non modificabile.
     */
    public List<Prenotazione> getPrenotazioni() {
        return Collections.unmodifiableList(prenotazioni);
    }

    /**
     * @brief Toglie tutte le prenotazioni di un'aula (usato da rimuoviAula).
     * 
     * @param[in] aula l'aula di cui togliere le prenotazioni.
     * 
     * @pre l'aula non è null.
     * 
     * @post nessuna prenotazione dell'archivio riguarda questa aula.
     */
    private void rimuoviPrenotazioniDi(Aula aula) {

        if (aula == null) {
            throw new IllegalArgumentException("L'aula non può essere null");
        }

        prenotazioni.removeIf(p -> p.getAula().equals(aula));
        
    }

    /**
     * @brief Toglie tutte le prenotazioni di un docente (usato da rimuoviDocente).
     * 
     * @param[in] docente il docente di cui togliere le prenotazioni.
     * 
     * @pre il docente non è null.
     * 
     * @post nessuna prenotazione dell'archivio riguarda questo docente.
     */
    private void rimuoviPrenotazioniDi(Docente docente) {
        
        if (docente == null) {
            throw new IllegalArgumentException("Il docente non può essere null");
        }

        prenotazioni.removeIf(p -> p.getDocente().equals(docente));
        
    }
}
