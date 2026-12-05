/** 
 * @file FasciaOraria.java
 * @author Giada Primavera (scheletri classi)
 * @author (implementazione)
 */
package it.unisa.gruppo10.modello;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * @brief Il giorno e l'orario di una prenotazione.
 *
 * È immutabile: una volta creata e controllata resta valida, e per cambiare
 * orario si crea una fascia nuova. Contiene in un posto solo, il controllo di
 * giorno e orari e il calcolo della sovrapposizione, che servono sia alle
 * prenotazioni singole sia alle serie e alla modifica.
 *
 * Il controllo "non nel passato" non è qui ma in GestorePrenotazioni: vale solo
 * quando si inserisce o si modifica.
 *
 * @invariant la data è un giorno dal lunedì al venerdì.
 * @invariant oraInizio e oraFine sono orari "e mezza" a ore intere, con
 *            INIZIO_GIORNATA <= oraInizio < oraFine <= FINE_GIORNATA.
 */
public final class FasciaOraria implements Serializable {

    private static final long serialVersionUID = 1L;

    /// Primo orario di inizio ammesso. 
    public static final LocalTime INIZIO_GIORNATA = LocalTime.of(8, 30);
    /// Ultimo orario di fine ammesso. 
    public static final LocalTime FINE_GIORNATA = LocalTime.of(18, 30);

    private final LocalDate data;
    private final LocalTime oraInizio;
    private final LocalTime oraFine;

    /**
     * @brief Crea una fascia oraria controllando giorno e orari.
     * @param[in] data Giorno della prenotazione.
     * @param[in] oraInizio Ora di inizio.
     * @param[in] oraFine Ora di fine.
     * @post la fascia rispetta l'invariante.
     * @throws DatiNonValidiException se un valore manca (null), se il giorno è
     *         sabato o domenica (campo "data") o se gli orari non sono ammessi
     *         (campo "oraInizio" o "oraFine"). In questo caso la fascia non
     *         viene creata.
     */
    public FasciaOraria(LocalDate data, LocalTime oraInizio, LocalTime oraFine)
            throws DatiNonValidiException {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Dice se questa fascia si sovrappone a un'altra.
     * @param[in] altra La fascia da confrontare.
     * @return true se e solo se le due fasce hanno la stessa data e
     *         this.oraInizio < altra.oraFine e altra.oraInizio < this.oraFine.
     *         Due fasce adiacenti (una finisce quando inizia l'altra) non si sovrappongono.
     * @pre altra non è null.
     */
    public boolean sovrapponeA(FasciaOraria altra) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce data e ora di inizio insieme.
     * @return il momento in cui inizia la fascia.
     */
    public LocalDateTime getInizio() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce la durata della fascia.
     * @return il numero di ore, sempre intero tra 1 e 10.
     */
    public int getDurataOre() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce il giorno della fascia.
     * @return la data.
     */
    public LocalDate getData() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce l'ora di inizio.
     * @return l'ora di inizio.
     */
    public LocalTime getOraInizio() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce l'ora di fine.
     * @return l'ora di fine.
     */
    public LocalTime getOraFine() {
        throw new UnsupportedOperationException("Da implementare");
    }
}