Company Structure – Progetto OOP Java

a) Panoramica dell'applicazione e funzionalità

Il progetto modella una struttura aziendale composta da reparti e impiegati.
Ogni reparto può contenere altri reparti o impiegati, formando una struttura gerarchica ad albero.

Le principali funzionalità dell'applicazione sono:
	•	creazione di una struttura aziendale gerarchica
	•	stampa dell'organigramma aziendale su console
	•	iterazione di tutti gli impiegati presenti nella struttura
	•	salvataggio e caricamento dei dati da file di testo
	•	verifica del corretto funzionamento tramite test automatici

L'applicazione è pensata come demo da console, con l'obiettivo di mostrare l'uso dei principali concetti della Programmazione Orientata agli Oggetti.

⸻

b) Tecnologie e pattern utilizzati

Tecnologie utilizzate

Il progetto è sviluppato in Java.
La gestione della struttura del progetto e del ciclo di build è affidata a Maven.
I test automatici sono implementati utilizzando JUnit.

Sono inoltre utilizzati:
	•	Java Collections per la gestione delle relazioni tra oggetti
	•	Generics per rendere alcune componenti riutilizzabili
	•	File I/O per il salvataggio e il caricamento dei dati
	•	Logging per tracciare le operazioni di persistenza e gli errori

⸻

Pattern di progettazione

Composite
Il pattern Composite è utilizzato per rappresentare la struttura gerarchica dell'azienda.
L'interfaccia OrgUnit rappresenta un'unità generica, mentre Department ed Employee ne sono le implementazioni concrete.
Questo consente di trattare reparti e impiegati in modo uniforme tramite il polimorfismo.

Factory
La creazione degli oggetti di dominio è centralizzata in OrgUnitFactory (createDepartment, createEmployee).
Questo mantiene la UI (ConsoleApp) più pulita e disaccoppiata dal modello.

Iterator
Il pattern Iterator è utilizzato per attraversare la struttura gerarchica e ottenere tutti gli impiegati senza esporre la struttura interna dei reparti.
La logica di attraversamento è separata dal modello dei dati.

Exception Shielding
La classe SafeRunner intercetta tutte le eccezioni che si verificano durante l'esecuzione dell'applicazione, evitando che dettagli tecnici interni (stack trace) vengano mostrati all'utente finale.
Le eccezioni vengono registrate internamente tramite Logger, mentre all'utente viene mostrato solo un messaggio sicuro e generico.
Questo protegge l'applicazione da crash improvvisi e da fughe di informazioni sensibili.

⸻

Sicurezza e validazione dei dati

Oltre all'Exception Shielding, il progetto applica input sanitization a livello di dominio:
	•	Employee e Department validano i parametri in ingresso (name, role) rifiutando valori null o vuoti tramite IllegalArgumentException
	•	FileStorage valida il formato delle righe durante il caricamento da file, rifiutando dati malformati con messaggi di errore controllati
	•	Non sono presenti credenziali o segreti hardcoded nel codice
	•	Le eccezioni interne non vengono mai propagate con i loro dettagli originali verso l'utente finale (vedi Exception Shielding)

⸻

c) Istruzioni di setup ed esecuzione

Requisiti di sistema
	•	Java
	•	Maven

Esecuzione dei test

1. Aprire un terminale nella cartella principale del progetto (quella che contiene pom.xml)
2. Eseguire il comando : mvn clean test 

Avvio dell'applicazione

- Avviare la classe ConsoleApp
- L'applicazione stampa su console l'organigramma aziendale e l'elenco degli impiegati

⸻

d) Diagrammi UML (classi e architettura)

Diagramma delle classi

Il diagramma delle classi rappresenta le principali entità del progetto:
	•	OrgUnit come interfaccia comune
	•	Department come elemento composito
	•	Employee come elemento foglia
	•	OrgUnitFactory per la creazione degli oggetti (Factory)
	•	EmployeeIterator per l'iterazione sugli impiegati
	•	Repository<T> per la gestione generica dei dati
	•	FileStorage per la persistenza
	•	ConsoleApp come punto di avvio dell'applicazione
	•	SafeRunner per l'Exception Shielding

Diagramma architetturale

Il diagramma architetturale mostra la suddivisione del progetto in livelli logici:
	•	dominio applicativo
	•	logica di iterazione
	•	gestione input/output
	•	interfaccia utente da console

I diagrammi UML sono forniti come allegati al progetto.

⸻

e) Limitazioni note e sviluppi futuri

Limitazioni
	•	applicazione limitata a un'interfaccia testuale
	•	persistenza dei dati su file di testo semplice
	•	struttura di esempio definita direttamente nel codice

Sviluppi futuri
	•	introduzione di un menu interattivo
	•	miglioramento della validazione dei dati
	•	aggiunta di funzionalità di ricerca e modifica
	•	supporto a formati di persistenza più strutturati

⸻

Suite di test

Il progetto include una suite di test automatici sviluppata con JUnit.
I test verificano le principali funzionalità dell'applicazione, tra cui:
	•	gestione della struttura aziendale
	•	iterazione sugli impiegati
	•	persistenza dei dati