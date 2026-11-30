## 2.2 Funzionalità individuali (FI)

Per ogni funzionalità indichiamo i casi d'uso collegati (sezione 4), che descrivono nel dettaglio come interagisce l'operatore.

### FI1 - Gestione delle aule

- FI1.1: L'operatore può inserire una nuova aula con i dati ED2. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC1.
- FI1.2: L'operatore può modificare nome, edificio, piano e capienza di un'aula; il codice non è modificabile (assunzione A1). Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC2.
- FI1.3: L'operatore può eliminare un'aula. Prima dell'eliminazione il sistema chiede conferma e indica il numero di prenotazioni future dell'aula; se l'operatore conferma, vengono eliminate l'aula e tutte le sue prenotazioni (A2). Priorità: MUST, rischio tecnico: medio. Casi d'uso: UC3.
- FI1.4: Il sistema mostra l'elenco di tutte le aule, ordinato per codice. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC4.
- FI1.5: L'operatore può cercare le aule attraverso una ricerca parziale del nome, ignorando la differenza tra maiuscole e minuscole. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC4.
- FI1.6: L'operatore può cercare un'aula per codice. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC4.
- FI1.7: L'operatore può cercare le aule con capienza maggiore o uguale a un certo valore. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC4.
- FI1.8: Il sistema non accetta l'inserimento o la modifica di un'aula se non vengono rispettati i vincoli ED2 (compreso un codice già usato) e indica il campo sbagliato. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC1, UC2.

### FI2 - Gestione dei docenti

- FI2.1: L'operatore può inserire un nuovo docente con i dati ED1. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC5.
- FI2.2: L'operatore può modificare nome e cognome di un docente, l'e-mail non è modificabile (assunzione A1). Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC6.
- FI2.3: L'operatore può eliminare un docente. Il sistema chiede prima conferma e indica il numero di prenotazioni  future che ha il docente; se l'operatore conferma, vengono eliminati il docente e tutte le sue prenotazioni (A2). Priorità: MUST, rischio tecnico: medio. Casi d'uso: UC7.
- FI2.4: Il sistema mostra l'elenco di tutti i docenti, ordinato per cognome e, se il cognome è uguale, per nome. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC8.
- FI2.5: L'operatore può cercare i docenti attraverso una ricerca parziale del cognome o nome, ignorando la differenza tra maiuscole e minuscole. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC8.
- FI2.6: L'operatore può cercare un docente per e-mail. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC8.
- FI2.7: Il sistema non accetta l'inserimento o la modifica di un docente se non vengono rispettati i vincoli ED1 (compresa un'e-mail già usata) e indica il campo sbagliato. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC5, UC6.

### FI3 - Ricerca disponibilità e inserimento delle prenotazioni

- FI3.1: L'operatore può cercare le aule libere in una data e fascia oraria: il sistema mostra le aule che non hanno prenotazioni sovrapposte in quella fascia. Priorità: MUST, rischio tecnico: medio. Casi d'uso: UC9.
- FI3.2: Nella ricerca di FI3.1 l'operatore può indicare anche una capienza minima; i risultati sono ordinati per capienza crescente e, a parità di capienza, per codice. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC9.
- FI3.3: L'operatore può inserire una prenotazione singola con i dati ED3.1-ED3.7. Priorità: MUST, rischio tecnico: medio. Casi d'uso: UC10.
- FI3.4: L'operatore può inserire una prenotazione ricorrente settimanale indicando i dati comuni, la data di inizio, la data di termine e il giorno della settimana. Il sistema crea un'occorrenza per ogni giorno scelto tra la data di inizio e quella di termine (comprese); se non viene creata nessuna occorrenza la prenotazione non è valida. Priorità: MUST, rischio tecnico: alto. Casi d'uso: UC11.
- FI3.5: Nella prenotazione ricorrente l'operatore può scegliere più giorni della settimana (es. lunedì, mercoledì e venerdì) (ED4.4). Priorità: SHOULD, rischio tecnico: medio. Casi d'uso: UC11.
- FI3.6: Il sistema non registra una prenotazione che si sovrappone a un'altra prenotazione della stessa aula. Due prenotazioni adiacenti, cioè con l'orario di fine della prima che coincide con l'orario di inizio della seconda (es. 9:30-11:30 e 11:30-13:30), non contano come sovrapposte. Priorità: MUST, rischio tecnico: medio. Casi d'uso: UC10, UC11, UC12.
- FI3.7: Il sistema non registra una prenotazione che si sovrappone a un'altra prenotazione dello stesso docente, anche se in un'aula diversa. Per le prenotazioni adiacenti vale la stessa regola di FI3.6. Priorità: MUST, rischio tecnico: medio. Casi d'uso: UC10, UC11, UC12.
- FI3.8: Il sistema non registra una prenotazione che non rispetta i vincoli ED3, ED4 e indica il campo sbagliato. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC10, UC11.
- FI3.9: Se alcune occorrenze di una serie sono in conflitto, il sistema ne mostra una lista con il motivo (aula occupata o docente già impegnato, e con quale prenotazione). L'operatore decide se annullare tutta la serie o inserire solo le occorrenze libere. Priorità: MUST, rischio tecnico: medio. Casi d'uso: UC11.

### FI4 - Consultazione e gestione delle prenotazioni

- FI4.1: Il sistema mostra l'elenco delle prenotazioni ordinate per data e ora di inizio, con aula, docente, tipo, denominazione e orari; per le occorrenze viene evidenziata l'appartenenza ad una serie. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC13.
- FI4.2: L'operatore può filtrare le prenotazioni per aula. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC13.
- FI4.3: L'operatore può filtrare le prenotazioni per docente. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC13.
- FI4.4: L'operatore può limitare l'elenco a una data o a un intervallo di date. I filtri per aula, docente e date si possono usare insieme. Se non viene indicata nessuna data vengono mostrate le prenotazioni di oggi; se però è stato scelto un filtro per aula o per docente, vengono mostrate le sue prenotazioni da oggi in poi. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC13.
- FI4.5: L'operatore può cancellare una singola prenotazione, anche se fa parte di una serie; le altre occorrenze restano invariate. Il sistema chiede conferma. Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC14.
- FI4.6: Scelta un'occorrenza, l'operatore può cancellare tutte le occorrenze future della stessa serie. Sono future le occorrenze che iniziano (data e ora) dopo il momento della cancellazione: quelle già iniziate o finite restano in archivio. Il sistema chiede conferma e comunica il numero di occorrenze che verranno cancellate. Priorità: MUST, rischio tecnico: medio. Casi d'uso: UC15.
- FI4.7: Il sistema ha una vista calendario settimanale (lunedì-venerdì, 08:30-18:30) per un'aula o per un docente, dove ogni prenotazione è un blocco colorato in base al tipo di attività con scritta la denominazione; l'operatore può passare alla settimana prima o a quella dopo. Priorità: SHOULD, rischio tecnico: alto. Casi d'uso: UC16.
- FI4.8: L'operatore può modificare una singola prenotazione futura (aula, docente, tipo, denominazione, data, orari), con gli stessi vincoli dell'inserimento (FI3.6-FI3.8); un'occorrenza modificata rimane nella sua serie. Priorità: NICE, rischio tecnico: medio. Casi d'uso: UC17.
- FI4.9: Il sistema mostra, per una settimana scelta, la percentuale di occupazione di ogni aula (ore prenotate / 50 ore disponibili), in ordine decrescente. Priorità: NICE, rischio tecnico: basso. Casi d'uso: UC18.

### FI5 - Persistenza dell'archivio

- FI5.1: All'avvio il sistema carica automaticamente l'archivio dal file (ED5.2). Priorità: MUST, rischio tecnico: medio. Casi d'uso: nessuno (automatico).
- FI5.2: Quando l'applicazione viene chiusa normalmente il sistema salva da solo l'archivio. Priorità: MUST, rischio tecnico: medio. Casi d'uso: nessuno (automatico).
- FI5.3: L'operatore può salvare l'archivio manualmente con il comando "Salva". Priorità: MUST, rischio tecnico: basso. Casi d'uso: UC19.
- FI5.4: Se il file dell'archivio non esiste (primo avvio), il sistema parte con un archivio vuoto senza segnalare errori. Priorità: MUST, rischio tecnico: basso. Casi d'uso: nessuno (automatico).
- FI5.5: Se il file dell'archivio esiste ma risulta corrotto, il sistema lo segnala, parte con un archivio vuoto e non sovrascrive il file originale senza la conferma dell'operatore. Priorità: MUST, rischio tecnico: medio. Casi d'uso: nessuno (automatico).

FI5.1, FI5.2, FI5.4 e FI5.5 sono comportamenti che il sistema fa in automatico, non obiettivi dell'operatore: per questo non hanno un caso d'uso dedicato.