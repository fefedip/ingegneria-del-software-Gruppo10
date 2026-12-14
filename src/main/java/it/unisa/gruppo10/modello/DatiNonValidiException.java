/**
 * @file DatiNonValidiException.java
 * @author Giada Primavera (scheletri classi)
 * @author Giada Primavera (implementazione)
 */
package it.unisa.gruppo10.modello;

/**
 * @brief Segnala che un dato inserito dall'operatore non rispetta i vincoli dei
 *        requisiti sui dati.
 *
 *        Indica anche il campo a cui si riferisce l'errore, così il controller
 *        può
 *        evidenziare proprio quel campo nel modulo senza conoscere le regole.
 *
 *        È un'eccezione controllata (checked): il compilatore obbliga chi
 *        chiama a
 *        gestirla, quindi un dato sbagliato non può far chiudere il programma.
 */
public class DatiNonValidiException extends Exception {

    private static final long serialVersionUID = 1L;

    /// Nome del campo sbagliato, per esempio "capienza".
    private final String campo;

    /**
     * @brief Crea l'eccezione per un campo sbagliato.
     * @param[in] campo Nome del campo a cui si riferisce l'errore.
     * @param[in] messaggio Spiegazione dell'errore da mostrare all'operatore.
     * @pre campo e messaggio non sono null.
     * @post getCampo() restituisce campo e getMessage() restituisce messaggio.
     */
    public DatiNonValidiException(String campo, String messaggio) {
        super(messaggio);
        this.campo = campo;
    }

    /**
     * @brief Restituisce il campo a cui si riferisce l'errore.
     * @return il nome del campo sbagliato.
     */
    public String getCampo() {
        return campo;
    }
}