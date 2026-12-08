/** 
 * @file FasciaOraria.java
 * @author Giada Primavera (scheletri classi)
 * @author Francesco Gargiulo (implementazione)
 */
package it.unisa.gruppo10.modello;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.DayOfWeek;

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
    public FasciaOraria(LocalDate data, LocalTime oraInizio, LocalTime oraFine) throws DatiNonValidiException {
        if (data == null) 
            throw new DatiNonValidiException("data", "La data è obbligatoria.");       
        if (oraInizio == null) 
            throw new DatiNonValidiException("oraInizio", "L'ora di inizio è obbligatoria.");
        if (oraFine == null) 
            throw new DatiNonValidiException("oraFine", "L'ora di fine è obbligatoria.");
        if (data.getDayOfWeek() == DayOfWeek.SATURDAY || data.getDayOfWeek() == DayOfWeek.SUNDAY) 
            throw new DatiNonValidiException("data", "Le prenotazioni sono consentite solo dal lunedì al venerdì.");
        if (oraInizio.getMinute() != 30 || oraInizio.isBefore(INIZIO_GIORNATA) || !oraInizio.isBefore(FINE_GIORNATA)) 
            throw new DatiNonValidiException("oraInizio", "L'ora di inizio deve essere un orario 'e mezza' tra le 08:30 e le 17:30.");
        if (oraFine.getMinute() != 30 || !oraFine.isAfter(oraInizio) || oraFine.isAfter(FINE_GIORNATA)) 
            throw new DatiNonValidiException("oraFine", "L'ora di fine deve essere un orario 'e mezza' successivo all'inizio ed entro le 18:30.");
        this.data = data;
        this.oraInizio = oraInizio;
        this.oraFine = oraFine;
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
        if (altra == null)
            throw new IllegalArgumentException("La fascia oraria da confrontare non può essere nulla.");
        return this.data.equals(altra.data) && this.oraInizio.isBefore(altra.oraFine) && altra.oraInizio.isBefore(this.oraFine);
    }

    /**
     * @brief Restituisce data e ora di inizio insieme.
     * @return il momento in cui inizia la fascia.
     */
    public LocalDateTime getInizio() {
        return LocalDateTime.of(this.data, this.oraInizio);
    }

    /**
     * @brief Restituisce la durata della fascia.
     * @return il numero di ore, sempre intero tra 1 e 10.
     */
    public int getDurataOre() {
        return this.oraFine.getHour() - this.oraInizio.getHour();
    }

    /**
     * @brief Restituisce il giorno della fascia.
     * @return la data.
     */
    public LocalDate getData() {
        return data;
    }

    /**
     * @brief Restituisce l'ora di inizio.
     * @return l'ora di inizio.
     */
    public LocalTime getOraInizio() {
        return oraInizio;
    }

    /**
     * @brief Restituisce l'ora di fine.
     * @return l'ora di fine.
     */
    public LocalTime getOraFine() {
        return oraFine;
    }
}
