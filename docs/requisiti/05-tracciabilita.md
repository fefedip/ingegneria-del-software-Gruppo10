# 5. Tracciabilità

Questa sezione collega ogni requisito agli altri requisiti e ai casi d'uso da cui dipende. Per ora riportiamo solo i collegamenti che si ricavano dalle sezioni 2, 3 e 4. I componenti (package, classi, metodi) e i casi di test li aggiungeremo man mano: i componenti dopo il design (7/12), i test dopo implementazione e testing (14/12).

## 5.1 Funzionalità individuali

Per ogni funzionalità sono indicati la priorità, i casi d'uso, i business flow in cui compare e i dati che usa. FI5.1, FI5.2, FI5.4 e FI5.5 non hanno un caso d'uso perché il sistema le esegue in automatico.

- FI1.1 (MUST) -> casi d'uso: UC1 | business flow: BF1 | dati: ED2
- FI1.2 (MUST) -> casi d'uso: UC2 | business flow: BF1 | dati: ED2
- FI1.3 (MUST) -> casi d'uso: UC3 | business flow: BF1, BF4 | dati: ED2, ED3, ED4
- FI1.4 (MUST) -> casi d'uso: UC4 | business flow: - | dati: ED2
- FI1.5 (MUST) -> casi d'uso: UC4 | business flow: - | dati: ED2
- FI1.6 (MUST) -> casi d'uso: UC4 | business flow: - | dati: ED2
- FI1.7 (MUST) -> casi d'uso: UC4 | business flow: - | dati: ED2
- FI1.8 (MUST) -> casi d'uso: UC1, UC2 | business flow: - | dati: ED2
- FI2.1 (MUST) -> casi d'uso: UC5 | business flow: BF1 | dati: ED1
- FI2.2 (MUST) -> casi d'uso: UC6 | business flow: BF1 | dati: ED1
- FI2.3 (MUST) -> casi d'uso: UC7 | business flow: BF1, BF4 | dati: ED1, ED3, ED4
- FI2.4 (MUST) -> casi d'uso: UC8 | business flow: - | dati: ED1
- FI2.5 (MUST) -> casi d'uso: UC8 | business flow: - | dati: ED1
- FI2.6 (MUST) -> casi d'uso: UC8 | business flow: - | dati: ED1
- FI2.7 (MUST) -> casi d'uso: UC5, UC6 | business flow: - | dati: ED1
- FI3.1 (MUST) -> casi d'uso: UC9 | business flow: BF2, BF3 | dati: ED2, ED3
- FI3.2 (MUST) -> casi d'uso: UC9 | business flow: BF2 | dati: ED2, ED3
- FI3.3 (MUST) -> casi d'uso: UC10 | business flow: BF2 | dati: ED3
- FI3.4 (MUST) -> casi d'uso: UC11 | business flow: BF3 | dati: ED3, ED4
- FI3.5 (SHOULD) -> casi d'uso: UC11 | business flow: BF3 | dati: ED3, ED4
- FI3.6 (MUST) -> casi d'uso: UC10, UC11, UC12 | business flow: - | dati: ED3
- FI3.7 (MUST) -> casi d'uso: UC10, UC11, UC12 | business flow: - | dati: ED3
- FI3.8 (MUST) -> casi d'uso: UC10, UC11 | business flow: - | dati: ED3, ED4
- FI3.9 (MUST) -> casi d'uso: UC11 | business flow: BF3 | dati: ED3, ED4
- FI4.1 (MUST) -> casi d'uso: UC13 | business flow: BF5 | dati: ED3, ED4
- FI4.2 (MUST) -> casi d'uso: UC13 | business flow: BF5 | dati: ED3
- FI4.3 (MUST) -> casi d'uso: UC13 | business flow: BF5 | dati: ED3
- FI4.4 (MUST) -> casi d'uso: UC13 | business flow: BF5 | dati: ED3
- FI4.5 (MUST) -> casi d'uso: UC14 | business flow: BF4 | dati: ED3, ED4
- FI4.6 (MUST) -> casi d'uso: UC15 | business flow: BF4 | dati: ED3, ED4
- FI4.7 (SHOULD) -> casi d'uso: UC16 | business flow: BF5 | dati: ED3
- FI4.8 (NICE) -> casi d'uso: UC17 | business flow: - | dati: ED3
- FI4.9 (NICE) -> casi d'uso: UC18 | business flow: - | dati: ED2, ED3
- FI5.1 (MUST) -> casi d'uso: - | business flow: BF6 | dati: ED5
- FI5.2 (MUST) -> casi d'uso: - | business flow: BF6 | dati: ED5
- FI5.3 (MUST) -> casi d'uso: UC19 | business flow: BF6 | dati: ED5
- FI5.4 (MUST) -> casi d'uso: - | business flow: - | dati: ED5
- FI5.5 (MUST) -> casi d'uso: - | business flow: - | dati: ED5

## 5.2 Business flow

- BF1 (MUST) -> funzionalità: FI1.1, FI1.2, FI1.3, FI2.1, FI2.2, FI2.3 | casi d'uso: UC1, UC2, UC3, UC5, UC6, UC7
- BF2 (MUST) -> funzionalità: FI3.1, FI3.2, FI3.3 | casi d'uso: UC9, UC10, UC12
- BF3 (MUST) -> funzionalità: FI3.1, FI3.4, FI3.5, FI3.9 | casi d'uso: UC9, UC11, UC12
- BF4 (MUST) -> funzionalità: FI1.3, FI2.3, FI4.5, FI4.6 | casi d'uso: UC3, UC7, UC14, UC15
- BF5 (MUST) -> funzionalità: FI4.1, FI4.2, FI4.3, FI4.4, FI4.7 | casi d'uso: UC13, UC16
- BF6 (MUST) -> funzionalità: FI5.1, FI5.2, FI5.3 | casi d'uso: UC19

## 5.3 Requisiti sui dati

Qui c'è il collegamento al contrario: per ogni entità, le funzionalità e i casi d'uso che la usano.

- ED1 Docente -> funzionalità: FI2.1-FI2.7 | casi d'uso: UC5-UC8
- ED2 Aula -> funzionalità: FI1.1-FI1.8, FI3.1, FI3.2, FI4.9 | casi d'uso: UC1, UC2, UC3, UC4, UC9, UC18
- ED3 Prenotazione -> funzionalità: FI1.3, FI2.3, FI3.1-FI3.9, FI4.1-FI4.9 | casi d'uso: UC3, UC7, UC9-UC18
- ED4 Serie ricorrente -> funzionalità: FI1.3, FI2.3, FI3.4, FI3.5, FI3.8, FI3.9, FI4.1, FI4.5, FI4.6 | casi d'uso: UC3, UC7, UC11, UC13, UC14, UC15
- ED5 Archivio -> funzionalità: FI5.1-FI5.5 | casi d'uso: UC19

## 5.4 Interfaccia utente

- IU1.1 (MUST) -> riguarda tutta la finestra principale (sezioni Aule, Docenti, Prenotazioni)
- IU1.2 (MUST) -> funzionalità: FI1.4, FI2.4, FI4.1 | casi d'uso: UC4, UC8, UC13
- IU1.3 (SHOULD) -> funzionalità: FI4.7 | casi d'uso: UC16
- IU1.4 (NICE) -> funzionalità: FI4.9 | casi d'uso: UC18
- IU2.1 (MUST) -> funzionalità: FI3.3, FI3.4, FI4.8 | casi d'uso: UC10, UC11, UC17
- IU2.2 (MUST) -> dati: ED3.6, ED3.7 | casi d'uso: UC9, UC10, UC11, UC17
- IU2.3 (MUST) -> funzionalità: FI4.4 | casi d'uso: UC13
- IU3.1 (MUST) -> funzionalità: FI1.8, FI2.7, FI3.8 | non funzionali: NF5 | casi d'uso: UC1, UC2, UC5, UC6, UC10, UC11
- IU3.2 (MUST) -> funzionalità: FI1.3, FI2.3, FI4.5, FI4.6 | casi d'uso: UC3, UC7, UC14, UC15
- IU4.1 (SHOULD) -> funzionalità: FI4.7 | dati: ED3.3 | casi d'uso: UC16
- IU4.2 (MUST) -> riguarda tutta l'interfaccia

## 5.5 Requisiti non funzionali e vincoli

Il metodo di verifica è quello scritto nella sezione 3.

- NF1 (SHOULD) -> funzionalità: FI3.1 | casi d'uso: UC9 | verifica: Test automatico temporizzato
- NF2 (SHOULD) -> funzionalità: FI3.4, FI3.6, FI3.7 | casi d'uso: UC11 | verifica: Test automatico temporizzato
- NF3 (SHOULD) -> funzionalità: FI5.1 | casi d'uso: - | verifica: Test manuale cronometrato
- NF4 (MUST) -> funzionalità: FI5.1, FI5.2, FI5.3 | casi d'uso: UC19 | verifica: Test automatico: salvataggio, ricaricamento, confronto
- NF5 (MUST) -> interfaccia: IU3.1 | casi d'uso: - | verifica: Test manuale con valori non validi e valori limite
- NF6 (MUST) -> funzionalità: FI3.6, FI3.7 | casi d'uso: UC10, UC11, UC12, UC17 | verifica: Test automatici di inserimento e modifica in conflitto
- NF7 (SHOULD) -> funzionalità: FI3.3 | casi d'uso: UC10 | verifica: Test manuale con almeno 3 persone che non fanno parte del gruppo
- NF8 (MUST) -> riguarda la struttura del codice | verifica: Esecuzione dei test senza GUI
- NF9 (MUST, vincolo) -> verifica: Ispezione
- NF10 (MUST, vincolo) -> verifica: Test manuale
- NF11 (MUST, vincolo) -> funzionalità: FI5.1-FI5.5 | dati: ED5 | verifica: Ispezione
- NF12 (MUST, vincolo) -> verifica: Compilazione
- NF13 (MUST, vincolo) -> verifica: Avvio e test manuale su entrambi i sistemi
- NF14 (MUST, vincolo) -> verifica: Build da clone pulito
- NF15 (MUST, vincolo) -> verifica: Esecuzione di mvn test
- NF16 (MUST, vincolo) -> verifica: Esecuzione di doxygen
- NF17 (MUST, vincolo) -> verifica: Verifica del repository