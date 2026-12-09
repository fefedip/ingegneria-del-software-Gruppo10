/**
 * @file Aula.java
 * @author Giada Primavera (scheletro classe)
 * @author Giada Primavera (implementazione classe)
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
    public Aula(String codice, String nome, String edificio, int piano, int capienza) throws DatiNonValidiException {
            if(codice==null||codice.trim().length() > CODICE_MAX_LUNGHEZZA || !codice.trim().matches("[A-Za-z0-9]+")){
                throw new DatiNonValidiException("codice","Il codice è obbligatorio, può contenere solo lettere e cifre ed è lungo al massimo " + 
                CODICE_MAX_LUNGHEZZA + " caratteri."); 
            }
            if(nome==null||nome.trim().isEmpty()||nome.trim().length()>TESTO_MAX_LUNGHEZZA){
                throw new DatiNonValidiException("nome","Il nome è obbligatorio e può essere lungo al massimo " + 
                TESTO_MAX_LUNGHEZZA + " caratteri.");
            }
            if(edificio==null||edificio.trim().isEmpty()||edificio.trim().length()>TESTO_MAX_LUNGHEZZA){
                throw new DatiNonValidiException("edificio","L'edificio è obbligatorio e può essere lungo al massimo " + 
                TESTO_MAX_LUNGHEZZA + " caratteri.");
            }
            if(PIANO_MIN>piano|| piano>PIANO_MAX){
                throw new DatiNonValidiException("piano","Il piano deve essere un numero intero compreso tra " + 
                PIANO_MIN + " e " + PIANO_MAX + ".");
            }
            if(CAPIENZA_MIN>capienza|| capienza>CAPIENZA_MAX){
                throw new DatiNonValidiException("capienza","La capienza deve essere un numero intero compreso tra " + 
                CAPIENZA_MIN + " e " + CAPIENZA_MAX + ".");
            }

            this.codice=codice.trim();
            this.nome=nome.trim();
            this.edificio=edificio.trim();
            this.piano=piano;
            this.capienza=capienza; 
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
    public void modifica(String nome, String edificio, int piano, int capienza) throws DatiNonValidiException {
        if(nome==null||nome.trim().isEmpty()||nome.trim().length()>TESTO_MAX_LUNGHEZZA){
            throw new DatiNonValidiException("nome","Il nome è obbligatorio e può essere lungo al massimo " + 
            TESTO_MAX_LUNGHEZZA + " caratteri.");
        }
        if(edificio==null||edificio.trim().isEmpty()||edificio.trim().length()>TESTO_MAX_LUNGHEZZA){
            throw new DatiNonValidiException("edificio","L'edificio è obbligatorio e può essere lungo al massimo " + 
            TESTO_MAX_LUNGHEZZA + " caratteri.");
        }
        if(PIANO_MIN>piano|| piano>PIANO_MAX){
            throw new DatiNonValidiException("piano","Il piano deve essere un numero intero compreso tra " + 
            PIANO_MIN + " e " + PIANO_MAX + ".");
        }
        if(CAPIENZA_MIN>capienza|| capienza>CAPIENZA_MAX){
            throw new DatiNonValidiException("capienza","La capienza deve essere un numero intero compreso tra " + 
            CAPIENZA_MIN + " e " + CAPIENZA_MAX + ".");
        }
        
        this.nome=nome.trim();
        this.edificio=edificio.trim();
        this.piano=piano;
        this.capienza=capienza;
    }

    /**
     * @brief Restituisce il codice dell'aula.
     * @return il codice, così come è stato inserito.
     */
    public String getCodice() {
        return this.codice;
    }

    /**
     * @brief Restituisce il nome dell'aula.
     * @return il nome.
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * @brief Restituisce l'edificio in cui si trova l'aula.
     * @return l'edificio.
     */
    public String getEdificio() {
        return this.edificio;
    }

    /**
     * @brief Restituisce il piano dell'aula.
     * @return il piano.
     */
    public int getPiano() {
        return this.piano;
    }

    /**
     * @brief Restituisce la capienza dell'aula.
     * @return il numero di posti.
     */
    public int getCapienza() {
        return this.capienza;
    }

    /**
     * @brief Due aule sono uguali se hanno lo stesso codice, senza distinguere maiuscole e minuscole.
     * @param[in] o l'oggetto da confrontare.
     * @return true se o è un'Aula con lo stesso codice.
     */
    @Override
    public boolean equals(Object o) {
        if(this==o) return true;
        if(o==null) return false;
        if(this.getClass() != o.getClass()) return false;

        Aula a=(Aula) o;

        return this.codice.equalsIgnoreCase(a.getCodice());
    }

    /**
     * @brief Codice hash coerente con equals().
     * @return lo stesso valore per aule con lo stesso codice, anche se scritto
     *         con maiuscole e minuscole diverse.
     */
    @Override
    public int hashCode() {
        int hash=31*codice.toLowerCase().hashCode();
        return hash;
    }
}
