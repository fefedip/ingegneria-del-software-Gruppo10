/**
 * @file GestoreAule.java
 * @brief Classe dei servizi che gestisce le operazioni sulle aule.
 * @author Francesco Gargiulo (commenti Doxygen)
 */
package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.Aula;
import it.unisa.gruppo10.modello.DatiNonValidiException;
import java.time.Clock;
import java.util.List;

/**
 * @brief Le operazioni sulle aule: inserimento, modifica, eliminazione, elenco e ricerche.
 *
 * Aule e docenti hanno un gestore ciascuno: le operazioni si somigliano, ma
 * dati, ricerche e ordinamenti sono diversi, e per due soli casi una classe
 * generica sarebbe stata più complicata che utile.
 *
 * @invariant archivio e orologio non sono null.
 * @see Archivio
 */
public class GestoreAule {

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
    public GestoreAule(Archivio archivio, Clock orologio) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Inserisce una nuova aula.
     * @param[in] codice codice identificativo.
     * @param[in] nome nome dell'aula.
     * @param[in] edificio edificio.
     * @param[in] piano piano.
     * @param[in] capienza numero di posti.
     * @return l'aula inserita.
     * @post `cercaPerCodice(r.getCodice()) == r` dove r è l'aula restituita:
     *       l'aula è nell'archivio.
     * @throws DatiNonValidiException se uno dei dati inseriti non è valido
     *         (ad esempio vuoto, negativo o fuori formato) oppure se esiste già
     *         un'aula con lo stesso codice. L'archivio non cambia.
     */
    public Aula inserisci(String codice, String nome, String edificio, int piano, int capienza)
            throws DatiNonValidiException {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Modifica i dati di un'aula, tranne il codice.
     * @param[inout] aula l'aula da modificare; alla fine ha i nuovi dati.
     * @param[in] nome nuovo nome.
     * @param[in] edificio nuovo edificio.
     * @param[in] piano nuovo piano.
     * @param[in] capienza nuova capienza.
     * @pre `cercaPerCodice(aula.getCodice()) == aula` l'aula è presente
     *      nell'archivio.
     * @post `aula.getCapienza() == capienza` e così nome, edificio e piano;
     *       il codice resta quello di prima.
     * @throws DatiNonValidiException se uno dei nuovi dati inseriti non è
     *         valido (ad esempio vuoto o negativo). L'aula non cambia.
     */
    public void modifica(Aula aula, String nome, String edificio, int piano, int capienza)
            throws DatiNonValidiException {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Conta le prenotazioni future di un'aula, per il messaggio di conferma prima dell'eliminazione.
     * @param[in] aula l'aula di cui contare le prenotazioni future.
     * @return il numero di prenotazioni dell'aula che iniziano dopo l'ora attuale.
     * @pre `cercaPerCodice(aula.getCodice()) == aula` l'aula è presente
     *      nell'archivio.
     * @post l'archivio non cambia.
     */
    public int contaPrenotazioniFuture(Aula aula) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Elimina un'aula e tutte le sue prenotazioni.
     *
     * La conferma dell'operatore la chiede il controller prima di chiamare
     * questo metodo.
     *
     * @param[in] aula l'aula da eliminare.
     * @pre `cercaPerCodice(aula.getCodice()) == aula` l'aula è presente
     *      nell'archivio.
     * @post `cercaPerCodice(aula.getCodice()) == null` l'aula e tutte le sue
     *       prenotazioni, passate e future, non sono più nell'archivio.
     * @see Archivio::rimuoviAula
     */
    public void elimina(Aula aula) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce l'elenco di tutte le aule.
     * @return le aule ordinate per codice; lista vuota se non ci sono aule.
     */
    public List<Aula> elenco() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Cerca le aule per nome con ricerca parziale, senza distinguere maiuscole e minuscole.
     * @param[in] testo il testo da cercare nel nome.
     * @return le aule il cui nome contiene testo, ordinate per codice; tutte le
     *         aule se testo è null o vuoto; lista vuota se nessuna aula
     *         corrisponde.
     */
    public List<Aula> cercaPerNome(String testo) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Cerca un'aula per codice, senza distinguere maiuscole e minuscole.
     * @param[in] codice il codice da cercare.
     * @return l'aula con quel codice, oppure null se non c'è.
     */
    public Aula cercaPerCodice(String codice) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Cerca le aule per capienza minima.
     * @param[in] minima il numero minimo di posti.
     * @return le aule con capienza maggiore o uguale a minima, ordinate per
     *         codice; lista vuota se nessuna aula ha tanti posti.
     */
    public List<Aula> cercaPerCapienza(int minima) {
        throw new UnsupportedOperationException("Da implementare");
    }
}