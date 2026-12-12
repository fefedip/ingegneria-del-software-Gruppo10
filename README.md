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

## Requisiti e scelte tecnologiche

- **Java 8 e JavaFX:** come richiesto dalla consegna del progetto. Ho scelto Azul Zulu FX 8 per linux perché include già JavaFX.
- **Maven:** utilizzato per automatizzare la compilazione, la gestione delle dipendenze e l'esecuzione dei test. Tutte le configurazioni le ho raccolte nel file `pom.xml`.
- **JUnit 5:** utilizzato per verificare automaticamente il funzionamento del codice e controllare che le modifiche successive non compromettano le funzionalità già implementate.

Non è necessario installare Maven manualmente: ho inserito nel repository il Maven Wrapper (`mvnw` su Linux, `mvnw.cmd` su Windows) per garantire che tutti utilizzino la stessa versione di Maven (3.9.9). Questa scelta è stata particolarmente utile visto che io e i miei compagni utilizziamo SO differenti.

Il `.gitattributes` l'ho configurato per gestire le differenze nelle terminazioni delle righe tra Windows e Linux.

## Avvio rapido

Tutti i comandi devono essere eseguiti dalla cartella principale del repository.

Clonare il repository:

```bash
git clone https://github.com/fefedip/ingegneria-del-software-Gruppo10.git
cd ingegneria-del-software-Gruppo10
```

Verificare che Java e Maven utilizzino il JDK 8 con JavaFX.

Su Linux:

```bash
java -version
./mvnw -version
```

Su Windows:

```powershell
java -version
.\mvnw.cmd -version
```

### Compilazione del progetto

Su Linux:

```bash
./mvnw clean compile
```

Su Windows:

```powershell
.\mvnw.cmd clean compile
```

### Avvio dell'applicazione

L'applicazione si può avviare direttamente da terminale, dopo aver compilato il progetto:

```bash
java -cp target/classes it.unisa.gruppo10.gui.App
```

In alternativa, in Visual Studio Code, aprire la cartella del repository, selezionare come JDK del progetto il JDK 8 con JavaFX, aprire `src/main/java/it/unisa/gruppo10/gui/App.java` e scegliere **Run**.

### Packaging del progetto

Per compilare il progetto, eseguire tutti i test e generare il file JAR:

Su Linux:

```bash
./mvnw clean package
```

Su Windows:

```powershell
.\mvnw.cmd clean package
```

Il file JAR viene generato nella cartella `target`.

### Dove vengono salvati i dati

L'archivio viene salvato nel file `archivio-prenotazioni-aule.dat`, nella cartella home dell'utente:

- Linux: `/home/<utente>/archivio-prenotazioni-aule.dat`
- Windows: `C:\Users\<utente>\archivio-prenotazioni-aule.dat`

Al primo avvio il file non esiste e l'applicazione parte con un archivio vuoto. Se il file esiste ma è danneggiato, l'applicazione lo segnala, parte con un archivio vuoto e non sovrascrive il file originale senza la conferma dell'operatore.

## Struttura del repository

```text
.mvn/
  wrapper/             Configurazione del Maven Wrapper
docs/
  requisiti/           Documento di specifica dei requisiti (SRS)
  design/              Documento di progettazione
  doxygen/             Pagina iniziale della documentazione Doxygen
documentazione/
  html/                Documentazione generata con Doxygen
src/
  main/
    java/              Codice sorgente Java
    grafica/           Schermate dell'interfaccia in formato FXML
  test/
    java/              Test automatici JUnit
target/                File generati da Maven (non versionati)
pom.xml                Configurazione Maven
mvnw                   Maven Wrapper per Linux
mvnw.cmd               Maven Wrapper per Windows
Doxyfile               Configurazione di Doxygen
.gitignore             File esclusi dal versionamento
.gitattributes         Regole per la gestione dei file in Git
README.md              Descrizione e istruzioni del progetto
```

I file FXML sono stati separati dal codice Java e si trovano in `src/main/grafica`. Il `pom.xml` li copia in `target/classes/it/unisa/gruppo10/gui` durante la build, così i controller possono caricarli con `getClass().getResource("NomeSchermata.fxml")`.

La cartella `target` viene generata automaticamente da Maven e contiene le classi compilate, le risorse grafiche, i report dei test e il file JAR dopo il packaging. Non viene quindi caricata sul repository.

## Come funziona

Il codice è diviso in quattro package, tutti dentro `it.unisa.gruppo10`:

| Package | Contenuto |
|---|---|
| `modello` | I dati: `Aula`, `Docente`, `Prenotazione`, `SerieRicorrente`, `FasciaOraria` e l'`Archivio` che li contiene. Ogni classe controlla i vincoli sui propri dati. |
| `servizi` | Le operazioni dell'operatore e le regole che riguardano più oggetti insieme, come il controllo dei conflitti e la preparazione delle serie. |
| `persistenza` | Il salvataggio dell'archivio su file e il caricamento all'avvio. |
| `gui` | I controller delle schermate JavaFX. |

Le principali dipendenze tra i package sono:

```text
gui  →  servizi  →  modello
            ↓           ↑
        persistenza ────┘
```

Anche la GUI utilizza gli oggetti del modello. I servizi accedono alla persistenza attraverso l'interfaccia `PersistenzaArchivio`, mentre `App` si occupa di creare l'implementazione concreta della persistenza e di collegare i vari componenti.

L'interfaccia segue il pattern MVC: i file FXML sono la vista, le classi `*Controller` ricevono gli eventi e chiamano i servizi. Modello, servizi e persistenza non dipendono dalla grafica.

### Esempio: inserimento di una prenotazione ricorrente

```text
L'operatore compila il modulo della prenotazione
    ↓
ModuloPrenotazioneController
    ↓
GestorePrenotazioni.preparaSerie()
    ↓
SerieRicorrente genera le date
    ↓
ControlloDisponibilita cerca i conflitti per ogni occorrenza
    ↓
AnteprimaSerie: occorrenze libere e occorrenze in conflitto
    ↓
Report dei conflitti (se presenti) e riepilogo
    ↓
Conferma dell'operatore
    ↓
GestorePrenotazioni.confermaSerie() inserisce solo le occorrenze libere
```

Fino alla conferma l'archivio non cambia: se l'operatore annulla, non viene inserito niente.

## Scelte progettuali

**Quattro package separati**

Grafica, regole sulle prenotazioni, dati e file sono aspetti diversi del programma. Tenendoli in package diversi, una modifica a una schermata non tocca il controllo dei conflitti e una modifica al formato del file non richiede modifiche all'interfaccia. Inoltre modello, servizi e persistenza non usano JavaFX e si possono testare con JUnit senza aprire finestre.

**Serie ricorrente come associazione, non come sottoclasse**

Una serie non "è una" prenotazione: è un gruppo di prenotazioni. Ogni occorrenza è quindi una `Prenotazione` normale che conosce la propria `SerieRicorrente`. In questo modo controllo dei conflitti, elenco e calendario trattano le occorrenze come tutte le altre prenotazioni, e modificare o cancellare una singola occorrenza non richiede codice speciale.

**Anteprima della serie prima dell'inserimento**

La preparazione (`preparaSerie()`) e l'inserimento (`confermaSerie()`) sono due passi separati. L'operatore vede prima quali occorrenze sono in conflitto e decide se inserire solo quelle libere o annullare tutto.

**Orologio passato dall'esterno**

I gestori che devono conoscere la data e l'ora corrente ricevono un oggetto `Clock` nel costruttore invece di chiamare direttamente `LocalDateTime.now()`. Nel programma è l'orologio di sistema, nei test è un orologio fisso: così i test che controllano se una prenotazione è futura danno sempre lo stesso risultato, in qualunque giorno vengano eseguiti.

Nei controller si usa invece direttamente l'orologio di sistema (`LocalDate.now()` e `LocalDateTime.now()`), perché l'interfaccia grafica viene testata manualmente. Durante il normale utilizzo del programma gestori e controller fanno comunque riferimento allo stesso orologio di sistema.

**Eliminazione a cascata dentro l'Archivio**

È l'`Archivio` a garantire che non restino prenotazioni di un'aula o di un docente eliminati, non il controller o il gestore. Così la regola vale in un solo punto, qualunque sia la parte del programma che chiede l'eliminazione.

**Persistenza con la serializzazione di Java**

L'intero archivio viene salvato in un solo file con `ObjectOutputStream`, compresi i collegamenti tra prenotazioni, aule, docenti e serie ricorrenti, senza scrivere codice di lettura e scrittura per ogni campo.

Il servizio di salvataggio dipende dall'interfaccia `PersistenzaArchivio` e non dalla classe concreta: per usare un altro formato di file basterebbe una nuova implementazione dell'interfaccia e utilizzarla in `App`.

## Esecuzione dei test

Il progetto utilizza JUnit 5 per i test automatici delle classi del modello, dei servizi e della persistenza.

Tutti i comandi devono essere eseguiti dalla cartella principale del repository.

### Esecuzione di tutti i test

Su Linux:

```bash
./mvnw clean test
```

Su Windows:

```powershell
.\mvnw.cmd clean test
```

Al termine dell'esecuzione, Maven mostra un riepilogo contenente:

- `Tests run`: numero di test eseguiti.
- `Failures`: numero di test con asserzioni non soddisfatte.
- `Errors`: numero di test terminati con errori.
- `Skipped`: numero di test non eseguiti.

La corretta esecuzione di tutti i test è indicata da `BUILD SUCCESS`, con zero fallimenti, errori e test saltati.

### Test prestazionali (NF1 e NF2)

La classe `PrestazioniTest`, nel package di test `it.unisa.gruppo10.prestazioni`, verifica il rispetto dei requisiti prestazionali definiti nella sezione 3.1 dell'SRS.

I test utilizzano un archivio di riferimento costituito da:

- 8 aule;
- 12 docenti;
- 40 prenotazioni.

La temporizzazione viene effettuata mediante l'annotazione JUnit:

```java
@Timeout(value = 1, unit = TimeUnit.SECONDS)
```

Il tempo necessario alla preparazione dell'archivio nel metodo `setUp()` non rientra nel timeout del singolo test.

#### Esecuzione dei soli test prestazionali

Su Linux:

```bash
./mvnw -Dtest=PrestazioniTest test
```

Su Windows:

```powershell
.\mvnw.cmd "-Dtest=PrestazioniTest" test
```

#### Consultazione dei risultati

I report generati da Maven Surefire sono disponibili nella cartella:

```text
target/surefire-reports/
```

Per visualizzare i tempi dei singoli test prestazionali su Linux:

```bash
grep '<testcase ' target/surefire-reports/TEST-it.unisa.gruppo10.prestazioni.PrestazioniTest.xml
```

Su Windows (PowerShell):

```powershell
Select-String -Path "target/surefire-reports/TEST-it.unisa.gruppo10.prestazioni.PrestazioniTest.xml" -Pattern "<testcase "
```

#### Interpretazione dei risultati

L'attributo `time` di ciascun elemento `testcase` indica il tempo registrato da Surefire, espresso in secondi.

Ad esempio:

```xml
<testcase name="testNF1RicercaAuleLibereEntroUnSecondo" time="0.031"/>
<testcase name="testNF2PreparazioneSerieEntroUnSecondo" time="0.008"/>
```

I valori corrispondono rispettivamente a 31 ms e 8 ms.

Un test prestazionale viene superato se le asserzioni risultano soddisfatte e il timeout di 1 secondo viene rispettato.

#### Risultati rilevati

| Requisito | Operazione | Tempo massimo | Tempo rilevato |
|---|---|---:|---:|
| NF1 | Ricerca delle aule disponibili | 1000 ms | 31 ms |
| NF2 | Generazione di una serie di 12 mesi su 3 giorni settimanali, incluso il controllo dei conflitti | 1000 ms | 8 ms |

I tempi riportati si riferiscono a una singola esecuzione dei test e possono variare in base all'hardware, al sistema operativo, alla JVM e al carico della macchina.

I tempi registrati da Surefire riguardano i test e non esclusivamente le chiamate ai metodi dei servizi.

La macchina di riferimento per la verifica dei requisiti prestazionali è quella specificata nell'SRS.

## Documentazione

- **Requisiti:** `docs/requisiti/`, documento di specifica dei requisiti (SRS).
- **Progettazione:** `docs/design/`, in tre parti: architettura, diagrammi delle classi, diagrammi di sequenza.
- **Codice:** commenti Doxygen con precondizioni (`@pre`), postcondizioni (`@post`) e invarianti (`@invariant`) secondo il Design by Contract.

Per rigenerare la documentazione del codice:

```bash
doxygen Doxyfile
```

La documentazione viene generata in `documentazione/html/`: per consultarla aprire `documentazione/html/index.html` nel browser.

Gli eventuali avvisi generati da Doxygen sono disponibili nel file `documentazione/avvisi.txt`.

## Gruppo 10

- Federico Di Prete
- Luca Fruncillo
- Francesco Gargiulo
- Giada Primavera