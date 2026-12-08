/**
 * @file Conflitto.java
 * @brief Classe dei servizi che descrive un conflitto tra due prenotazioni.
 * @author Francesco Gargiulo (commenti Doxygen)
 * @author Francesco Gargiulo (implementazione)
 */
package it.unisa.gruppo10.servizi;

import it.unisa.gruppo10.modello.Prenotazione;

/**
 * @brief Conflitto rilevato tra una prenotazione candidata e una già presente nell'archivio.
 *
 * Raggruppa la prenotazione che si intende inserire o modificare, la
 * prenotazione già esistente con cui si sovrappone e la causa della
 * sovrapposizione, permettendo di mostrare all'operatore il dettaglio
 * completo di ogni anomalia riscontrata.
 *
 * @invariant `getCandidata() != null && getEsistente() != null && getMotivo() != null`
 *             candidata, esistente e motivo non sono null.
 * @see MotivoConflitto
 * @see AnteprimaSerie
 */
public class Conflitto {

    private final Prenotazione candidata; ///< La prenotazione che si vuole inserire o modificare.
    private final Prenotazione esistente; ///< La prenotazione dell'archivio con cui si sovrappone.
    private final MotivoConflitto motivo; ///< Il motivo della sovrapposizione.

    /**
     * @brief Crea un conflitto.
     * @param[in] candidata la prenotazione che si vuole inserire o modificare.
     * @param[in] esistente la prenotazione dell'archivio con cui si sovrappone.
     * @param[in] motivo aula occupata o docente impegnato.
     * @pre `candidata != null && esistente != null && motivo != null` i tre
     *      parametri non sono null.
     * @post `getCandidata() == candidata && getEsistente() == esistente &&
     *      getMotivo() == motivo` e il conflitto rispetta l'invariante.
     */
    public Conflitto(Prenotazione candidata, Prenotazione esistente, MotivoConflitto motivo) {
        if (candidata == null || esistente == null || motivo == null)
            throw new IllegalArgumentException("Candidata, esistente e motivo non possono essere null.");
        this.candidata = candidata;
        this.esistente = esistente;
        this.motivo = motivo;
    }

    /**
     * @brief Restituisce la prenotazione che si voleva inserire.
     * @return la prenotazione candidata ricevuta dal costruttore, mai null.
     */
    public Prenotazione getCandidata() {
        return candidata;
    }

    /**
     * @brief Restituisce la prenotazione già presente nell'archivio.
     * @return la prenotazione esistente ricevuta dal costruttore, mai null.
     */
    public Prenotazione getEsistente() {
        return esistente;
    }

    /**
     * @brief Restituisce il motivo del conflitto.
     * @return il motivo (aula occupata o docente impegnato), mai null.
     */
    public MotivoConflitto getMotivo() {
        return motivo;
    }
}
