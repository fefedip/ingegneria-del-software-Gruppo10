# 4. Casi d'uso

In questa sezione le funzionalità della 2.2 sono viste dal punto di vista dell'operatore. Ogni caso d'uso riporta l'attore coinvolto, la priorità, i requisiti collegati e i passaggi previsti, comprese le eventuali alternative.

## 4.0 Diagramma dei casi d'uso

Aule: sezione 4.1 (UC1-UC4)

Docenti: sezione 4.2 (UC5-UC8)

Disponibilità e inserimento prenotazioni: sezione 4.3 (UC9-UC12)

Consultazione, gestione prenotazioni e archivio: sezione 4.4 (UC13-UC19)

### Riepilogo

- UC1 Inserisci aula (MUST) - funzionalità: FI1.1, FI1.8
- UC2 Modifica aula (MUST) - funzionalità: FI1.2, FI1.8
- UC3 Elimina aula (MUST) - funzionalità: FI1.3
- UC4 Consulta aule (MUST) - funzionalità: FI1.4-FI1.7
- UC5 Inserisci docente (MUST) - funzionalità: FI2.1, FI2.7
- UC6 Modifica docente (MUST) - funzionalità: FI2.2, FI2.7
- UC7 Elimina docente (MUST) - funzionalità: FI2.3
- UC8 Consulta docenti (MUST) - funzionalità: FI2.4-FI2.6
- UC9 Cerca aule disponibili (MUST) - funzionalità: FI3.1, FI3.2
- UC10 Inserisci prenotazione singola (MUST, include UC12) - funzionalità: FI3.3, FI3.6-FI3.8
- UC11 Inserisci prenotazione ricorrente (MUST, include UC12) - funzionalità: FI3.4-FI3.9
- UC12 Verifica disponibilità (MUST, incluso da UC10, UC11, UC17) - funzionalità: FI3.6, FI3.7
- UC13 Consulta prenotazioni (MUST) - funzionalità: FI4.1-FI4.4
- UC14 Cancella prenotazione (MUST, esteso da UC15) - funzionalità: FI4.5
- UC15 Cancella occorrenze future della serie (MUST, estende UC14) - funzionalità: FI4.6
- UC16 Visualizza calendario settimanale (SHOULD) - funzionalità: FI4.7
- UC17 Modifica prenotazione (NICE, include UC12) - funzionalità: FI4.8
- UC18 Visualizza statistiche di occupazione (NICE) - funzionalità: FI4.9
- UC19 Salva archivio (MUST) - funzionalità: FI5.3