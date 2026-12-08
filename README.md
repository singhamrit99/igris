# igris - Portfolio
## 1. Definizione prodotto
- Bank accounts -> Conti correnti, saldo, movimenti
- Transazioni -> Entrate, uscite, trasferimenti
- Carte di Credito -> Carte, spese, saldo, scadenze, pagamenti
- Prestiti -> Prestiti, debito residuo, rate, interessi
- Mutuo -> Mutui, piano di ammortamento, rate
- Conti di investimento -> Conti broker, holdings, operazioni e valutazioni
- Impostazioni -> Valuta, preferenze, categorie e configurazioni

## 2. Requisiti Funzionali 
#### A. User & Authentication
- FR-01 — L'utente può registrarsi.
- FR-02 — L'utente può effettuare login e logout.
- FR-03 — L'utente può gestire il proprio profilo e le preferenze.
- FR-04 — L'utente può accedere esclusivamente ai propri dati.
  
#### B. Account Management
- FR-05 — L'utente può creare, modificare e archiviare conti.
- FR-06 — Ogni conto ha nome, tipo, valuta e informazioni identificative.
- FR-07 — L'utente può visualizzare il saldo di ogni conto.
- FR-08 — L'utente può gestire più conti presso istituti differenti.
  
#### C. Transactions
- FR-09 — L'utente può registrare entrate.
- FR-10 — L'utente può registrare uscite.
- FR-11 — L'utente può registrare trasferimenti tra conti.
- FR-12 — L'utente può modificare ed eliminare movimenti.
- FR-13 — L'utente può categorizzare le transazioni.
- FR-14 — L'utente può visualizzare e filtrare la cronologia.
  
#### D. Credit Cards
- FR-15 — L'utente può creare e gestire carte di credito.
- FR-16 — L'utente può registrare transazioni associate a una carta.
- FR-17 — L'utente può visualizzare il saldo dovuto sulla carta.
- FR-18 — L'utente può gestire scadenze e pagamenti.
  
#### E. Loans & Mortgages
- FR-19 — L'utente può registrare prestiti e mutui.
- FR-20 — L'utente può visualizzare capitale residuo e condizioni del finanziamento.
- FR-21 — L'utente può registrare rate e rimborsi.
  
#### F. Investments
- FR-22 — L'utente può creare conti investimento.
- FR-23 — L'utente può registrare operazioni di acquisto e vendita.
- FR-24 — L'utente può visualizzare le quantità detenute per ogni asset.
- FR-25 — Il sistema può aggiornare automaticamente i prezzi degli asset.
- FR-26 — L'utente può visualizzare il valore corrente dei propri investimenti.

FR-27 — L'utente deve poter accedere alla propria situazione finanziaria da Android, iOS e Web.
FR-28 — I dati devono essere sincronizzati tra i dispositivi.
FR-29 — Una modifica effettuata su un client deve essere visibile anche sugli altri.

## 3. Requisit non Funzionali 
Performance	Le operazioni comuni devono rispondere velocemente
Security	Un utente non deve poter accedere ai dati finanziari di un altro
Reliability	Non dobbiamo perdere o duplicare transazioni
Availability	L'applicazione deve essere accessibile e funzionante
Consistency	I saldi devono riflettere correttamente le operazioni
Scalability	Il sistema deve poter crescere senza essere riprogettato completamente
Maintainability	Il codice deve essere facile da modificare ed estendere
Usability	L'app deve essere semplice da utilizzare da tutti i client
Cross-platform consistency le regole di business e i dati devono comportarsi in modo coerente su tutte le piattaforme.

