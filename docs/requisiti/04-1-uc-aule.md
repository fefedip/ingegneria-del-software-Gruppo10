# 4.1 Casi d'uso - Aule

### UC1 - Inserisci aula

- Attore: Operatore di segreteria
- Priorità: MUST
- Requisiti: FI1.1, FI1.8
- Pre-condizioni: nessuna.
- Post-condizioni: la nuova aula è presente in archivio e nell'elenco delle aule.

Flusso principale:

1. L'operatore apre la sezione Aule e sceglie "Nuova aula".
2. Il sistema mostra il modulo con i campi codice, nome, edificio, piano e capienza.
3. L'operatore compila i campi e conferma.
4. Il sistema controlla i dati secondo ED2.
5. Il sistema registra l'aula e aggiorna l'elenco.

Flussi alternativi:

- 4a. Uno o più campi violano i vincoli ED2.
    - 4a.1 Il sistema evidenzia i campi sbagliati e indica quale vincolo non è rispettato (IU3.1).
    - 4a.2 Si torna al passo 3.
- 4b. Il codice è già usato da un'altra aula.
    - 4b.1 Il sistema segnala che il codice esiste già.
    - 4b.2 Si torna al passo 3.
- 3a. L'operatore annulla l'operazione: il caso d'uso finisce senza modifiche.

### UC2 - Modifica aula

- Attore: Operatore di segreteria
- Priorità: MUST
- Requisiti: FI1.2, FI1.8
- Pre-condizioni: l'aula è presente in archivio.
- Post-condizioni: l'aula ha i nuovi dati; le sue prenotazioni restano invariate.

Flusso principale:

1. L'operatore seleziona un'aula dall'elenco e sceglie "Modifica".
2. Il sistema mostra il modulo con i dati attuali; il codice non è modificabile.
3. L'operatore modifica i dati e conferma.
4. Il sistema controlla i dati secondo ED2.
5. Il sistema registra le modifiche e aggiorna l'elenco.

Flussi alternativi:

- 4a. Uno o più campi violano i vincoli ED2: come UC1 4a.
- 3a. L'operatore annulla: il caso d'uso finisce senza modifiche.

### UC3 - Elimina aula

- Attore: Operatore di segreteria
- Priorità: MUST
- Requisiti: FI1.3
- Pre-condizioni: l'aula è presente in archivio.
- Post-condizioni: l'aula e tutte le sue prenotazioni non sono più presenti in archivio.

Flusso principale:

1. L'operatore seleziona un'aula dall'elenco e sceglie "Elimina".
2. Il sistema chiede conferma e indica il numero di prenotazioni future dell'aula che verranno cancellate.
3. L'operatore conferma.
4. Il sistema elimina l'aula e tutte le prenotazioni associate e aggiorna l'elenco.

Flussi alternativi:

- 3a. L'operatore non conferma: il caso d'uso finisce senza modifiche.

### UC4 - Consulta aule

- Attore: Operatore di segreteria
- Priorità: MUST
- Requisiti: FI1.4, FI1.5, FI1.6, FI1.7
- Pre-condizioni: nessuna.
- Post-condizioni: l'archivio non cambia.

Flusso principale:

1. L'operatore apre la sezione Aule.
2. Il sistema mostra l'elenco di tutte le aule ordinato per codice.
3. L'operatore inserisce un criterio di ricerca (nome, codice o capienza minima) e avvia la ricerca.
4. Il sistema mostra solo le aule che rispettano il criterio, ordinate per codice.

Flussi alternativi:

- 4a. Nessuna aula rispetta il criterio.
    - 4a.1 Il sistema mostra un elenco vuoto con il messaggio "Nessuna aula trovata".
- 4b. La capienza minima inserita non è un numero intero positivo.
    - 4b.1 Il sistema segnala l'errore e si torna al passo 3.
- 3a. L'operatore cancella il criterio: si torna al passo 2.
