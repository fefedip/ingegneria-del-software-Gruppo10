/**
 * @file ServizioArchivio.java
 * @brief Classe dei servizi che gestisce il caricamento e il salvataggio dell'archivio.
 * @author Francesco Gargiulo (commenti Doxygen)
 */

package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.persistenza.PersistenzaArchivio;
import java.io.IOException;

/**
 * @brief Decide cosa fare all'avvio e al salvataggio dell'archivio.
 *
 * Separa la politica (quando salvare, cosa fare se il file è danneggiato) dal
 * meccanismo (come si scrive il file), che sta nella PersistenzaArchivio.
 * Dipende solo dall'interfaccia, quindi cambiando formato le regole restano
 * uguali e nei test si può usare una persistenza finta.
 *
 * @invariant persistenza non è null.
 * @see PersistenzaArchivio
 * @see Archivio
 */
public class ServizioArchivio {

    private final PersistenzaArchivio persistenza; ///< Il componente che esegue lettura e scrittura fisica dell'archivio.
    private Archivio archivio; ///< L'archivio caricato e attualmente in uso nel programma.
    private boolean fileOriginaleCorrotto; ///< Vale true se all'avvio il file esisteva ma era illeggibile e non è ancora stata confermata la sovrascrittura.

    /**
     * @brief Crea il servizio.
     * @param[in] persistenza il componente tramite cui l'archivio viene salvato e letto.
     * @pre `persistenza != null`
     * @post il servizio rispetta l'invariante e utilizza la persistenza ricevuta.
     */
    public ServizioArchivio(PersistenzaArchivio persistenza) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Carica l'archivio all'avvio.
     *
     * Non lancia eccezioni: in ogni caso il programma parte con un archivio
     * utilizzabile.
     *
     * @return l'archivio letto; un archivio vuoto se il file non esiste (primo
     *         avvio) o se è danneggiato.
     * @post `getArchivio()` restituisce l'archivio restituito.
     * @post `isFileOriginaleCorrotto()` è true se e solo se il file esisteva ma
     *       non si è riusciti a leggerlo.
     */
    public Archivio carica() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Salva l'archivio tramite la persistenza.
     * @pre `carica()` è già stato chiamato.
     * @pre `isFileOriginaleCorrotto()` è false: il file non era danneggiato,
     *      oppure l'operatore ha confermato con `confermaSovrascrittura()`.
     * @post il file contiene l'archivio attuale.
     * @throws IllegalStateException se `carica()` non è stato ancora chiamato
     *         oppure se `isFileOriginaleCorrotto()` è ancora true; in tal caso
     *         non viene scritto nulla e il file danneggiato non viene sovrascritto.
     * @throws IOException se la scrittura non riesce; i dati restano nel
     *         programma e l'operatore può riprovare.
     */
    public void salva() throws IOException {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Dice se il file originale era danneggiato e non va ancora
     *        sovrascritto.
     * @return true se il file era danneggiato e l'operatore non ha ancora
     *         confermato la sovrascrittura.
     */
    public boolean isFileOriginaleCorrotto() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Registra che l'operatore ha confermato di sovrascrivere il file
     *        danneggiato.
     * @post `isFileOriginaleCorrotto()` è false.
     */
    public void confermaSovrascrittura() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce l'archivio in uso.
     * @return l'archivio caricato.
     * @pre `carica()` è già stato chiamato.
     */
    public Archivio getArchivio() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
