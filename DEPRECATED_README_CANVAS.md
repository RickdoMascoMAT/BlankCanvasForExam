# Canvas Bianco per Esami OOP Java

Questo è un template/canvas minimalista per gli esami di programmazione orientata agli oggetti in Java.

## Struttura del Progetto

```
src/it/exam/canvas/
├── App.java              # Classe main con menu 8 opzioni
├── domain/
│   ├── BaseItem.java     # Classe base astratta (da rinominare)
│   ├── TypeA.java        # Prima sottoclasse (da rinominare e implementare)
│   └── TypeB.java        # Seconda sottoclasse (da rinominare e implementare)
├── manager/
│   └── Registry.java     # Classe manager/registry (da rinominare e implementare)
└── util/
    └── InputUtils.java   # Utility per input da terminale (già implementate)
```

## Come Usare Questo Canvas

### 1. Leggi la Consegna dell'Esame
Prima di iniziare, leggi attentamente la traccia dell'esame per identificare:
- Le classi richieste e i loro nomi
- Gli attributi di ogni classe
- I metodi richiesti
- Il tipo di menu e le opzioni

### 2. Rinomina le Classi
Rinomina le classi secondo la consegna:
- `BaseItem` → nome della classe base (es: `Booking`, `Animal`, `Bike`, `Service`, ecc.)
- `TypeA` → nome prima sottoclasse (es: `DomesticBooking`, `Dog`, `MuscolarBike`, `Construction`)
- `TypeB` → nome seconda sottoclasse (es: `InternationalBooking`, `Cat`, `EBike`, `Electricity`)
- `Registry` → nome classe manager (es: `ReservationSystem`, `AdoptionCenter`, `Rental`, `HouseTicketServices`)

### 3. Implementa le Classi Seguendo i Commenti TODO

#### BaseItem (Classe Base)
- Aggiungi gli attributi comuni (unique_id statico, id finale, altri attributi)
- Implementa costruttori (base + con parametri)
- Implementa getter/setter per tutti gli attributi
- Implementa `toString()`, `equals()`, `compareTo()` se richiesti
- Aggiungi `Comparable` e `Cloneable` se necessari

#### TypeA e TypeB (Sottoclassi)
- Aggiungi gli attributi specifici di ogni sottoclasse
- Implementa costruttori (base + con parametri)
- Implementa getter/setter per gli attributi specifici
- Override `toString()` per includere i nuovi campi
- Override `rangeKey()` se necessario per le ricerche

#### Registry (Classe Manager)
- Implementa le due ArrayList (primaria e secondaria)
- Implementa tutti i metodi richiesti dalla consegna
- Metodi tipici: `addTypeA()`, `addTypeB()`, `findPrimary()`, `findSecondary()`, `getAllWithinRange()`, `moveToSecondary()`, `removeFromPrimary()`, `printPrimary()`, `printSecondary()`

#### App (Classe Main)
- Personalizza il testo del menu
- Implementa il loop del menu con switch-case
- Implementa metodi helper per gestire input complessi

### 4. Pattern Comuni negli Esami

#### Attributi Tipici della Classe Base:
- `unique_id` statico (inizializzato a -1)
- `id` finale (assegnato dal costruttore)
- `name`/`title`/`user` (String)
- `price`/`cost`/`basePrice` (double)
- `year`/`age` (int)

#### Metodi Tipici del Manager:
- `addTypeA()` e `addTypeB()` - aggiungono elementi alla lista primaria
- `findPrimary()` e `findSecondary()` - cercano per id
- `getAllWithinRange()` - ricerca per range di valori
- `moveToSecondary()` - sposta da lista primaria a secondaria
- `removeFromPrimary()` - rimuove dalla lista primaria
- `printPrimary()` e `printSecondary()` - stampano le liste

#### Menu Standard (8 opzioni):
1. Mostra lista primaria
2. Mostra lista secondaria  
3. Aggiungi TypeA
4. Aggiungi TypeB
5. Ricerca per range
6. Sposta elemento
7. Rimuovi elemento
8. Esci

### 5. Esempi di Conversione

**Sistema Prenotazioni Voli:**
- `BaseItem` → `Booking`
- `TypeA` → `DomesticBooking` 
- `TypeB` → `InternationalBooking`
- `Registry` → `ReservationSystem`
- Liste: `reserved`, `completed`

**Centro Adozioni:**
- `BaseItem` → `Animal`
- `TypeA` → `Dog`
- `TypeB` → `Cat` 
- `Registry` → `AdoptionCenter`
- Liste: `available`, `adopted`

### 6. File di Utilità
- `InputUtils.java` contiene metodi già implementati per leggere input dall'utente
- Usa `InputUtils.readString()`, `InputUtils.readInt()`, `InputUtils.readDouble()`, `InputUtils.readBoolean()`

## Note Importanti
- Tutti i file contengono solo commenti TODO che ti guidano nell'implementazione
- Non c'è codice da rimuovere, solo da aggiungere seguendo i commenti
- Le classi di utilità sono già complete e funzionanti
- Segui sempre le specifiche esatte della consegna dell'esame
