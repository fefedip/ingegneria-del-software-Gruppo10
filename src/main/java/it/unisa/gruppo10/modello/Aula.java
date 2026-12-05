/**
 * @file Aula.java
 * @author Giada Primavera (scheletri classi)
 * @author (implementazione)
 */
package it.unisa.gruppo10.modello;

import java.io.Serializable;

/**
 * @brief I dati di un'aula del dipartimento.
 * 
 * Controlla i vincoli di ED2 nel costruttore e in modifica(): se un dato è
 * sbagliato lancia DatiNonValidiException e non cambia niente, quindi non
 * esiste mai un'aula con dati non validi o modificata a metà. Il codice è 
 * l'identificativo e non si può modificare.
 *
 * @invariant codice non vuoto, solo lettere e cifre, al massimo CODICE_MAX_LUNGHEZZA caratteri.
 * @invariant nome ed edificio non vuoti, al massimo TESTO_MAX_LUNGHEZZA caratteri.
 * @invariant PIANO_MIN <= piano <= PIANO_MAX.
 * @invariant CAPIENZA_MIN <= capienza <= CAPIENZA_MAX.
 */
public class Aula implements Serializable {

    private static final long serialVersionUID = 1L;

    /// Lunghezza massima del codice di 10 caratteri.
    public static final int CODICE_MAX_LUNGHEZZA = 10;
    /// Lunghezza massima di nome ed edificio di 50 caratteri.
    public static final int TESTO_MAX_LUNGHEZZA = 50;
    /// Piano più basso ammesso è di -3.
    public static final int PIANO_MIN = -3;
    /// Piano più alto ammesso è di 10.
    public static final int PIANO_MAX = 10;
    /// Capienza minima ammessa è di 1. 
    public static final int CAPIENZA_MIN = 1;
    /// Capienza massima ammessa è di 1000.
    public static final int CAPIENZA_MAX = 1000;

    /// Identificativo dell'aula, non modificabile. 
    private final String codice;
    private String nome;
    private String edificio;
    private int piano;
    private int capienza;

    /**
     * @brief Crea un'aula controllando i vincoli di ED2.
     * @param[in] codice Codice identificativo, per esempio "F3".
     * @param[in] nome Nome dell'aula.
     * @param[in] edificio Edificio in cui si trova l'aula.
     * @param[in] piano Piano dell'edificio.
     * @param[in] capienza Numero di posti.
     * @post l'aula rispetta l'invariante e ha i dati ricevuti.
     * 
     * @throws DatiNonValidiException se un dato è mancante o non rispetta ED2;       
     *         il campo dell'eccezione indica quale. In questo caso l'aula non
     *         viene creata. L'unicità del codice la controlla Archivio.
     * 
     */
    public Aula(String codice, String nome, String edificio, int piano, int capienza)
            throws DatiNonValidiException {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Modifica i dati dell'aula, tranne il codice.
     * @param[in] nome Nuovo nome.
     * @param[in] edificio Nuovo edificio.
     * @param[in] piano Nuovo piano.
     * @param[in] capienza Nuova capienza.
     * @post se non viene lanciata l'eccezione, l'aula ha i nuovi dati e il
     *       codice di prima.
     *
     * @throws DatiNonValidiException se un dato non rispetta ED2; in questo caso
     *         l'aula resta esattamente com'era (prima si controllano tutti i campi, 
     *         poi si assegnano).
     */
    public void modifica(String nome, String edificio, int piano, int capienza)
            throws DatiNonValidiException {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce il codice dell'aula.
     * @return il codice, così come è stato inserito.
     */
    public String getCodice() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce il nome dell'aula.
     * @return il nome.
     */
    public String getNome() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce l'edificio in cui si trova l'aula.
     * @return l'edificio.
     */
    public String getEdificio() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce il piano dell'aula.
     * @return il piano.
     */
    public int getPiano() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce la capienza dell'aula.
     * @return il numero di posti.
     */
    public int getCapienza() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Due aule sono uguali se hanno lo stesso codice, senza distinguere maiuscole e minuscole.
     * @param[in] o l'oggetto da confrontare.
     * @return true se o è un'Aula con lo stesso codice.
     */
    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Codice hash coerente con equals().
     * @return lo stesso valore per aule con lo stesso codice, anche se scritto
     *         con maiuscole e minuscole diverse.
     */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("Da implementare");
    }
}