/**
 * @file ArchivioCorrottoException.java
 * @brief Eccezione lanciata quando il file dell'archivio risulta danneggiato o non leggibile.
 * @author commenti Doxygen: Luca Fruncillo
 * @author implementazione: Luca Fruncillo
 */

package it.unisa.gruppo10.persistenza;

/**
 * @brief Segnala che l'archivio salvato esiste ma non si riesce a leggere.
 *
 *        ServizioArchivio la usa per sapere che deve partire con un archivio
 *        vuoto e
 *        non sovrascrivere il file originale senza la conferma dell'operatore.
 */
public class ArchivioCorrottoException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * @brief Crea l'eccezione con un messaggio e causa originale.
     * 
     * @param[in] messaggio spiegazione dell'errore.
     * 
     * @param[in] causa l'eccezione che ha impedito la lettura,
     *            per esempio una IOException o una ClassNotFoundException.
     * 
     * @post getMessage() restituisce il messaggio e getCause() restituisce la
     *       causa.
     */
    public ArchivioCorrottoException(String messaggio, Throwable causa) {
        super(messaggio, causa);
    }
}
