# 📚 PIANO DI STUDIO - Esami Java OOP

> Piano completo per padroneggiare il canvas e superare gli esami di Programmazione Object Oriented in Java

---

## 🎯 OBIETTIVO FINALE
Completare un esame tipo in **60-90 minuti** partendo dal canvas, con codice funzionante e testato.

---

## 📅 SETTIMANA 1: Fondamenti OOP (6-8 ore)

### 🔹 Teoria da rivedere (2-3 ore)

**1. Ereditarietà e Polimorfismo**
- [ ] `extends` e `super()` - come funzionano
- [ ] Quando usare `protected` vs `private`
- [ ] Override di metodi (`toString()`, `equals()`, `compareTo()`)
- [ ] Casting e gerarchia di tipi (`BaseItem`, `TypeA`, `TypeB`)

**2. Interfacce Comparable e Cloneable**
- [ ] `implements Comparable<BaseItem>` - perché parametrizzato
- [ ] `compareTo(BaseItem other)` - contratto e valori di ritorno
- [ ] `equals(Object obj)` - pattern con `instanceof` e casting
- [ ] `hashCode()` - perché serve se overridi `equals()`
- [ ] `clone()` - shallow copy e gestione `CloneNotSupportedException`

**3. Attributi Statici e Finali**
- [ ] `static int unique_id = -1` - condiviso tra tutte le istanze
- [ ] `final int id` - assegnato una sola volta nel costruttore
- [ ] Pattern di autoincremento: `this.id = ++unique_id;`

**4. ArrayList e Streams**
- [ ] `ArrayList<BaseItem>` - perché polimorfismo funziona
- [ ] `.stream().filter().sorted().collect()`
- [ ] `Collections.sort()` per ordinare liste

### 🔹 Pratica (4-5 ore)

**Esercizio 1: Analisi del BaseItem.java (1 ora)**
```java
// Apri BaseItem.java e rispondi a queste domande:
// 1. Perché unique_id è static e id è final?
// 2. Come funziona il metodo clone()?
// 3. Perché equals() usa getClass() != obj.getClass()?
// 4. A cosa serve rangeKey()? Quando va overridato?
// 5. Cosa fa compareTo()? Come cambiarlo per ordinare per prezzo?
```

**Esercizio 2: Crea 3 gerarchie semplici (3 ore)**
Implementa solo le classi (senza manager), per questi domini:
1. **Veicoli**: Vehicle (marca, modello, anno, prezzo) → Car (numPorte, bagaglio) / Moto (cilindrata, tipoGuida)
2. **Prodotti**: Product (nome, categoria, prezzo) → Book (ISBN, autore) / Electronics (garanzia, potenza)
3. **Persone**: Person (nome, età, città) → Student (matricola, corso) / Employee (stipendio, dipartimento)

Per ognuno:
- [ ] Costruttori base e con parametri
- [ ] Getter/setter per tutti gli attributi
- [ ] toString() completo
- [ ] equals() per confronto ID
- [ ] compareTo() per ordinare per prezzo/età

**Esercizio 3: Test equals e compareTo (1 ora)**
```java
// Crea main di test:
Vehicle v1 = new Car("Fiat", "Panda", 2020, 12000, 5, "Grande");
Vehicle v2 = new Car("Fiat", "Panda", 2020, 12000, 5, "Grande");
Vehicle v3 = new Moto("Ducati", "Monster", 2021, 15000, 800, "A");

System.out.println(v1.equals(v2)); // false! ID diversi
System.out.println(v1.compareTo(v3)); // negativo se v1.id < v3.id

List<Vehicle> list = Arrays.asList(v3, v1, v2);
Collections.sort(list);
list.forEach(System.out::println); // stampa ordinati per ID
```

---

## 📅 SETTIMANA 2: Gerarchie Complete (8-10 ore)

### 🔹 Teoria da rivedere (2 ore)

**1. Costruttori con ereditarietà**
- [ ] Chiamata implicita `super()` vs esplicita `super(args)`
- [ ] Ordine di inizializzazione: prima base, poi sottoclasse
- [ ] Costruttori multipli (overloading)

**2. Getter/Setter best practices**
- [ ] Naming convention: `get/set/is`
- [ ] Quando NO setter: attributi finali (id)
- [ ] Quando SI setter: tutti gli altri attributi

**3. toString() Pattern**
```java
// Pattern: concatena base + specifici
@Override
public String toString() {
    return super.toString().replace("}", "") +
           ", attributo1=" + attributo1 +
           ", attributo2=" + attributo2 +
           "}";
}
```

### 🔹 Pratica - Implementa TUTTI i 5 esami (6-8 ore)

**Esercizio 4: Flight Reservation System (2 ore)**
- [ ] `Booking` (passengerName, departureAirport, arrivalAirport, date, basePrice)
- [ ] `DomesticBooking` (baggageIncluded, region)
- [ ] `InternationalBooking` (passportNumber, borderTax, visaRequired)
- [ ] Test: crea 3 prenotazioni, stampale, ordina per prezzo

**Esercizio 5: Pet Adoption Center (1.5 ore)**
- [ ] `Animal` (name, age, breed, vaccinated)
- [ ] `Dog` (trained, size)
- [ ] `Cat` (indoor, longHair)
- [ ] Test: crea 4 animali, ordina per età

**Esercizio 6: Biblioteca (1.5 ore)**
- [ ] `BaseItem` (titolo, autore, anno)
- [ ] `Libro` (ISBN, DOI)
- [ ] `Fumetto` (tipologia)
- [ ] `CD` (numBrani, durata)
- [ ] Test: crea 5 items, ordina per anno

**Esercizio 7: Car Dealer (2 ore)**
- [ ] `Car` (VIN, marca, modello, anno, chilometraggio, prezzo)
- [ ] Implementa toString() con formatter:
  ```java
  String formatter = "| %-6s | %-15s | %-15s | %-5d | %-8d | $%.2f |";
  return String.format(formatter, VIN, marca, modello, anno, chilometraggio, prezzo);
  ```
- [ ] Test formattazione output

**Esercizio 8: Gym Membership (1 ora)**
- [ ] `Membership` (memberName, startDate, durationMonths, monthlyFee, isPaid)
- [ ] `BasicMembership` (accessHours, lockerIncluded)
- [ ] `PremiumMembership` (personalTrainerSessions, spaAccess, nutritionPlan)

**📝 Checkpoint Settimana 2:**
- Sai creare le 3 classi per qualsiasi dominio in < 30 minuti
- toString() è completo e leggibile
- equals() confronta per ID
- compareTo() ordina come richiesto (default: ID)

---

## 📅 SETTIMANA 3: Manager Pattern (8-10 ore)

### 🔹 Teoria da rivedere (2-3 ore)

**1. Liste e Polimorfismo**
```java
List<BaseItem> primary = new ArrayList<>();
primary.add(new TypeA(...)); // OK - polimorfismo
primary.add(new TypeB(...)); // OK - polimorfismo
```

**2. Stream API per ricerche**
```java
// find per ID
return primary.stream()
    .filter(item -> item.getId() == id)
    .findFirst()
    .orElse(null);

// filter per range + ordinamento
return allItems.stream()
    .filter(item -> item.rangeKey() >= min && item.rangeKey() <= max)
    .sorted()
    .collect(Collectors.toList());
```

**3. Semantica delle due liste**
- **Primary**: Riservati, Disponibili, In biblioteca, In vendita, Attivi
- **Secondary**: Completati, Adottati, In prestito, Venduti, Scaduti
- Le operazioni "completa/adotta/vendi" = sposta da primary a secondary
- Le operazioni "cancella/rimuovi" = elimina da primary

### 🔹 Pratica - Implementa i Manager (5-7 ore)

**Esercizio 9: ReservationSystem per voli (2 ore)**
```java
class ReservationSystem {
    private List<Booking> reserved;
    private List<Booking> completed;
    
    // Implementa:
    // - addDomesticBooking(Scanner sc)
    // - addInternationalBooking(Scanner sc)
    // - findReserved(int id)
    // - findCompleted(int id)
    // - getAllWithinPrice(double p1, double p2)
    // - completeBooking(int id) -> sposta da reserved a completed
    // - cancelBooking(int id) -> rimuove da reserved
    // - printReserved(), printCompleted()
}
```

**Esercizio 10: AdoptionCenter per animali (1.5 ore)**
```java
class AdoptionCenter {
    private List<Animal> available;
    private List<Animal> adopted;
    
    // Implementa come sopra, con:
    // - addDog, addCat
    // - getAllWithinAge
    // - adoptAnimal, returnAnimal (sposta avanti/indietro!)
}
```

**Esercizio 11: Biblioteca (1.5 ore)**
```java
class Biblioteca {
    private List<BaseItem> inBiblioteca;
    private List<BaseItem> inPrestito; // o servizi erogati
    
    // Implementa:
    // - addBook, addCD, addFumetto
    // - findTitle(String title)
    // - getAllWithinYears(int y1, int y2)
    // - getAllWithinTitles(String t1, String t2) // range alfabetico!
    // - removeItem(String title) -> return count
    // - removeItems(int year) -> rimuove tutti di quell'anno
    // - getSorted() -> ritorna lista ordinata
}
```

**Esercizio 12: CarDealer + File I/O (2 ore)**
```java
class CarDealer {
    private List<Car> database;
    
    // Implementa:
    // - addCar(Car c)
    // - findCar(String VIN)
    // - deleteCar(String VIN)
    // - findCarRange(double m1, double m2)
    // - printAllCars() con header tabella
    // - readFrom(String filename) -> File I/O!
    // - writeTo(String filename)
}

// Test:
// 1. Crea database.txt con 3 auto
// 2. Leggi da file
// 3. Aggiungi 2 auto manualmente
// 4. Scrivi su database_new.txt
```

**📝 Checkpoint Settimana 3:**
- Sai implementare tutte le operazioni del manager in < 40 minuti
- Stream API per find/filter/sort sono chiari
- File I/O (readFrom/writeTo) funziona per Car Dealer
- Capisci quando serve moveToSecondary vs removeFromPrimary

---

## 📅 SETTIMANA 4: Menu CLI e Input (6-8 ore)

### 🔹 Teoria da rivedere (1-2 ore)

**1. Scanner e Input Validation**
```java
Scanner sc = new Scanner(System.in);

// Problema: nextInt() lascia \n nel buffer!
int num = sc.nextInt(); // ❌
String str = sc.nextLine(); // legge stringa vuota!

// Soluzione: sempre nextLine() + parsing
String line = sc.nextLine().trim();
int num = Integer.parseInt(line); // ✅
```

**2. InputUtils Pattern**
```java
// Utilizza i metodi già pronti in InputUtils.java:
String nome = InputUtils.readString(sc, "Nome: ");
int eta = InputUtils.readInt(sc, "Età: "); // con retry automatico
double prezzo = InputUtils.readDouble(sc, "Prezzo: ");
boolean flag = InputUtils.readBoolean(sc, "Incluso? (y/n): ");
```

**3. Menu Loop Pattern**
```java
boolean running = true;
while (running) {
    System.out.println(MENU);
    int choice = InputUtils.readInt(sc, "Scelta: ");
    
    switch (choice) {
        case 1 -> metodo1();
        case 2 -> metodo2();
        // ...
        case 8 -> {
            running = false;
            System.out.println("Arrivederci!");
        }
        default -> System.out.println("Opzione non valida");
    }
}
sc.close();
```

### 🔹 Pratica - Implementa Menu Completi (4-6 ore)

**Esercizio 13: Menu Reservation System (1.5 ore)**
```java
// Opzioni:
// 1) Mostra prenotazioni riservate
// 2) Mostra prenotazioni completate
// 3) Aggiungi prenotazione domestica
// 4) Aggiungi prenotazione internazionale
// 5) Cerca per range di prezzo
// 6) Completa prenotazione (sposta)
// 7) Cancella prenotazione (rimuovi)
// 8) Esci

// Test completo:
// - Aggiungi 2 domestiche, 2 internazionali
// - Cerca per prezzo 100-500
// - Completa 1 prenotazione
// - Cancella 1 prenotazione
// - Stampa entrambe le liste
```

**Esercizio 14: Menu Adoption Center (1.5 ore)**
```java
// Opzioni come sopra, adattate per:
// - addDog/addCat
// - getAllWithinAge
// - adoptAnimal (sposta da available ad adopted)
// - returnAnimal (riporta da adopted ad available)

// Test edge cases:
// - Adotta animale che non esiste (ID sbagliato)
// - Cerca range età vuoto (es: 1-2 anni)
```

**Esercizio 15: Menu Gym Membership (1.5 ore)**
```java
// Opzioni:
// 1) Mostra abbonamenti attivi
// 2) Mostra abbonamenti scaduti
// 3) Aggiungi abbonamento basic
// 4) Aggiungi abbonamento premium
// 5) Cerca per range costo mensile
// 6) Fai scadere abbonamento
// 7) Segna come pagato (nuovo metodo!)
// 8) Esci

// Implementa markAsPaid:
public boolean markAsPaid(int id) {
    Membership m = findActive(id);
    if (m == null) return false;
    m.setIsPaid(true);
    return true;
}
```

**Esercizio 16: Menu Biblioteca (1.5 ore)**
```java
// Opzioni:
// 1) Mostra contenuto biblioteca
// 2) Aggiungi libro
// 3) Aggiungi CD
// 4) Aggiungi fumetto (nuova opzione!)
// 5) Cerca tra due anni
// 6) Cerca tra due titoli (alfabetico!)
// 7) Elimina per titolo
// 8) Elimina per anno

// Note: questo esame ha 3 sottoclassi invece di 2!
// Menu diventa a 9-10 opzioni o accorpi add in uno solo
```

**📝 Checkpoint Settimana 4:**
- Menu loop funziona senza crash
- InputUtils gestisce errori di input
- Tutti i metodi del manager sono collegati al menu
- Edge cases gestiti (ID non trovato, liste vuote, ecc.)

---

## 📅 SETTIMANA 5: Simulazioni Cronometrate (4-6 ore)

### 🎯 Obiettivo: < 90 minuti per esame completo

**Setup Simulazione:**
1. Apri `consegneEsamiPassati.txt` e scegli un esame a caso
2. Fai copia del canvas in una nuova cartella (es: `Simulazione1_GymMembership`)
3. Imposta timer di 90 minuti
4. Completa l'esame senza guardare soluzioni
5. Compila e testa con tutti gli scenari

**Simulazione 1: Gym Membership (2 ore)**
- [ ] Tempo: _____ minuti (target: < 90)
- [ ] Compilazione OK senza errori
- [ ] Tutti i metodi implementati
- [ ] Menu funziona
- [ ] Test con 5+ abbonamenti
- [ ] Note: cosa è andato male? _____________________

**Simulazione 2: Pet Adoption Center (1.5 ore)**
- [ ] Tempo: _____ minuti (target: < 80)
- [ ] Miglioramenti rispetto a Simulazione 1?

**Simulazione 3: Flight Reservation System (1.5 ore)**
- [ ] Tempo: _____ minuti (target: < 75)

**Simulazione 4: Biblioteca (2 ore - più complesso)**
- [ ] Tempo: _____ minuti
- [ ] Note: 3 sottoclassi + metodi extra (range titoli, remove per anno)

**Simulazione 5: Car Dealer (2 ore - con File I/O)**
- [ ] Tempo: _____ minuti
- [ ] File I/O funziona correttamente

### ⏱️ Breakdown temporale ideale (90 min):
- **0-15 min**: Lettura consegna + pianificazione (quali classi, quali attributi)
- **15-35 min**: Implementazione 3 classi (base + 2 sottoclassi)
- **35-55 min**: Implementazione manager (8-10 metodi)
- **55-70 min**: Menu CLI + metodi input
- **70-80 min**: Compilazione + fix errori
- **80-90 min**: Test completo con tutti gli scenari

---

## 📅 PRE-ESAME: Checklist Finale (2-3 ore)

### 📋 Checklist Codice Obbligatorio

**Classe Base:**
- [ ] `private static int unique_id = -1;`
- [ ] `private final int id;`
- [ ] Costruttore: `this.id = ++unique_id;`
- [ ] `implements Comparable<BaseItem>, Cloneable`
- [ ] Metodi: `compareTo()`, `equals()`, `hashCode()`, `clone()`, `toString()`
- [ ] `public double rangeKey()` - override se serve per prezzo/età/anno

**Sottoclassi (TypeA, TypeB):**
- [ ] `extends BaseItem`
- [ ] Attributi privati specifici
- [ ] Costruttore base: `super();`
- [ ] Costruttore completo: `super(args base);`
- [ ] Getter/setter per tutti gli attributi
- [ ] Override `toString()` che include super + attributi specifici

**Manager/Registry:**
- [ ] Due `ArrayList<BaseItem>`
- [ ] Costruttore inizializza liste vuote
- [ ] `findPrimary(int id)` e `findSecondary(int id)`
- [ ] `getAllWithinRange(double v1, double v2)` con stream + filter + sorted
- [ ] `moveToSecondary(int id)` - rimuove da primary, aggiunge a secondary
- [ ] `removeFromPrimary(int id)`
- [ ] `addTypeAFromInput(Scanner sc)` e `addTypeBFromInput(Scanner sc)`
- [ ] `printPrimary()` e `printSecondary()`
- [ ] (Opzionale) `seedDemo()` per dati iniziali

**App (Main):**
- [ ] Menu con 8 opzioni chiaramente etichettate
- [ ] Loop `while(running)` con switch-case
- [ ] Helper methods: `handleRangeQuery`, `handleMove`, `handleRemove`
- [ ] Scanner chiuso alla fine: `sc.close()`

### 🚀 Comandi Compilazione (PowerShell)
```powershell
# Crea cartella output
New-Item -ItemType Directory -Force -Path out | Out-Null

# Compila tutto
javac -d out -sourcepath src $(Get-ChildItem -Recurse -Filter *.java src | % { $_.FullName })

# Esegui (modifica package/classe se necessario)
java -cp out it.exam.canvas.App
```

### 🎯 Checklist Comportamento

**Test Scenario 1: Aggiunta elementi**
- [ ] Aggiungi 2 TypeA e 2 TypeB manualmente
- [ ] Stampa lista primary - verifica che ci siano 4 elementi
- [ ] Verifica che gli ID siano progressivi (0, 1, 2, 3)

**Test Scenario 2: Range query**
- [ ] Cerca range che include alcuni elementi
- [ ] Cerca range vuoto
- [ ] Cerca range che include tutti
- [ ] Verifica che risultato sia ordinato

**Test Scenario 3: Move e Remove**
- [ ] Sposta 1 elemento da primary a secondary
- [ ] Stampa entrambe le liste - verifica spostamento
- [ ] Prova spostare ID inesistente - deve ritornare false
- [ ] Rimuovi 1 elemento da primary
- [ ] Stampa - verifica rimozione

**Test Scenario 4: Edge cases**
- [ ] Liste vuote stampano "[Lista vuota]"
- [ ] Input non validi sono gestiti (es: stringa invece di int)
- [ ] ID negativi/grandi gestiti correttamente

### 📚 Ripasso Lampo (30 min prima dell'esame)

**Concetti chiave da ripassare:**
1. Pattern ID autoincrementale: `this.id = ++unique_id;`
2. Chiamata super nei costruttori: `super(args);`
3. Override toString: `super.toString().replace("}", "") + nuovi campi`
4. Stream filter: `.filter(item -> condizione).sorted().collect(Collectors.toList())`
5. Move semantics: `remove(item)` poi `add(item)` nell'altra lista
6. InputUtils: sempre usare per evitare errori di parsing

**Errori comuni da evitare:**
- ❌ Dimenticare `++unique_id` nel costruttore base
- ❌ Non chiamare `super()` nei costruttori sottoclassi
- ❌ Getter/setter per id (no! è final)
- ❌ `sc.nextInt()` seguito da `sc.nextLine()` (usa solo InputUtils!)
- ❌ Non importare `java.util.stream.Collectors`
- ❌ `return primary.remove(item);` invece di `return primary.remove(findPrimary(id));`

---

## 🎓 BONUS: Funzionalità Opzionali

> Implementa solo se hai tempo avanzato (20-30 min)!

### 1. Ordinamento Personalizzato
```java
// In BaseItem, cambia compareTo per ordinare per prezzo:
@Override
public int compareTo(BaseItem other) {
    return Double.compare(this.rangeKey(), other.rangeKey());
}

// In Manager, ordina prima di stampare:
public void printPrimary() {
    Collections.sort(primary);
    primary.forEach(System.out::println);
}
```

### 2. JavaDoc Minimale
```java
/**
 * Rappresenta una prenotazione generica.
 * @author Il Tuo Nome
 */
public abstract class Booking implements Comparable<Booking>, Cloneable {
    /**
     * Aggiunge una prenotazione domestica.
     * @param sc Scanner per input utente
     */
    public void addDomesticBooking(Scanner sc) { ... }
}
```

### 3. Metodi Extra (es: Gym Membership)
```java
// Calcola fatturato mensile
public double calculateTotalRevenue() {
    return primary.stream()
        .filter(m -> ((Membership)m).isPaid())
        .mapToDouble(m -> ((Membership)m).getMonthlyFee())
        .sum();
}
```

### 4. File I/O Template (Car Dealer)
```java
public void readFrom(String filename) throws IOException {
    BufferedReader br = new BufferedReader(new FileReader(filename));
    String line;
    while ((line = br.readLine()) != null) {
        String[] parts = line.split("\\s+");
        // Parse parts e crea oggetto
        database.add(new Car(parts[0], parts[1], ...));
    }
    br.close();
}

public void writeTo(String filename) throws IOException {
    PrintWriter pw = new PrintWriter(new FileWriter(filename));
    for (Car c : database) {
        pw.println(c.getVIN() + " " + c.getMarca() + " ...);
    }
    pw.close();
}
```

---

## ✅ CHECKLIST FINALE GIORNO ESAME

### Prima di iniziare:
- [ ] Canvas copiato in cartella esame
- [ ] JDK configurato, comandi `javac`/`java` funzionano
- [ ] InputUtils.java copiato
- [ ] Timer pronto (90 min)

### Durante l'esame:
- [ ] Leggi consegna 2 volte - sottolinea attributi chiave
- [ ] Pianifica nomi classi/attributi (5 min)
- [ ] Implementa classe base PRIMA delle sottoclassi
- [ ] Compila ogni 15 minuti per verificare errori
- [ ] Testa dopo manager completo, non alla fine

### Dopo aver finito (se rimane tempo):
- [ ] Rileggi consegna - hai implementato tutto?
- [ ] Test tutti gli scenari del menu
- [ ] Verifica che liste primaria/secondaria funzionano
- [ ] Aggiungi seedDemo con 2 elementi se richiesto
- [ ] (Opzionale) JavaDoc/ordinamento/metodi extra

---

## 🏆 OBIETTIVO RAGGIUNTO SE:
- ✅ Completi simulazioni in < 90 minuti
- ✅ Codice compila senza errori
- ✅ Tutti i metodi richiesti sono implementati
- ✅ Menu CLI funziona per tutti i casi
- ✅ Edge cases gestiti (ID non trovato, liste vuote)
- ✅ Capisci ogni riga di codice che scrivi

**Buono studio e in bocca al lupo! 🍀**

