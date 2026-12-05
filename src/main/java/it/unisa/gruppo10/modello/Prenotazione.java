/**
 * @file Prenotazione.java
 * @brief Classe del modello che rappresenta una prenotazione di un'aula universitaria.
 * @author commenti Doxygen: Luca Fruncillo
 * @author implementazione: da definire 
 */
package it.unisa.gruppo10.modello;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @brief Rappresenta l'occupazione di un'aula da parte di un docente in una fascia oraria.
 *
 * Se la prenotazione è un'occorrenza di una serie ricorrente conosce anche la sua serie.
 * Le occorrenze sono prenotazioni normali: controllo dei conflitti,
 * elenco, calendario e cancellazione le trattano come tutte le altre.
 *
 * La prenotazione conosce la sua aula e il suo docente, 
 * ma Aula e Docente non conoscono le prenotazioni.
 *
 * Non ridefinisce equals(): due prenotazioni sono la stessa solo se sono lo
 * stesso oggetto, perché non hanno un identificativo.
 * 
 * @invariant aula, docente, tipo e fascia non sono null.
 * @invariant denominazione non vuota, al massimo DENOMINAZIONE_MAX_LUNGHEZZA caratteri.
 * @invariant serie è null per una prenotazione singola e non cambia mai.
 */
public class Prenotazione implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Lunghezza massima della denominazione. */
    public static final int DENOMINAZIONE_MAX_LUNGHEZZA = 100;

    private Aula aula;
    private Docente docente;
    private TipoAttivita tipo;
    private String denominazione;
    private FasciaOraria fascia;
    /** La serie di appartenenza, oppure null per una prenotazione singola. */
    private final SerieRicorrente serie;

    /**
     * @brief Crea una prenotazione controllando i vincoli di ED3.
     * 
     * @param[in] aula aula prenotata.
     * @param[in] docente docente responsabile.
     * @param[in] tipo tipo di attività.
     * @param[in] denominazione nome dell'attività, per esempio il nome del corso.
     * @param[in] fascia giorno e orario.
     * @param[in] serie serie di appartenenza, oppure null per una prenotazione singola.
     * 
     * @pre se aula e docente non sono null, sono presenti nell'archivio: 
     * li sceglie l'operatore dagli elenchi dell'archivio.
     * 
     * @post la prenotazione rispetta l'invariante e ha i dati ricevuti.
     * 
     * @throws DatiNonValidiException se aula, docente, tipo o fascia sono
     * null o se la denominazione non rispetta ED3.4; il campo
     * dell'eccezione indica quale.
     */
    public Prenotazione(Aula aula, Docente docente, TipoAttivita tipo, String denominazione,
            FasciaOraria fascia, SerieRicorrente serie) throws DatiNonValidiException {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Modifica i dati della prenotazione. La serie resta la stessa.
     * 
     * @param[in] aula nuova aula.
     * @param[in] docente nuovo docente.
     * @param[in] tipo nuovo tipo di attività.
     * @param[in] denominazione nuova denominazione.
     * @param[in] fascia nuova fascia oraria.
     * 
     * @pre se aula e docente non sono null, sono presenti nell'archivio.
     * 
     * @post se non viene lanciata l'eccezione, la prenotazione ha i nuovi dati
     *       e la stessa serie di prima.
     * 
     * @throws DatiNonValidiException negli stessi casi del costruttore; in
     *         questo caso la prenotazione resta esattamente com'era.
     *         I conflitti e il "non nel passato" li controlla GestorePrenotazioni.
     */
    public void modifica(Aula aula, Docente docente, TipoAttivita tipo, String denominazione,
            FasciaOraria fascia) throws DatiNonValidiException {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Indica se la prenotazione è futura rispetto a un certo momento.
     *
     * Riceve "adesso" come parametro invece di leggere l'orologio di sistema,
     * così nei test il risultato non dipende dal giorno in cui si eseguono.
     *
     * @param[in] adesso rappresenta il momento di riferimento.
     * 
     * @return true se e solo se data e ora di inizio sono dopo adesso;
     * false se la prenotazione è già iniziata o terminata.
     * 
     * @pre adesso non è null.
     */
    public boolean isFutura(LocalDateTime adesso) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Indica se la prenotazione fa parte di una serie ricorrente.
     * 
     * @return true se e solo se getSerie() non è null.
     */
    public boolean isOccorrenzaDiSerie() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce l'aula prenotata.
     * 
     * @return l'aula associata alla prenotazione.
     */
    public Aula getAula() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce il docente responsabile.
     * 
     * @return il docente associato alla prenotazione.
     */
    public Docente getDocente() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce il tipo di attività prenotata.
     * 
     * @return il tipo di attività.
     */
    public TipoAttivita getTipo() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce la denominazione dell'attività.
     * 
     * @return la denominazione non vuota e lunga al massimo
     * DENOMINAZIONE_MAX_LUNGHEZZA caratteri.
     */
    public String getDenominazione() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce giorno e orario della prenotazione.
     * 
     * @return la fascia oraria (data, ora di inizio e ora di fine).
     */
    public FasciaOraria getFascia() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce la serie ricorrente di appartenenza.
     * 
     * @return la serie di appartenenza, oppure null se è una prenotazione singola.
     */
    public SerieRicorrente getSerie() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
