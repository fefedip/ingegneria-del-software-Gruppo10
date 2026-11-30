# 4.3 Casi d'uso - Ricerca disponibilità e inserimento prenotazioni

### UC9 - Cerca aule disponibili

* Attore: Operatore di segreteria
* Priorità: MUST
* Requisiti: FI3.1, FI3.2
* Pre-condizioni: nessuna.
* Post-condizioni: l'archivio non cambia.

Flusso principale:

1. L'operatore sceglie "Cerca aule disponibili".
2. L'operatore indica la data, l'ora di inizio e di fine e, se serve, la capienza minima.
3. Il sistema controlla i dati (ED3.5-ED3.7).
4. Il sistema mostra le aule libere in quella fascia, ordinate per capienza crescente e poi per codice.

Flussi alternativi:

* 3a. I dati non rispettano ED3.5-ED3.7, oppure la capienza minima non è un numero intero positivo: il sistema segnala l'errore e si torna al passo 2.
* 4a. Nessuna aula è libera: il sistema mostra il messaggio "Nessuna aula disponibile".

### UC10 - Inserisci prenotazione singola

* Attore: Operatore di segreteria
* Priorità: MUST
* Requisiti: FI3.3, FI3.6, FI3.7, FI3.8
* Relazioni: «include» UC12.
* Pre-condizioni: in archivio ci sono almeno un'aula e un docente.
* Post-condizioni (successo): la prenotazione è registrata in archivio.
* Post-condizioni (fallimento): l'archivio non cambia.

Flusso principale:

1. L'operatore sceglie "Nuova prenotazione" e il tipo "Singola".
2. L'operatore seleziona aula e docente dagli elenchi e inserisce tipo di attività, denominazione, data, ora di inizio e ora di fine.
3. L'operatore conferma.
4. Il sistema controlla i dati secondo ED3.
5. Il sistema controlla la disponibilità («include» UC12).
6. Il sistema salva la prenotazione e mostra un messaggio di conferma.

Flussi alternativi:

* 4a. I dati non sono validi.

  * 4a.1 Il sistema evidenzia i campi non validi e indica il vincolo violato.
  * 4a.2 Si torna al passo 2.
* 5a. L'aula è già occupata nella fascia indicata.

  * 5a.1 Il sistema mostra la prenotazione con cui c'è il conflitto e si torna al passo 2.
* 5b. Il docente è già impegnato nella fascia indicata.

  * 5b.1 Il sistema mostra la prenotazione con cui c'è il conflitto.
  * 5b.2 Si torna al passo 2.
* 3a. L'operatore annulla: il caso d'uso finisce senza modifiche.

### UC11 - Inserisci prenotazione ricorrente

* Attore: Operatore di segreteria
* Priorità: MUST
* Requisiti: FI3.4, FI3.5, FI3.6, FI3.7, FI3.8, FI3.9
* Relazioni: «include» UC12.
* Pre-condizioni: in archivio ci sono almeno un'aula e un docente.
* Post-condizioni (successo): la serie e le occorrenze scelte sono registrate in archivio.
* Post-condizioni (fallimento): l'archivio non cambia.

Flusso principale:

1. L'operatore sceglie "Nuova prenotazione" e il tipo "Ricorrente".
2. L'operatore seleziona aula e docente, definisce tipo e denominazione dell'attività, orari, data di inizio, data di termine e uno o più giorni settimanali.
3. L'operatore conferma.
4. Il sistema controlla i dati secondo ED3 ed ED4.
5. Il sistema genera le singole occorrenze e ne verifica la disponibilità («include» UC12).
6. Il sistema mostra un riepilogo (quante occorrenze, prima e ultima data) e chiede conferma.
7. L'operatore conferma.
8. Il sistema salva la serie ricorrente e le relative occorrenze.

Flussi alternativi:

* 4a. I dati non sono validi (es. data di termine precedente alla data di inizio, nessun giorno selezionato, nessuna occorrenza generata).

  * 4a.1 Il sistema evidenzia i campi non validi e indica il vincolo violato.
  * 4a.2 Si torna al passo 2.
* 5a. Alcune occorrenze sono in conflitto (FI3.9).

  * 5a.1 Il sistema elenca le occorrenze in conflitto, con data e motivo.
  * 5a.2 L'operatore sceglie una delle opzioni:

    * "Inserisci solo le libere" -> si torna al passo 6, considerando solo le occorrenze senza conflitto;
    * "Annulla" -> il caso d'uso finisce senza modifiche.
* 5b. Tutte le occorrenze sono in conflitto: l'opzione "Inserisci solo le libere" non è disponibile.

  * 5b.1 Il sistema mostra un messaggio di errore e l'operazione viene annullata, senza modifiche all'archivio.
* 7a. L'operatore non conferma: si torna al passo 2.

### UC12 - Verifica disponibilità (incluso)

* Attore: nessuno (viene richiamato da UC10, UC11, UC17)
* Priorità: MUST
* Requisiti: FI3.6, FI3.7
* Pre-condizioni: i dati della prenotazione da verificare sono validi.
* Post-condizioni: è noto, per ogni prenotazione da verificare, se è libera o in conflitto e con quale prenotazione.

Flusso principale:

1. Per ogni prenotazione da verificare, il sistema cerca le prenotazioni esistenti nella stessa data che si sovrappongono alla fascia oraria.
2. Il sistema segnala un conflitto se una di esse riguarda la stessa aula o lo stesso docente.
3. Il sistema passa l'esito al caso d'uso che l'ha chiamato.

Flussi alternativi:

* 1a. In caso di modifica (UC17), la prenotazione che si sta modificando non è considerata in conflitto con sé stessa.
