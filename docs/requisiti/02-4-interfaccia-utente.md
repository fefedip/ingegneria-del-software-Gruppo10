## 2.4 Requisiti dell'interfaccia utente (IU)

I requisiti dell'interfaccia utente sono stati suddivisi in quattro aree: IU1 struttura, IU2 inserimento dati, IU3 messaggi, IU4 aspetto.

- IU1.1 (Struttura): La finestra principale ha sezioni separate per Aule, Docenti e Prenotazioni, a cui si arriva con un solo clic (es. con delle schede). Priorità: MUST.
- IU1.2 (Struttura): Gli elenchi di aule, docenti e prenotazioni sono mostrati in tabelle, con una colonna per ogni dato principale. Priorità: MUST.
- IU1.3 (Struttura): La vista calendario (FI4.7) ha una sua sezione nella finestra principale, raggiungibile come le altre. Priorità: SHOULD.
- IU1.4 (Struttura): Le statistiche di occupazione (FI4.9) hanno una loro sezione nella finestra principale, raggiungibile come le altre. Priorità: NICE.
- IU2.1 (Inserimento dati): Nei moduli di prenotazione aula e docente si scelgono da un elenco: l'operatore non deve scrivere a mano codici o e-mail. Priorità: MUST.
- IU2.2 (Inserimento dati): Ore di inizio e fine si scelgono solo tra i valori ammessi da ED3.6 e ED3.7 (fascia 08:30-18:30); le date si scelgono da un calendario. Priorità: MUST.
- IU2.3 (Inserimento dati): Nel filtro per intervallo di date (FI4.4), nel calendario della data di fine le date precedenti alla data di inizio sono oscurate e non si possono selezionare. Priorità: MUST.
- IU3.1 (Messaggi): Quando c'è un errore di validazione il campo sbagliato viene evidenziato e compare un messaggio che spiega il vincolo da rispettare (es. "La capienza deve essere un numero intero tra 1 e 1000"). Priorità: MUST.
- IU3.2 (Messaggi): Ogni eliminazione deve essere confermata dall'operatore. Priorità: MUST.
- IU4.1 (Aspetto): Nella vista calendario ogni tipo di attività ha un colore diverso, con una legenda. Priorità: SHOULD.
- IU4.2 (Aspetto): L'interfaccia è in italiano; le date sono nel formato gg/mm/aaaa e gli orari nel formato 24 ore hh:mm. Priorità: MUST.
