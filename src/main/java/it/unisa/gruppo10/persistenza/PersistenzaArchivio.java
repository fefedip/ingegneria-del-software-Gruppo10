/**
 * @file PersistenzaArchivio.java
 * @brief Interfaccia per il salvataggio e il caricamento dell'archivio su supporto permanente.
 * @author commenti Doxygen: Luca Fruncillo
 */

package it.unisa.gruppo10.persistenza;

import it.unisa.gruppo10.modello.Archivio;
import java.io.IOException;

/**
 * @brief Salva l'archivio su un supporto permanente e lo rilegge.
 *
 *        È un'interfaccia perché ServizioArchivio dipenda da "un modo per
 *        salvare"
 *        e non da un formato preciso (principio di inversione delle
 *        dipendenze): per
 *        cambiare formato basta una nuova implementazione. Ha solo i tre metodi
 *        che servono.
 */
public interface PersistenzaArchivio {

    /**
     * @brief Dice se esiste già un archivio salvato.
     * 
     * @return true se c'è qualcosa da caricare, false al primo avvio.
     */
    boolean esiste();

    /**
     * @brief Legge l'archivio salvato.
     * 
     * @return l'archivio letto, con tutti i collegamenti tra i dati.
     * 
     * @pre esiste() restituisce true.
     * 
     * @throws ArchivioCorrottoException se l'archivio salvato non si riesce a
     *                                   leggere o è danneggiato.
     */
    Archivio carica() throws ArchivioCorrottoException;

    /**
     * @brief Salva l'archivio, sostituendo quello salvato prima.
     * 
     * @param[in] archivio l'archivio da salvare.
     * 
     * @pre archivio non è null.
     * 
     * @post carica() restituirà un archivio con gli stessi dati.
     * 
     * @throws IOException se la scrittura non riesce l'archivio in memoria non
     *                     cambia.
     */
    void salva(Archivio archivio) throws IOException;
}
