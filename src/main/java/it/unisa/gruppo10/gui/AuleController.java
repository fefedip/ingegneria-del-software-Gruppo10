/**
 * @file AuleController.java
 * @brief Controller della scheda Aule dell'interfaccia grafica.
 * @author Federico Di Prete (commenti Doxygen)
 * @author (implementazione)
 */

package it.unisa.gruppo10.gui;

import it.unisa.gruppo10.servizi.GestoreAule;
import javafx.fxml.FXML;

/**
 * @brief Controller della scheda Aule: tabella delle aule, ricerca e pulsanti
 *        per inserire, modificare ed eliminare.
 *
 *        Visto che è un controller non contiene regole: legge i campi, chiama
 *        GestoreAule e mostra il risultato o eventualmente l'eccezione.
 */
public class AuleController {

    private GestoreAule gestore;

    /**
     * @brief Riceve il servizio delle aule e mostra l'elenco.
     * @param[in] gestore il servizio delle aule.
     * @pre gestore non è null.
     * @post la tabella mostra tutte le aule, ordinate per codice
     */
    public void inizializza(GestoreAule gestore) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Nuova aula": apre il modulo vuoto per creare una nuova aula.
     * @post se l'operatore ha confermato, la tabella contiene la nuova aula;
     *       se ha annullato, l'archivio e la tabella sono come prima.
     */
    @FXML
    public void nuova() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Modifica": apre il modulo con l'aula selezionata (UC2).
     * @post se l'operatore ha confermato, la tabella mostra l'aula con i nuovi
     *       dati; se ha annullato o non ha selezionato aule, l'archivio e la
     *       tabella sono come prima.
     */
    @FXML
    public void modifica() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Elimina".
     *
     *        Chiede al gestore quante prenotazioni future ha l'aula, chiede
     *        conferma
     *        mostrando quel numero e, se l'operatore conferma, elimina l'aula.
     * 
     * @post se l'operatore ha confermato, l'aula e tutte le sue prenotazioni
     *       non sono più nell'archivio né nella tabella; se ha annullato, o se
     *       nessuna aula era selezionata (in questo caso compare un messaggio),
     *       l'archivio e la tabella sono come prima.
     */
    @FXML
    public void elimina() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Pulsante "Cerca": mostra solo le aule che rispettano il criterio
     *        scelto
     * 
     * @post l'archivio non cambia. La tabella mostra le aule che rispettano
     *       il criterio, ordinate per codice; tutte le aule se il criterio è vuoto;
     *       nessuna, con il messaggio "Nessuna aula trovata", se nessuna
     *       corrisponde.
     *       Se la capienza minima non è un numero valido quindi positivo ed intero
     *       compare un
     *       messaggio di errore e la tabella resta come prima.
     * 
     */
    @FXML
    public void cerca() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Ricarica la tabella con l'elenco aggiornato.
     * @pre inizializza() è già stato chiamato.
     * @post la tabella mostra tutte le aule, ordinate per codice.
     */
    private void aggiornaTabella() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
