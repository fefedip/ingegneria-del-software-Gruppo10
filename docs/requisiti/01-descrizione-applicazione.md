# 1. Descrizione dell'applicazione

## 1.1 Scopo

Il progetto riguarda un'applicazione desktop standalone per organizzare le prenotazioni delle aule di un dipartimento universitario. Oltre alle prenotazioni, il programma permette di gestire l'elenco delle aule e quello dei docenti. Il punto fondamentale è evitare le sovrapposizioni: nella stessa fascia oraria non si può prenotare due volte un'aula, né assegnare lo stesso docente a due attività contemporanee.

Qui ci concentriamo su ciò che il programma deve permettere di fare e sulle regole da rispettare. Le scelte su come svilupparlo saranno invece trattate nella fase di progettazione.

## 1.2 Contesto d'uso

L'applicazione viene utilizzata dalla segreteria, su una singola postazione. Le richieste arrivano dai docenti, ad esempio per telefono. Possono essere richieste come queste:

- "Mi serve l'aula F3 giovedì prossimo dalle 14:30 alle 16:30 per un seminario";
- "Mi serve un'aula da almeno 100 posti per il corso, il lunedì, mercoledì e venerdì dalle 9:30 alle 11:30, fino alla fine del semestre";
- "Il corso è sospeso: cancellate tutte le lezioni da oggi in poi".

A quel punto l'operatore verifica la disponibilità, inserisce la prenotazione oppure cerca una soluzione alternativa se l'aula è già occupata. L'archivio viene conservato su file, così da ritrovare i dati anche dopo aver chiuso e riaperto il programma.

Restano fuori dal progetto l'accesso diretto dei docenti, l'autenticazione, l'uso da più postazioni contemporaneamente, i database, la comunicazione in rete e l'invio di notifiche ai docenti.

## 1.3 Funzionalità principali

- Gestione dell'anagrafica delle aule: inserimento, modifica, eliminazione, elenco, ricerca.
- Gestione dell'anagrafica dei docenti: inserimento, modifica, eliminazione, elenco ordinato, ricerca.
- Ricerca delle aule disponibili in una data e fascia oraria, anche con una capienza minima.
- Inserimento di prenotazioni singole o ricorrenti, con controllo delle sovrapposizioni e report dei conflitti per le serie ricorrenti.
- Consultazione delle prenotazioni filtrate per aula o per docente, anche con una vista a calendario settimanale.
- Cancellazione di una prenotazione singola o di tutte le occorrenze future di una serie.
- Salvataggio su file dell'archivio.

## 1.4 Attori

- Operatore di segreteria: unico attore del sistema. Utilizza l'interfaccia grafica per svolgere le operazioni richieste dai docenti.

## 1.5 Codifica e categorie dei requisiti

### Codici

- BF = Business flow (sezione 2.1)
- FI = Funzionalità individuale (sezione 2.2)
- ED = Esigenza di dati e informazioni (sezione 2.3)
- IU = Interfaccia utente (sezione 2.4)
- NF = Requisito non funzionale, compresi i vincoli (sezione 3)
- UC = Caso d'uso (sezione 4)

## 1.6 Assunzioni

- A1: L'e-mail del docente e il codice dell'aula fanno da identificativi e non si possono modificare dopo l'inserimento: per cambiarli bisogna eliminare il record e reinserirlo, e così si perdono anche le prenotazioni collegate (A2). Nel controllo di unicità maiuscole e minuscole sono considerate uguali.
- A2: Se si elimina un'aula o un docente vengono eliminate anche tutte le prenotazioni collegate (passate e future), dopo una conferma che dice quante prenotazioni future verranno cancellate. Non serve tenere uno storico delle prenotazioni.
- A3: Non memorizziamo il numero di partecipanti per ogni prenotazione; la capienza viene usata soltanto come filtro nella ricerca delle aule.

## 1.7 Glossario

- Operatore: l'addetto di segreteria, cioè l'unico utente del sistema.
- Docente: chi è responsabile dell'attività che si fa in aula. Nel sistema è solo un dato gestito dall'operatore, non usa l'applicazione.
- Aula: locale che si può prenotare, identificato da un codice univoco.
- Prenotazione: occupazione di un'aula da parte di un docente in una certa data e fascia oraria, per una certa attività.
- Serie ricorrente: gruppo di prenotazioni con gli stessi dati che si ripetono ogni settimana in uno o più giorni, dalla data di inizio fino alla data di termine.
- Occorrenza: ognuna delle prenotazioni che fanno parte di una serie ricorrente.
- Fascia oraria: l'intervallo tra ora di inizio e ora di fine di una prenotazione, nello stesso giorno.
- Sovrapposizione (conflitto): due prenotazioni della stessa aula, oppure dello stesso docente, nella stessa data e con fasce orarie che si intersecano. Se una finisce esattamente quando inizia l'altra (es. 9:30-11:30 e 11:30-13:30) non c'è conflitto.
- Prenotazione futura: prenotazione che inizia (data e ora) dopo il momento in cui si fa l'operazione. Quelle già iniziate o finite non contano come future.
- Archivio: l'insieme di aule, docenti, prenotazioni e serie salvato su file.
- Tipo di attività: categoria dell'attività: Lezione, Esame, Seminario, Laurea, Riunione, Altro.
- Denominazione: il nome specifico dell'attività, per esempio il nome del corso o il titolo del seminario.