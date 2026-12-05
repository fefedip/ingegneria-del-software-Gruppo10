/**
 * @file MotivoConflitto.java
 * @brief Enumerazione dei servizi che indica la causa di un conflitto tra prenotazioni.
 * @author Francesco Gargiulo (commenti Doxygen)
 */

package it.unisa.gruppo10.servizi;

/**
 * @brief Il motivo per cui una prenotazione è in conflitto con un'altra.
 *        
 */
public enum MotivoConflitto {
    /** L'aula è già prenotata in una fascia che si sovrappone. */
    AULA_OCCUPATA,
    /** Il docente è già impegnato in una fascia che si sovrappone, anche in un'altra aula. */
    DOCENTE_IMPEGNATO
}
