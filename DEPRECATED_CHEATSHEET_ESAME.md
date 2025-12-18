# 🚀 CHEATSHEET ESAME - Riferimento Rapido

> Da stampare e tenere sott'occhio durante l'esame!

---

## ⚡ PATTERN DA MEMORIZZARE

### 1️⃣ ID Autoincrementale (SEMPRE uguale)
```java
public abstract class BaseItem {
    private static int unique_id = -1;  // STATIC!
    private final int id;                // FINAL!
    
    protected BaseItem() {
        this.id = ++unique_id;  // Pre-incremento!
    }
    
    public int getId() {
        return id;  // NO setter per id!
    }
}
```

### 2️⃣ Implementa Comparable (SEMPRE uguale)
```java
@Override
public int compareTo(BaseItem other) {
    // Default: ordina per ID
    return Integer.compare(this.id, other.id);
    
    // Variante: ordina per prezzo/età (cambia rangeKey prima!)
    // return Double.compare(this.rangeKey(), other.rangeKey());
}
```

### 3️⃣ Implementa Cloneable (SEMPRE uguale)
```java
@Override
public BaseItem clone() {
    try {
        return (BaseItem) super.clone();
    } catch (CloneNotSupportedException e) {
        throw new AssertionError("Clone not supported", e);
    }
}
```

### 4️⃣ Override equals (SEMPRE uguale)
```java
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    BaseItem other = (BaseItem) obj;
    return id == other.id;
}

@Override
public int hashCode() {
    return Integer.hashCode(id);
}
```

### 5️⃣ Override toString (PERSONALIZZA)
```java
@Override
public String toString() {
    return getClass().getSimpleName() + "{id=" + id +
           ", nome='" + nome + "'" +
           ", categoria='" + categoria + "'" +
           ", prezzo=" + prezzo +
           "}";
}
```

### 6️⃣ rangeKey per Ricerche Range (PERSONALIZZA SE SERVE)
```java
// Default: usa ID
public double rangeKey() {
    return this.id;
}

// Per ricerche per PREZZO: override in BaseItem
public double rangeKey() {
    return this.basePrice;
}

// Per ricerche per ETÀ: override in BaseItem
public double rangeKey() {
    return this.age;
}

// Per ricerche per ANNO: override in BaseItem
public double rangeKey() {
    return this.year;
}
```

---

## 🏗️ STRUTTURA SOTTOCLASSI

### TypeA extends BaseItem (esempio: DomesticBooking)
```java
public class TypeA extends BaseItem {
    // Attributi specifici
    private boolean attributo1;
    private String attributo2;
    
    // Costruttore base
    public TypeA() {
        super();  // SEMPRE chiamare super()!
    }
    
    // Costruttore con parametri
    public TypeA(String nome, double prezzo, boolean attr1, String attr2) {
        super();  // o super(nome, prezzo) se BaseItem ha costruttore
        this.attributo1 = attr1;
        this.attributo2 = attr2;
    }
    
    // Getter/Setter
    public boolean isAttributo1() { return attributo1; }
    public void setAttributo1(boolean attributo1) { this.attributo1 = attributo1; }
    public String getAttributo2() { return attributo2; }
    public void setAttributo2(String attributo2) { this.attributo2 = attributo2; }
    
    // Override toString
    @Override
    public String toString() {
        return super.toString().replace("}", "") +
               ", attributo1=" + attributo1 +
               ", attributo2='" + attributo2 + "'" +
               "}";
    }
}
```

---

## 📦 MANAGER/REGISTRY - Metodi Standard

### Struttura Base
```java
public class Registry {
    private final List<BaseItem> primary;    // Lista primaria
    private final List<BaseItem> secondary;  // Lista secondaria
    
    public Registry() {
        this.primary = new ArrayList<>();
        this.secondary = new ArrayList<>();
    }
}
```

### findPrimary / findSecondary (SEMPRE uguali)
```java
public BaseItem findPrimary(int id) {
    return primary.stream()
        .filter(item -> item.getId() == id)
        .findFirst()
        .orElse(null);
}

public BaseItem findSecondary(int id) {
    return secondary.stream()
        .filter(item -> item.getId() == id)
        .findFirst()
        .orElse(null);
}
```

### getAllWithinRange (SEMPRE uguale)
```java
public List<BaseItem> getAllWithinRange(double val1, double val2) {
    double min = Math.min(val1, val2);
    double max = Math.max(val1, val2);
    
    List<BaseItem> allItems = new ArrayList<>();
    allItems.addAll(primary);
    allItems.addAll(secondary);
    
    return allItems.stream()
        .filter(item -> {
            double key = item.rangeKey();
            return key >= min && key <= max;
        })
        .sorted()
        .collect(Collectors.toList());
}

// IMPORT: import java.util.stream.Collectors;
```

### moveToSecondary (SEMPRE uguale)
```java
public boolean moveToSecondary(int id) {
    BaseItem item = findPrimary(id);
    if (item == null) return false;
    primary.remove(item);
    secondary.add(item);
    return true;
}
```

### removeFromPrimary (SEMPRE uguale)
```java
public boolean removeFromPrimary(int id) {
    BaseItem item = findPrimary(id);
    if (item == null) return false;
    return primary.remove(item);
}
```

### printPrimary / printSecondary (SEMPRE uguali)
```java
public void printPrimary() {
    if (primary.isEmpty()) {
        System.out.println("[Lista primaria vuota]");
        return;
    }
    System.out.println("=== Lista Primaria ===");
    primary.stream().sorted().forEach(System.out::println);
}

public void printSecondary() {
    if (secondary.isEmpty()) {
        System.out.println("[Lista secondaria vuota]");
        return;
    }
    System.out.println("=== Lista Secondaria ===");
    secondary.stream().sorted().forEach(System.out::println);
}
```

### addTypeAFromInput (PERSONALIZZA)
```java
public void addTypeAFromInput(Scanner sc) {
    System.out.println("=== Aggiunta TypeA ===");
    
    // Input attributi base
    String nome = InputUtils.readString(sc, "Nome: ");
    double prezzo = InputUtils.readDouble(sc, "Prezzo: ");
    
    // Input attributi specifici TypeA
    boolean attr1 = InputUtils.readBoolean(sc, "Attributo1 (y/n): ");
    String attr2 = InputUtils.readString(sc, "Attributo2: ");
    
    // Crea oggetto e aggiungi
    TypeA obj = new TypeA(nome, prezzo, attr1, attr2);
    primary.add(obj);
    System.out.println("Aggiunto con successo! ID: " + obj.getId());
}
```

---

## 🖥️ APP (MAIN) - Menu Loop

### Struttura Menu (SEMPRE uguale)
```java
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Registry registry = new Registry();
        
        // Opzionale: seed iniziale
        registry.seedDemo();
        
        boolean running = true;
        while (running) {
            System.out.println(MENU);
            int choice = InputUtils.readInt(sc, "Scelta: ");
            
            switch (choice) {
                case 1 -> registry.printPrimary();
                case 2 -> registry.printSecondary();
                case 3 -> registry.addTypeAFromInput(sc);
                case 4 -> registry.addTypeBFromInput(sc);
                case 5 -> handleRangeQuery(sc, registry);
                case 6 -> handleMove(sc, registry);
                case 7 -> handleRemove(sc, registry);
                case 8 -> {
                    running = false;
                    System.out.println("Arrivederci!");
                }
                default -> System.out.println("Opzione non valida");
            }
        }
        sc.close();
    }
}
```

### Helper Methods (SEMPRE uguali)
```java
private static void handleRangeQuery(Scanner sc, Registry registry) {
    double val1 = InputUtils.readDouble(sc, "Primo valore: ");
    double val2 = InputUtils.readDouble(sc, "Secondo valore: ");
    List<BaseItem> result = registry.getAllWithinRange(val1, val2);
    
    if (result.isEmpty()) {
        System.out.println("[Nessun elemento nel range]");
    } else {
        System.out.println("=== Elementi trovati ===");
        result.forEach(System.out::println);
    }
}

private static void handleMove(Scanner sc, Registry registry) {
    int id = InputUtils.readInt(sc, "ID elemento: ");
    if (registry.moveToSecondary(id)) {
        System.out.println("Spostato con successo!");
    } else {
        System.out.println("Errore: ID non trovato in lista primaria");
    }
}

private static void handleRemove(Scanner sc, Registry registry) {
    int id = InputUtils.readInt(sc, "ID elemento: ");
    if (registry.removeFromPrimary(id)) {
        System.out.println("Rimosso con successo!");
    } else {
        System.out.println("Errore: ID non trovato in lista primaria");
    }
}
```

---

## 🔧 INPUTUTILS (SEMPRE uguale - copia da canvas)

```java
public final class InputUtils {
    private InputUtils() {}
    
    public static String readString(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }
    
    public static int readInt(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Inserisci un intero valido: ");
            }
        }
    }
    
    public static double readDouble(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.print("Inserisci un double valido: ");
            }
        }
    }
    
    public static boolean readBoolean(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (true) {
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("true") || s.equals("t") || s.equals("yes") || 
                s.equals("y") || s.equals("1")) return true;
            if (s.equals("false") || s.equals("f") || s.equals("no") || 
                s.equals("n") || s.equals("0")) return false;
            System.out.print("Inserisci true/false (y/n): ");
        }
    }
}
```

---

## 📋 CHECKLIST PRE-CONSEGNA

### Codice Obbligatorio ✅
- [ ] Classe base con `unique_id`, `id`, `Comparable`, `Cloneable`
- [ ] Due sottoclassi con `extends BaseItem`
- [ ] Tutti i costruttori (base + con parametri)
- [ ] Tutti i getter/setter (NO setter per id!)
- [ ] Override `toString()` completo
- [ ] Manager con due `ArrayList<BaseItem>`
- [ ] Metodi find, getAllWithinRange, move, remove
- [ ] Metodi addTypeA/BFromInput con InputUtils
- [ ] Menu CLI a 8 opzioni funzionante
- [ ] Compilazione senza errori

### Test Funzionali ✅
- [ ] Aggiungi 2-3 elementi TypeA e TypeB
- [ ] Stampa lista primaria → vedi tutti
- [ ] Range query → risultati corretti e ordinati
- [ ] Sposta 1 elemento → appare in secondaria
- [ ] Rimuovi 1 elemento → scompare da primaria
- [ ] Cerca ID inesistente → messaggio errore
- [ ] Liste vuote → messaggio "[Lista vuota]"

---

## 💻 COMANDI COMPILAZIONE (PowerShell)

```powershell
# Crea cartella output
New-Item -ItemType Directory -Force -Path out | Out-Null

# Compila tutti i sorgenti
javac -d out -sourcepath src $(Get-ChildItem -Recurse -Filter *.java src | % { $_.FullName })

# Esegui (cambia package.App se diverso)
java -cp out it.exam.canvas.App
```

### Se errori di compilazione:
```powershell
# Verifica JDK
java -version
javac -version

# Compila file singolo per debug
javac -d out src/it/exam/canvas/domain/BaseItem.java
```

---

## ⚠️ ERRORI COMUNI DA EVITARE

### ❌ Dimenticare ++unique_id
```java
// SBAGLIATO
protected BaseItem() {
    this.id = unique_id;  // ❌ tutti avranno stesso ID!
}

// GIUSTO
protected BaseItem() {
    this.id = ++unique_id;  // ✅ pre-incremento
}
```

### ❌ Non chiamare super()
```java
// SBAGLIATO
public TypeA() {
    this.attributo1 = false;  // ❌ id non inizializzato!
}

// GIUSTO
public TypeA() {
    super();  // ✅ SEMPRE per primo
    this.attributo1 = false;
}
```

### ❌ Setter per id
```java
// SBAGLIATO - id è FINAL!
public void setId(int id) { this.id = id; }  // ❌ non compila

// GIUSTO - NO setter per id
// public int getId() { return id; }  // ✅ solo getter
```

### ❌ Scanner nextInt + nextLine
```java
// SBAGLIATO
int num = sc.nextInt();  // ❌ lascia \n nel buffer
String str = sc.nextLine();  // legge stringa vuota!

// GIUSTO - usa SEMPRE InputUtils
int num = InputUtils.readInt(sc, "Numero: ");  // ✅
String str = InputUtils.readString(sc, "Stringa: ");  // ✅
```

### ❌ Dimenticare import Collectors
```java
// SBAGLIATO
return items.stream().filter(...).collect(Collectors.toList());
// ❌ Collectors non risolto

// GIUSTO - aggiungi import
import java.util.stream.Collectors;  // ✅
```

### ❌ Remove sbagliato
```java
// SBAGLIATO
public boolean removeFromPrimary(int id) {
    return primary.remove(id);  // ❌ remove per indice, non ID!
}

// GIUSTO
public boolean removeFromPrimary(int id) {
    BaseItem item = findPrimary(id);  // trova prima
    if (item == null) return false;
    return primary.remove(item);  // ✅ remove per oggetto
}
```

---

## 🎯 MAPPATURA ESAMI TIPICI

### Flight Reservation System
- **Base**: Booking (passengerName, departureAirport, arrivalAirport, date, basePrice)
- **TypeA**: DomesticBooking (baggageIncluded, region)
- **TypeB**: InternationalBooking (passportNumber, borderTax, visaRequired)
- **rangeKey**: basePrice
- **Primary**: reserved | **Secondary**: completed

### Pet Adoption Center
- **Base**: Animal (name, age, breed, vaccinated)
- **TypeA**: Dog (trained, size)
- **TypeB**: Cat (indoor, longHair)
- **rangeKey**: age
- **Primary**: available | **Secondary**: adopted

### Gym Membership
- **Base**: Membership (memberName, startDate, durationMonths, monthlyFee, isPaid)
- **TypeA**: BasicMembership (accessHours, lockerIncluded)
- **TypeB**: PremiumMembership (personalTrainerSessions, spaAccess, nutritionPlan)
- **rangeKey**: monthlyFee
- **Primary**: active | **Secondary**: expired
- **Extra**: markAsPaid(int id)

### Biblioteca
- **Base**: BaseItem (titolo, autore, anno)
- **TypeA**: Libro (ISBN, DOI)
- **TypeB**: Fumetto (tipologia)
- **TypeC**: CD (numBrani, durata) ← 3 sottoclassi!
- **rangeKey**: anno
- **Primary**: inBiblioteca | **Secondary**: inPrestito
- **Extra**: getAllWithinTitles(String t1, String t2), removeItems(int year)

### Car Dealer
- **Base**: Car (VIN, marca, modello, anno, chilometraggio, prezzo)
- **rangeKey**: prezzo
- **Primary**: database (solo una lista)
- **Extra**: toString con formatter, readFrom/writeTo file I/O

---

## ⏱️ TIMELINE ESAME (90 minuti)

| Minuti | Fase | Attività |
|--------|------|----------|
| 0-10   | 📖 Lettura | Leggi consegna 2 volte, sottolinea attributi, identifica pattern |
| 10-15  | 📝 Planning | Scrivi su carta: nomi classi, attributi, rangeKey da usare |
| 15-35  | 🏗️ Classi | BaseItem + TypeA + TypeB completi (costruttori, getter/setter, toString) |
| 35-55  | 📦 Manager | Registry completo (8-10 metodi), addFromInput con InputUtils |
| 55-70  | 🖥️ Menu | App.java con menu loop e 8 opzioni |
| 70-80  | 🔧 Compila | Fix errori compilazione, verifica import |
| 80-90  | ✅ Test | Test scenari: add, print, range, move, remove |

---

## 🏆 ULTIMO RIPASSO (5 min prima)

1. **unique_id**: `private static int unique_id = -1;`
2. **id**: `private final int id;` → `this.id = ++unique_id;`
3. **super()**: SEMPRE chiamare nei costruttori sottoclassi
4. **rangeKey()**: override se serve per prezzo/età/anno
5. **findPrimary**: `.stream().filter(item -> item.getId() == id).findFirst().orElse(null)`
6. **getAllWithinRange**: filter + sorted + collect(Collectors.toList())
7. **moveToSecondary**: remove da primary, add in secondary
8. **InputUtils**: SEMPRE per input, mai nextInt/nextDouble
9. **Menu loop**: `while(running)` + switch-case + case 8 exit
10. **Compilazione**: `javac -d out -sourcepath src *.java`

**In bocca al lupo! 🍀**

---
---

# 🚀 PATTERN AVANZATI - Per Esami Complessi

> Sezioni aggiuntive per gestire gerarchie complesse, autenticazione, log, ruoli e associazioni tra classi

---

## 🏗️ SEZIONE 10: GERARCHIE COMPLESSE (3+ Sottoclassi + Ruoli)

### Pattern: Gerarchia Utenti con Ruoli

**Scenario:** Utente → Cliente / Dipendente / Amministratore

```java
// Classe base astratta
public abstract class Utente implements Comparable<Utente> {
    private static int unique_id = -1;
    private final int id;

