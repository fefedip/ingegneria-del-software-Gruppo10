# Prenotazione Aule - Gruppo 10

Questo è il progetto del Gruppo 10 per il corso di Ingegneria del Software.
È un'applicazione JavaFX che serve a gestire le aule, i docenti e le prenotazioni,
anche quelle che si ripetono ogni settimana.

## Su cosa l'abbiamo sviluppata

- Java 8 (abbiamo usato Zulu FX 8, che ha già JavaFX dentro)
- Maven, tramite il wrapper **mvnw** che sta nella repo, così non serve installarlo
- JUnit 5 per i test
- Fedora Linux e Windows, perché nel gruppo usiamo tutti e due

## Come è organizzato il codice

Abbiamo diviso il codice in quattro package:

- **modello**: i dati del programma (Aula, Docente, Prenotazione, SerieRicorrente...) e l'Archivio che li tiene tutti.
- **servizi**: le operazioni sui dati, per esempio inserire una prenotazione, controllare i conflitti, calcolare le statistiche.
- **persistenza**: il salvataggio e il caricamento dell'archivio su file.
- **gui**: le schermate JavaFX e i loro controller.

## Come leggere i commenti

Nei metodi abbiamo scritto i contratti come li abbiamo visti a lezione:
precondizioni (**@pre**), postcondizioni (**@post**) e invarianti (**@invariant**).
Nelle pagine delle classi li trovate come _Precondition_, _Postcondition_ e _Invariant_.

## Comandi utili

Compilare il progetto (su Windows si usa **mvnw.cmd** al posto di **./mvnw**):

    ./mvnw compile

Lanciare i test:

    ./mvnw test

Rigenerare questa documentazione (serve Doxygen installato):

    doxygen Doxyfile

## Gruppo 10

- Federico Di Prete
- Luca Fruncillo
- Francesco Gargiulo
- Giada Primavera
