# Ingegneria del Software - Gruppo 10

## Prenotazione Aule 

Applicazione desktop in Java e JavaFX per gestire le aule di un dipartimento, i docenti e le prenotazioni delle aule, sia singole sia ricorrenti ogni settimana. Il programma è stato pensato solo per essere usato da una singola persona, l'operatore di segreteria. Il programma controlla che un'aula non sia prenotata due volte nella stessa fascia oraria e che un docente non sia impegnato in due attività contemporaneamente.

REALIZZATA PER: Progetto del corso di Ingegneria del Software, Università degli Studi di Salerno.

- Gestione completa di aule, docenti e prenotazioni, con ricerche e filtri.
- Prenotazioni ricorrenti fino a 12 mesi su uno o più giorni della settimana, con anteprima dei conflitti prima dell'inserimento.
- Vista calendario settimanale per aula o per docente e statistiche di occupazione delle aule.
- Salvataggio su file, automatico alla chiusura e manuale con il comando "Salva".
- 142 test JUnit su modello, servizi e persistenza, compresi i test temporizzati dei requisiti di prestazione.

## Funzionalità

**Aule e docenti**

- Inserimento, modifica ed eliminazione di aule e docenti.
- Ricerca delle aule per codice, nome o capienza minima; ricerca dei docenti per e-mail, nome o cognome.
- L'eliminazione di un'aula o di un docente cancella anche le sue prenotazioni. Prima della conferma il programma indica quante prenotazioni future verranno cancellate.

**Prenotazioni**

- Ricerca delle aule libere in una data e in una fascia oraria, con eventuale capienza minima.
- Prenotazione singola o ricorrente (dal lunedì al venerdì, dalle 8:30 alle 18:30).
- Controllo dei conflitti: aula già occupata o docente già impegnato.
- Per le serie ricorrenti, un report mostra le occorrenze in conflitto e permette di inserire solo quelle libere.
- Elenco delle prenotazioni con filtri per aula, docente e intervallo di date.
- Modifica di una singola prenotazione futura, cancellazione di una prenotazione e cancellazione delle occorrenze future di una serie.

**Calendari e Statistiche**

- Calendario settimanale per aula o per docente, con un colore per ogni tipo di attività e la relativa legenda.
- Percentuale di occupazione di ogni aula in una settimana scelta, in ordine decrescente.
