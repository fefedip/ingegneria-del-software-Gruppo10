/**
 * @file ControlloDisponibilita.java
 * @brief Classe dei servizi che verifica la disponibilità di aula e docente.
 * @author Francesco Gargiulo (commenti Doxygen)
 * @author Francesco Gargiulo (implementazione)
 */
package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Archivio;
import it.unisa.gruppo10.modello.Prenotazione;
import java.util.List;
import java.util.ArrayList;

/**
 * @brief Verifica la disponibilità di aula e docente.
 *
 * Controlla se l'aula o il docente sono già occupati in un determinato
 * orario, confrontando la prenotazione con quelle già salvate in archivio.
 * È usato per l'inserimento singolo, le serie ricorrenti e le modifiche.
 *
 * @invariant archivio non è null.
 */
public class ControlloDisponibilita {

    private final Archivio archivio; ///< L'archivio in cui si cercano i conflitti.

    /**
     * @brief Crea il controllo su un archivio.
     * @param[in] archivio l'archivio in cui cercare i conflitti.
     * @pre `archivio != null`
     * @post il controllo rispetta l'invariante e cerca i conflitti
     *       nell'archivio ricevuto.
     */
    public ControlloDisponibilita(Archivio archivio) {
        if(archivio == null)
            throw new IllegalArgumentException("L'archivio non può essere nullo");
        this.archivio = archivio;
    }

    /**
     * @brief Trova le prenotazioni dell'archivio in conflitto con una prenotazione candidata.
     *
     * Una prenotazione dell'archivio è in conflitto con la candidata se le
     * loro fasce si sovrappongono (FasciaOraria.sovrapponeA, quindi le
     * prenotazioni adiacenti non sono in conflitto) e hanno la stessa aula o lo
     * stesso docente.
     *
     * @param[in] candidata la prenotazione da verificare; può non essere ancora
     *        nell'archivio.
     * @param[in] daIgnorare eventuale prenotazione già in archivio da saltare
     *        durante il controllo (oppure null se non serve). Si usa durante
     *        una modifica per evitare che la prenotazione originale risulti in
     *        conflitto con sé stessa.
     * @return un Conflitto per ogni prenotazione in conflitto, con motivo
     *         AULA_OCCUPATA se l'aula è la stessa, altrimenti DOCENTE_IMPEGNATO.
     *         La lista è vuota se non ci sono conflitti.
     * @pre `candidata != null`
     * @post l'archivio non cambia.
     * @see Conflitto
     * @see MotivoConflitto
     * @see it.unisa.gruppo10.modello.FasciaOraria::sovrapponeA
     */
    public List<Conflitto> trovaConflitti(Prenotazione candidata, Prenotazione daIgnorare) {
        if(candidata == null)
            throw new IllegalArgumentException("La prenotazione da verificare non può essere nulla");
        List<Conflitto> conflitti = new ArrayList<>();
        for (Prenotazione esistente : archivio.getPrenotazioni()) {
            if (daIgnorare == null || !esistente.equals(daIgnorare)) {
                if (candidata.getFascia().sovrapponeA(esistente.getFascia())) {
                    if (candidata.getAula().equals(esistente.getAula())) {
                        conflitti.add(new Conflitto(candidata, esistente, MotivoConflitto.AULA_OCCUPATA));
                    } else if (candidata.getDocente().equals(esistente.getDocente())) {
                        conflitti.add(new Conflitto(candidata, esistente, MotivoConflitto.DOCENTE_IMPEGNATO));
                    }
                }
            }
        }
        return conflitti;
    }
}
