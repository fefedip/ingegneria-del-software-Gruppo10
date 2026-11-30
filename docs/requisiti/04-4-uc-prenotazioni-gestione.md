# 4.4 Casi d'uso - Consultazione e gestione prenotazioni, archivio

### UC13 - Consulta prenotazioni

* Attore: Operatore di segreteria
* Priorità: MUST
* Requisiti: FI4.1, FI4.2, FI4.3, FI4.4
* Pre-condizioni: nessuna.
* Post-condizioni: l'archivio non cambia.

Flusso principale:

1. L'operatore apre la sezione Prenotazioni.
2. Il sistema mostra le prenotazioni di oggi, ordinate per ora di inizio.
3. L'operatore imposta uno o più filtri: una data o un intervallo di date, un'aula, un docente.
4. Il sistema mostra solo le prenotazioni che rispettano tutti i filtri, ordinate per data e ora. Se non è indicata nessuna data ma c'è un filtro per aula o per docente, mostra le prenotazioni da oggi in poi (FI4.4).

Flussi alternativi:

* 4a. Nessuna prenotazione rispetta i filtri: il sistema mostra il messaggio "Nessuna prenotazione trovata".

### UC14 - Cancella prenotazione

* Attore: Operatore di segreteria
* Priorità: MUST
* Requisiti: FI4.5
* Relazioni: esteso da UC15.
* Pre-condizioni: la prenotazione è presente in archivio ed è visualizzata (UC13 o UC16).
* Post-condizioni: la prenotazione selezionata non è più presente in archivio; se al punto 3a si passa a UC15, valgono invece le post-condizioni di UC15.

Flusso principale:

1. L'operatore seleziona una prenotazione e sceglie "Cancella".
2. Il sistema mostra i dati della prenotazione e chiede conferma.
3. L'operatore sceglie "Cancella prenotazione singola".
4. Il sistema elimina la prenotazione e aggiorna la vista.

Flussi alternativi:

* 3a. La prenotazione è un'occorrenza di una serie e l'operatore sceglie "Cancella prenotazione ricorrente": «extend» UC15.
* 3b. L'operatore annulla: il caso d'uso finisce senza modifiche.

### UC15 - Cancella occorrenze future della serie (estensione)

* Attore: Operatore di segreteria
* Priorità: MUST
* Requisiti: FI4.6
* Relazioni: «extend» UC14 (punto 3a).
* Pre-condizioni: la prenotazione selezionata appartiene a una serie.
* Post-condizioni: nessuna occorrenza futura della serie è presente in archivio; le occorrenze passate o in corso restano.

Flusso principale:

1. Il sistema trova le occorrenze future della serie.
2. Il sistema chiede conferma e dice quante occorrenze verranno eliminate.
3. L'operatore conferma.
4. Il sistema cancella le occorrenze future e aggiorna la vista.

Flussi alternativi:

* 1a. La serie non ha occorrenze future: il sistema lo segnala e il caso d'uso finisce.
* 3a. L'operatore non conferma: il caso d'uso finisce senza modifiche.

### UC16 - Visualizza calendario settimanale

* Attore: Operatore di segreteria
* Priorità: SHOULD
* Requisiti: FI4.7
* Pre-condizioni: nessuna.
* Post-condizioni: l'archivio non cambia.

Flusso principale:

1. L'operatore apre la sezione Calendario.
2. L'operatore seleziona un'aula oppure un docente.
3. Il sistema mostra la settimana corrente con le prenotazioni come blocchi colorati in base al tipo di attività.
4. L'operatore può passare alla settimana precedente o successiva; la vista viene aggiornata di conseguenza.
5. L'operatore può selezionare un blocco per vederne i dettagli o per cancellare la prenotazione (UC14).

Flussi alternativi:

* 3a. Nella settimana non ci sono prenotazioni: il sistema mostra la griglia vuota.

### UC17 - Modifica prenotazione

* Attore: Operatore di segreteria
* Priorità: NICE
* Requisiti: FI4.8
* Relazioni: «include» UC12.
* Pre-condizioni: la prenotazione è presente in archivio ed è visualizzata.
* Post-condizioni (successo): la prenotazione ha i nuovi dati.
* Post-condizioni (fallimento): la prenotazione resta com'era.

Flusso principale:

1. L'operatore seleziona una prenotazione e sceglie "Modifica".
2. Il sistema mostra il modulo già compilato con i dati attuali.
3. L'operatore modifica i dati e conferma.
4. Il sistema controlla i dati secondo ED3.
5. Il sistema controlla la disponibilità, senza contare come conflitto la prenotazione che si sta modificando («include» UC12).
6. Il sistema salva le modifiche.

Flussi alternativi:

* 4a. I dati non sono validi: come UC10 4a.
* 5a. Esiste un conflitto: il sistema indica la prenotazione in conflitto e si torna al passo 3.
* 1a. La prenotazione non è futura: il sistema non consente la modifica.
* 3a. L'operatore annulla: il caso d'uso finisce senza modifiche.

### UC18 - Visualizza statistiche di occupazione

* Attore: Operatore di segreteria
* Priorità: NICE
* Requisiti: FI4.9
* Pre-condizioni: nessuna.
* Post-condizioni: l'archivio non cambia.

Flusso principale:

1. L'operatore apre la sezione Statistiche e seleziona una settimana.
2. Il sistema mostra per ogni aula le ore prenotate e la percentuale di occupazione, dalla più alta alla più bassa.

Flussi alternativi:

* 2a. In archivio non ci sono aule: il sistema mostra il messaggio "Nessuna aula presente".

### UC19 - Salva archivio

* Attore: Operatore di segreteria
* Priorità: MUST
* Requisiti: FI5.3
* Pre-condizioni: l'applicazione è avviata.
* Post-condizioni: il file contiene lo stato corrente dell'archivio.

Flusso principale:

1. L'operatore sceglie "Salva".
2. Il sistema scrive l'archivio sul file.
3. Il sistema mostra un messaggio di conferma.

Flussi alternativi:

* 2a. La scrittura fallisce (es. disco pieno o permessi insufficienti): il sistema mostra un messaggio di errore; i dati restano disponibili nell'applicazione.
