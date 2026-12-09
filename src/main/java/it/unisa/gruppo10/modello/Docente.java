/**
 * @file Docente.java
 * @author Giada Primavera (scheletro classe)
 * @author Giada Primavera (implementazione classe)
 */
package it.unisa.gruppo10.modello;

import java.io.Serializable;

/**
 * @brief I dati di un docente.
 *
 * Stessa idea di Aula: i vincoli si controllano nel costruttore e in
 * modifica(). L'e-mail è l'identificativo e non si può modificare.
 *
 * Il docente non usa il programma: è solo un dato gestito dall'operatore.
 *
 * @invariant email nel formato nome@dominio.estensione, al massimo EMAIL_MAX_LUNGHEZZA caratteri.
 * @invariant nome e cognome non vuoti, al massimo TESTO_MAX_LUNGHEZZA caratteri.
 */
public class Docente implements Serializable {

    private static final long serialVersionUID = 1L;

    /// Lunghezza massima dell'e-mail di 100 caratteri.
    public static final int EMAIL_MAX_LUNGHEZZA = 100;
    /// Lunghezza massima di nome e cognome di 50 caratteri. 
    public static final int TESTO_MAX_LUNGHEZZA = 50;

    /// E-mail istituzionale, identificativo non modificabile.
    private final String email;
    private String nome;
    private String cognome;

    /**
     * @brief Crea un docente controllando i vincoli di ED1.
     * @param[in] email E-mail istituzionale.
     * @param[in] nome Nome del docente.
     * @param[in] cognome Cognome del docente.
     * @post il docente rispetta l'invariante e ha i dati ricevuti.
     * @throws DatiNonValidiException se un dato è mancante o non rispetta ED1;
     *         il campo dell'eccezione indica quale. L'unicità dell'e-mail la
     *         controlla Archivio.
     */
    public Docente(String email, String nome, String cognome) throws DatiNonValidiException {
        if(email==null||email.trim().isEmpty()||email.trim().length()>EMAIL_MAX_LUNGHEZZA||!email.trim().matches("[^@\\s.]+(\\.[^@\\s.]+)*@[^@\\s.]+(\\.[^@\\s.]+)+")){
            throw new DatiNonValidiException("email","L'e-mail è obbligatoria, deve avere formato nome@dominio.estensione ed essere lunga al massimo " + 
            EMAIL_MAX_LUNGHEZZA + " caratteri");
        }
        if(nome==null||nome.trim().isEmpty()||nome.trim().length()>TESTO_MAX_LUNGHEZZA){
            throw new DatiNonValidiException("nome","Il nome è obbligatorio e può essere lungo al massimo " + 
            TESTO_MAX_LUNGHEZZA + " caratteri.");
        }
        if(cognome==null||cognome.trim().isEmpty()||cognome.trim().length()>TESTO_MAX_LUNGHEZZA){
            throw new DatiNonValidiException("cognome","Il cognome è obbligatorio e può essere lungo al massimo " + 
            TESTO_MAX_LUNGHEZZA + " caratteri.");
        }

        this.email=email.trim();
        this.nome=nome.trim();
        this.cognome=cognome.trim();
    }

    /**
     * @brief Modifica nome e cognome del docente.
     * @param[in] nome Nuovo nome.
     * @param[in] cognome Nuovo cognome.
     * @post se non viene lanciata l'eccezione, il docente ha i nuovi dati e
     *       l'e-mail di prima.
     * @throws DatiNonValidiException se un dato non rispetta ED1; in questo caso
     *         il docente resta esattamente com'era.
     */
    public void modifica(String nome, String cognome) throws DatiNonValidiException {
        if(nome==null||nome.trim().isEmpty()||nome.trim().length()>TESTO_MAX_LUNGHEZZA){
            throw new DatiNonValidiException("nome","Il nome è obbligatorio e può essere lungo al massimo " + 
            TESTO_MAX_LUNGHEZZA + " caratteri.");
        }
        if(cognome==null||cognome.trim().isEmpty()||cognome.trim().length()>TESTO_MAX_LUNGHEZZA){
            throw new DatiNonValidiException("cognome","Il cognome è obbligatorio e può essere lungo al massimo " + 
            TESTO_MAX_LUNGHEZZA + " caratteri.");
        }

        this.nome=nome.trim();
        this.cognome=cognome.trim();
    }

    /**
     * @brief Restituisce l'e-mail del docente.
     * @return l'e-mail, così come è stata inserita.
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * @brief Restituisce il nome del docente.
     * @return il nome.
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * @brief Restituisce il cognome del docente.
     * @return il cognome.
     */
    public String getCognome() {
        return this.cognome;
    }

    /**
     * @brief Due docenti sono uguali se hanno la stessa e-mail, senza distinguere maiuscole e minuscole.
     * @param[in] o L'oggetto da confrontare.
     * @return true se o è un Docente con la stessa e-mail.
     */
    @Override
    public boolean equals(Object o) {
        if(this==o) return true;
        if(o==null) return false;
        if(this.getClass() != o.getClass()) return false;

        Docente d=(Docente) o;

        return this.email.equalsIgnoreCase(d.getEmail());
    }

    /**
     * @brief Codice hash coerente con equals().
     * @return lo stesso valore per docenti con la stessa e-mail, anche se scritto
     *         con maiuscole e minuscole diverse.
     */
    @Override
    public int hashCode() {
        int hash=31*email.toLowerCase().hashCode();
        return hash;
    }
}
