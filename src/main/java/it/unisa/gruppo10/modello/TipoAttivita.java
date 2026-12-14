/** 
 * @file TipoAttivita.java
 * @author Giada Primavera (scheletri classi)
 * @author Giada Primavera (implementazione)
 */
package it.unisa.gruppo10.modello;

/**
 * @brief I tipi di attività che si possono svolgere in un'aula.
 *
 *        È un'enumerazione: è il compilatore a impedire un tipo che non esiste.
 *        Il calendario settimanale usa il tipo per scegliere il colore del
 *        blocco.
 */
public enum TipoAttivita {
    /// Lezione di un corso.
    LEZIONE,
    /// Esame.
    ESAME,
    /// Seminario.
    SEMINARIO,
    /// Seduta di laurea.
    LAUREA,
    /// Riunione.
    RIUNIONE,
    /// Qualunque attività che non rientra nei tipi precedenti.
    ALTRO
}