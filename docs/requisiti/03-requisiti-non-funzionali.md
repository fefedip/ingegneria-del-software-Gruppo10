# 3\. Requisiti non funzionali e vincoli

## 3.1 Requisiti non funzionali (NF)

Ogni requisito si può verificare con il controllo indicato accanto. Per la valutazione delle prestazioni utilizzeremo una macchina di riferimento con processore Intel Core Ultra 7 255H (16 core), 32 GB di RAM, sistema operativo Fedora Linux 44 e JDK 8 (Azul Zulu 8u442). I test saranno eseguiti su un archivio di riferimento formato da 8 aule, 12 docenti e 40 prenotazioni.

* ID: NF1 | Categoria: Prestazioni | Requisito: La ricerca delle aule disponibili (FI3.1) sull'archivio di riferimento deve completarsi entro 1 secondo. | Verifica: Test automatico temporizzato | Priorità: SHOULD   
* ID: NF2 | Categoria: Prestazioni | Requisito: La generazione di una serie di 12 mesi su 3 giorni settimanali (circa 150 occorrenze), comprensiva del controllo conflitti, deve richiedere al massimo 1 secondo sull'archivio di riferimento. | Verifica: Test automatico temporizzato | Priorità: SHOULD   
* ID: NF3 | Categoria: Prestazioni | Requisito: L'avvio, incluso il caricamento dell'archivio di riferimento, deve terminare entro 5 secondi. | Verifica: Test manuale cronometrato | Priorità: SHOULD   
* ID: NF4 | Categoria: Affidabilità | Requisito: Dopo il salvataggio (FI5.2, FI5.3) e il successivo riavvio, il 100% di aule, docenti, prenotazioni e serie deve risultare integro, incluse le relazioni tra i dati. | Verifica: Test automatico: salvataggio, ricaricamento, confronto | Priorità: MUST   
* ID: NF5 | Categoria: Robustezza | Requisito: Nessun dato inserito dall'operatore deve far chiudere all'improvviso l'applicazione; gli errori vanno segnalati con un messaggio (IU3.1). | Verifica: Test manuale con valori non validi e valori limite | Priorità: MUST   
* ID: NF6 | Categoria: Integrità | Requisito: L'archivio non deve mai contenere due prenotazioni in conflitto secondo FI3.6 e FI3.7. | Verifica: Test automatici di inserimento e modifica in conflitto | Priorità: MUST   
* ID: NF7 | Categoria: Usabilità | Requisito: Un utente al primo utilizzo deve poter completare una prenotazione singola in ≤ 2 minuti, senza istruzioni preliminari. | Verifica: Test manuale con almeno 3 persone che non fanno parte del gruppo | Priorità: SHOULD   
* ID: NF8 | Categoria: Manutenibilità | Requisito: La logica di dati, vincoli, ricerche e persistenza non deve dipendere da JavaFX e si deve poter testare senza avviare la GUI. | Verifica: Esecuzione dei test senza GUI | Priorità: MUST 



## 3.2 Vincoli

Ogni vincolo si può verificare con il controllo indicato accanto. Trattandosi di condizioni fissate dalla consegna e dalle tecnologie scelte per il progetto, sono tutti obbligatori (MUST) e mantengono il prefisso NF, distinti nella categoria "Vincolo".

* ID: NF9 | Categoria: Vincolo - Architettura | Requisito: L'applicazione è standalone, con un solo utente alla volta. | Verifica: Ispezione | Priorità: MUST
* ID: NF10 | Categoria: Vincolo - Interfaccia | Requisito: Ogni operazione si deve poter fare dalla GUI. | Verifica: Test manuale | Priorità: MUST
* ID: NF11 | Categoria: Vincolo - Persistenza | Requisito: La persistenza deve avvenire su file, senza DBMS esterni né database relazionali. | Verifica: Ispezione | Priorità: MUST
* ID: NF12 | Categoria: Vincolo - Tecnologia | Requisito: Il software deve utilizzare Java 8 e JavaFX per l'interfaccia grafica. | Verifica: Compilazione | Priorità: MUST
* ID: NF13 | Categoria: Vincolo - Portabilità | Requisito: L'applicazione funziona su Windows 10/11 e Linux (Fedora) con un JDK 8 che include JavaFX (Azul Zulu FX 8). | Verifica: Avvio e test manuale su entrambi i sistemi | Priorità: MUST
* ID: NF14 | Categoria: Vincolo - Build | Requisito: Compilazione e packaging si fanno con Maven (mvn clean package o Maven Wrapper) senza passaggi fatti a mano. | Verifica: Build da clone pulito | Priorità: MUST
* ID: NF15 | Categoria: Vincolo - Testing | Requisito: Tutte le classi, tranne quelle dell'interfaccia grafica, hanno test JUnit automatici che si lanciano con mvn test, e tutti i test passano. | Verifica: Esecuzione di mvn test | Priorità: MUST
* ID: NF16 | Categoria: Vincolo - Documentazione | Requisito: Le interfacce pubbliche delle classi sono documentate con commenti Doxygen, e la documentazione si genera senza errori. | Verifica: Esecuzione di doxygen | Priorità: MUST
* ID: NF17 | Categoria: Vincolo - Versionamento | Requisito: Codice sorgente e documentazione devono essere versionati con Git in un repository GitHub pubblico. | Verifica: Verifica del repository | Priorità: MUST

