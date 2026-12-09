/**
 * @file Prenotazione.java
 * @brief Classe del modello che rappresenta una prenotazione di un'aula universitaria.
 * @author commenti Doxygen: Luca Fruncillo
 * @author implementazione: Federico Di Prete
 */
package it.unisa.gruppo10.modello;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @brief Rappresenta l'occupazione di un'aula da parte di un docente in una
 *        fascia oraria.
 *
 *        Se la prenotazione è un'occorrenza di una serie ricorrente conosce
 *        anche la sua serie.
 *        Le occorrenze sono prenotazioni normali: controllo dei conflitti,
 *        elenco, calendario e cancellazione le trattano come tutte le altre.
 *
 *        La prenotazione conosce la sua aula e il suo docente,
 *        ma Aula e Docente non conoscono le prenotazioni.
 *
 *        Non ridefinisce equals(): due prenotazioni sono la stessa solo se sono
 *        lo
 *        stesso oggetto, perché non hanno un identificativo.
 * 
 * @invariant aula, docente, tipo e fascia non sono null.
 * @invariant denominazione non vuota, al massimo DENOMINAZIONE_MAX_LUNGHEZZA
 *            caratteri.
 * @invariant serie è null per una prenotazione singola e non cambia mai.
 */
public class Prenotazione implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int DENOMINAZIONE_MAX_LUNGHEZZA = 100;

    private Aula aula;
    private Docente docente;
    private TipoAttivita tipo;
    private String denominazione;
    private FasciaOraria fascia;
    private final SerieRicorrente serie;

    /**
     * @brief Crea una prenotazione controllando i vincoli di ED3.
     * 
     * @param[in] aula aula prenotata.
     * @param[in] docente docente responsabile.
     * @param[in] tipo tipo di attività.
     * @param[in] denominazione nome dell'attività, per esempio il nome del corso.
     * @param[in] fascia giorno e orario.
     * @param[in] serie serie di appartenenza, oppure null per una prenotazione
     *            singola.
     * 
     * @pre se aula e docente non sono null, sono presenti nell'archivio:
     *      li sceglie l'operatore dagli elenchi dell'archivio.
     * 
     * @post la prenotazione rispetta l'invariante e ha i dati ricevuti.
     * 
     * @throws DatiNonValidiException se aula, docente, tipo o fascia sono
     *                                null o se la denominazione non rispetta ED3.4;
     *                                il campo
     *                                dell'eccezione indica quale.
     */
    public Prenotazione(Aula aula, Docente docente, TipoAttivita tipo, String denominazione, FasciaOraria fascia,
            SerieRicorrente serie) throws DatiNonValidiException {

        validaDati(aula, docente, tipo, denominazione, fascia);

        this.aula = aula;
        this.docente = docente;
        this.tipo = tipo;
        this.denominazione = denominazione;
        this.fascia = fascia;
        this.serie = serie;
    }

    /**
     * @brief Verifica la validità dei dati della prenotazione.
     *
     * @param[in] aula aula prenotata.
     * @param[in] docente docente responsabile.
     * @param[in] tipo tipo di attività.
     * @param[in] denominazione nome dell'attività.
     * @param[in] fascia giorno e orario.
     *
     * @throws DatiNonValidiException se uno dei parametri non rispetta i vincoli di
     *                                ED3.
     */
    private void validaDati(Aula aula, Docente docente, TipoAttivita tipo, String denominazione, FasciaOraria fascia)
            throws DatiNonValidiException {

        if (aula == null) {
            throw new DatiNonValidiException("aula", "L'aula non può essere null");
        }

        if (docente == null) {
            throw new DatiNonValidiException("docente", "Il docente non può essere null");
        }

        if (tipo == null) {
            throw new DatiNonValidiException("tipo", "Il tipo di attività non può essere null");
        }

        if (denominazione == null || denominazione.trim().isEmpty()) {
            throw new DatiNonValidiException("denominazione", "La denominazione non può essere vuota");
        }

        if (denominazione.length() > DENOMINAZIONE_MAX_LUNGHEZZA) {
            throw new DatiNonValidiException("denominazione",
                    "La denominazione non può superare " + DENOMINAZIONE_MAX_LUNGHEZZA + " caratteri");
        }

        if (fascia == null) {
            throw new DatiNonValidiException("fascia", "La fascia oraria non può essere null");
        }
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
     *                                questo caso la prenotazione resta esattamente
     *                                com'era.
     *                                I conflitti e il "non nel passato" li
     *                                controlla GestorePrenotazioni.
     */
    public void modifica(Aula aula, Docente docente, TipoAttivita tipo, String denominazione,
            FasciaOraria fascia) throws DatiNonValidiException {

        validaDati(aula, docente, tipo, denominazione, fascia);

        this.aula = aula;
        this.docente = docente;
        this.tipo = tipo;
        this.denominazione = denominazione;
        this.fascia = fascia;
    }

    /**
     * @brief Indica se la prenotazione è futura rispetto a un certo momento.
     *
     *        Riceve "adesso" come parametro invece di leggere l'orologio di
     *        sistema,
     *        così nei test il risultato non dipende dal giorno in cui si eseguono.
     *
     * @param[in] adesso rappresenta il momento di riferimento.
     * 
     * @return true se e solo se data e ora di inizio sono dopo adesso;
     *         false se la prenotazione è già iniziata o terminata.
     * 
     * @pre adesso non è null.
     */
    public boolean isFutura(LocalDateTime adesso) {
        return fascia.getInizio().isAfter(adesso);
    }

    /**
     * @brief Indica se la prenotazione fa parte di una serie ricorrente.
     * 
     * @return true se e solo se getSerie() non è null.
     */
    public boolean isOccorrenzaDiSerie() {
        return getSerie() != null;
    }

    /**
     * @brief Restituisce l'aula prenotata.
     *
     * @return l'aula associata alla prenotazione.
     */
    public Aula getAula() {
        return aula;
    }

    /**
     * @brief Restituisce il docente responsabile.
     *
     * @return il docente associato alla prenotazione.
     */
    public Docente getDocente() {
        return docente;
    }

    /**
     * @brief Restituisce il tipo di attività prenotata.
     *
     * @return il tipo di attività.
     */
    public TipoAttivita getTipo() {
        return tipo;
    }

    /**
     * @brief Restituisce la denominazione dell'attività.
     *
     * @return la denominazione non vuota e lunga al massimo
     *         DENOMINAZIONE_MAX_LUNGHEZZA caratteri.
     */
    public String getDenominazione() {
        return denominazione;
    }

    /**
     * @brief Restituisce giorno e orario della prenotazione.
     *
     * @return la fascia oraria (data, ora di inizio e ora di fine).
     */
    public FasciaOraria getFascia() {
        return fascia;
    }

    /**
     * @brief Restituisce la serie ricorrente di appartenenza.
     *
     * @return la serie di appartenenza, oppure null se è una prenotazione singola.
     */
    public SerieRicorrente getSerie() {
        return serie;
    }
}
