# Esempio Pratico: Flight Reservation System

Questo esempio mostra come trasformare il canvas bianco nel "Flight Reservation System" dal file delle consegne d'esame.

## Passi da Seguire

### 1. Rinominare le Classi
- `BaseItem` → `Booking`
- `TypeA` → `DomesticBooking`  
- `TypeB` → `InternationalBooking`
- `Registry` → `ReservationSystem`

### 2. Implementare BaseItem (Booking)

```java
public abstract class Booking implements Comparable<Booking>, Cloneable {
    private static int unique_id = -1;
    private final int id;
    private String passengerName;
    private String departureAirport;
    private String arrivalAirport;
    private String date;
    private double basePrice;
    
    protected Booking() {
        this.id = ++unique_id;
    }
    
    protected Booking(String passengerName, String departureAirport, String arrivalAirport, String date, double basePrice) {
        this.id = ++unique_id;
        this.passengerName = passengerName;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.date = date;
        this.basePrice = basePrice;
    }
    
    // Getter e setter per tutti gli attributi (tranne id)
    public int getId() { return id; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    // ... altri getter/setter
    
    public double rangeKey() {
        return this.basePrice; // Per ricerche per prezzo
    }
    
    @Override
    public int compareTo(Booking other) {
        return Integer.compare(this.id, other.id);
    }
    
    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id=" + id + ", passenger=" + passengerName + 
               ", from=" + departureAirport + ", to=" + arrivalAirport + 
               ", date=" + date + ", price=" + basePrice + "}";
    }
}
```

### 3. Implementare TypeA (DomesticBooking)

```java
public class DomesticBooking extends Booking {
    private boolean baggageIncluded;
    private String region;
    
    public DomesticBooking() {
        super();
    }
    
    public DomesticBooking(String passengerName, String departureAirport, String arrivalAirport, 
                          String date, double basePrice, boolean baggageIncluded, String region) {
        super(passengerName, departureAirport, arrivalAirport, date, basePrice);
        this.baggageIncluded = baggageIncluded;
        this.region = region;
    }
    
    // Getter e setter
    public boolean isBaggageIncluded() { return baggageIncluded; }
    public void setBaggageIncluded(boolean baggageIncluded) { this.baggageIncluded = baggageIncluded; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    
    @Override
    public String toString() {
        return super.toString() + " [baggage=" + baggageIncluded + ", region=" + region + "]";
    }
}
```

### 4. Implementare TypeB (InternationalBooking)

```java
public class InternationalBooking extends Booking {
    private String passportNumber;
    private double borderTax;
    private boolean visaRequired;
    
    public InternationalBooking() {
        super();
    }
    
    public InternationalBooking(String passengerName, String departureAirport, String arrivalAirport,
                               String date, double basePrice, String passportNumber, 
                               double borderTax, boolean visaRequired) {
        super(passengerName, departureAirport, arrivalAirport, date, basePrice);
        this.passportNumber = passportNumber;
        this.borderTax = borderTax;
        this.visaRequired = visaRequired;
    }
    
    // Getter e setter
    public String getPassportNumber() { return passportNumber; }
    public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }
    public double getBorderTax() { return borderTax; }
    public void setBorderTax(double borderTax) { this.borderTax = borderTax; }
    public boolean isVisaRequired() { return visaRequired; }
    public void setVisaRequired(boolean visaRequired) { this.visaRequired = visaRequired; }
    
    @Override
    public String toString() {
        return super.toString() + " [passport=" + passportNumber + ", tax=" + borderTax + 
               ", visa=" + visaRequired + "]";
    }
}
```

### 5. Implementare Registry (ReservationSystem)

```java
public class ReservationSystem {
    private final List<Booking> reserved;   // Lista primaria 
    private final List<Booking> completed;  // Lista secondaria
    
    public ReservationSystem() {
        this.reserved = new ArrayList<>();
        this.completed = new ArrayList<>();
    }
    
    public void addDomesticBooking(String passengerName, String departureAirport, String arrivalAirport,
                                  String date, double basePrice, boolean baggageIncluded, String region) {
        DomesticBooking booking = new DomesticBooking(passengerName, departureAirport, arrivalAirport, 
                                                     date, basePrice, baggageIncluded, region);
        reserved.add(booking);
    }
    
    public void addInternationalBooking(String passengerName, String departureAirport, String arrivalAirport,
                                       String date, double basePrice, String passportNumber,
                                       double borderTax, boolean visaRequired) {
        InternationalBooking booking = new InternationalBooking(passengerName, departureAirport, arrivalAirport,
                                                               date, basePrice, passportNumber, borderTax, visaRequired);
        reserved.add(booking);
    }
    
    public Booking findReserved(int id) {
        return reserved.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }
    
    public Booking findCompleted(int id) {
        return completed.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }
    
    public List<Booking> getAllWithinPrice(double price1, double price2) {
        double min = Math.min(price1, price2);
        double max = Math.max(price1, price2);
        
        List<Booking> result = new ArrayList<>();
        result.addAll(reserved);
        result.addAll(completed);
        
        return result.stream()
                .filter(b -> b.rangeKey() >= min && b.rangeKey() <= max)
                .sorted()
                .collect(Collectors.toList());
    }
    
    public boolean completeBooking(int id) {
        Booking booking = findReserved(id);
        if (booking == null) return false;
        reserved.remove(booking);
        completed.add(booking);
        return true;
    }
    
    public boolean cancelBooking(int id) {
        Booking booking = findReserved(id);
        if (booking == null) return false;
        return reserved.remove(booking);
    }
    
    public void printReserved() {
        if (reserved.isEmpty()) {
            System.out.println("[Nessuna prenotazione riservata]");
            return;
        }
        System.out.println("=== Prenotazioni Riservate ===");
        reserved.stream().sorted().forEach(System.out::println);
    }
    
    public void printCompleted() {
        if (completed.isEmpty()) {
            System.out.println("[Nessuna prenotazione completata]");
            return;
        }
        System.out.println("=== Prenotazioni Completate ===");
        completed.stream().sorted().forEach(System.out::println);
    }
}
```

### 6. Personalizzare App.java

```java
public class App {
    private static final String MENU =
            "\n=== Flight Reservation System ===\n" +
            "1) Mostra prenotazioni riservate\n" +
            "2) Mostra prenotazioni completate\n" +
            "3) Aggiungi prenotazione domestica\n" +
            "4) Aggiungi prenotazione internazionale\n" +
            "5) Cerca prenotazioni per fascia di prezzo\n" +
            "6) Completa una prenotazione\n" +
            "7) Cancella una prenotazione\n" +
            "8) Esci\n";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReservationSystem system = new ReservationSystem();
        
        // Aggiunta di dati di esempio
        system.addDomesticBooking("Mario Rossi", "FCO", "MXP", "2025-04-15", 150.0, true, "Centro");
        system.addInternationalBooking("Anna Verdi", "FCO", "JFK", "2025-05-20", 800.0, "AB1234567", 50.0, true);

        boolean running = true;
        while (running) {
            System.out.println(MENU);
            int choice = InputUtils.readInt(sc, "Seleziona opzione: ");
            switch (choice) {
                case 1 -> system.printReserved();
                case 2 -> system.printCompleted();
                case 3 -> handleAddDomestic(sc, system);
                case 4 -> handleAddInternational(sc, system);
                case 5 -> handlePriceRange(sc, system);
                case 6 -> handleComplete(sc, system);
                case 7 -> handleCancel(sc, system);
                case 8 -> running = false;
                default -> System.out.println("Opzione non valida.");
            }
        }
        System.out.println("Arrivederci!");
    }

    private static void handleAddDomestic(Scanner sc, ReservationSystem system) {
        String passenger = InputUtils.readString(sc, "Nome passeggero: ");
        String departure = InputUtils.readString(sc, "Aeroporto partenza: ");
        String arrival = InputUtils.readString(sc, "Aeroporto arrivo: ");
        String date = InputUtils.readString(sc, "Data (YYYY-MM-DD): ");
        double price = InputUtils.readDouble(sc, "Prezzo base: ");
        boolean baggage = InputUtils.readBoolean(sc, "Bagaglio incluso (true/false): ");
        String region = InputUtils.readString(sc, "Regione: ");
        
        system.addDomesticBooking(passenger, departure, arrival, date, price, baggage, region);
        System.out.println("Prenotazione domestica aggiunta.");
    }
    
    // ... altri metodi helper
}
```

## Confronto Prima/Dopo

### Prima (Canvas vuoto):
- Solo commenti TODO che guidano l'implementazione
- Nessun codice da rimuovere o modificare
- Struttura già organizzata

### Dopo (Sistema implementato):
- Sistema funzionale con menu a 8 opzioni
- Tutte le classi implementate secondo le specifiche
- Pronto per l'esame in pochi minuti

## Vantaggi del Canvas
1. **Rapidità**: Non perdi tempo a rimuovere codice esistente
2. **Chiarezza**: I commenti TODO ti guidano esattamente su cosa implementare
3. **Struttura**: La gerarchia di classi è già organizzata correttamente
4. **Flessibilità**: Facile da adattare a qualsiasi tema d'esame
5. **Completezza**: Include tutte le funzionalità tipiche degli esami OOP

Seguendo questi passi, puoi trasformare il canvas vuoto in un sistema completo in pochi minuti durante l'esame!
