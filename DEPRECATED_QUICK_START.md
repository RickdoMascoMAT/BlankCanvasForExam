# Quick Start - Esempi per Esami Frequenti

Questo file contiene gli esempi più veloci per trasformare il canvas nei sistemi più frequenti agli esami.

## 🚀 Sistema Prenotazioni Voli (Flight Reservation System)

### 1. Rinomina le classi:
- `BaseItem` → `Booking`
- `TypeA` → `DomesticBooking`
- `TypeB` → `InternationalBooking`
- `Registry` → `ReservationSystem`

### 2. Menu App.java - Sostituisci solo queste stringhe:
```java
private static final String TITLE = "=== Flight Reservation System ===";
private static final String OPTION_1 = "Mostra prenotazioni riservate";
private static final String OPTION_2 = "Mostra prenotazioni completate";
private static final String OPTION_3 = "Aggiungi prenotazione domestica";
private static final String OPTION_4 = "Aggiungi prenotazione internazionale";
private static final String OPTION_5 = "Cerca prenotazioni per fascia di prezzo";
private static final String OPTION_6 = "Completa una prenotazione";
private static final String OPTION_7 = "Cancella una prenotazione";
```

### 3. BaseItem (Booking) - Aggiungi questi attributi:
```java
// TODO: Aggiungi dopo il commento degli attributi comuni:
private String passengerName;
private String departureAirport;
private String arrivalAirport;
private String date;
private double basePrice;

// TODO: Nel costruttore con parametri:
protected BaseItem(String passengerName, String departureAirport, String arrivalAirport, String date, double basePrice) {
    this.id = ++unique_id;
    this.passengerName = passengerName;
    this.departureAirport = departureAirport;
    this.arrivalAirport = arrivalAirport;
    this.date = date;
    this.basePrice = basePrice;
}

// TODO: Getter e setter (copia e adatta)
// TODO: Nel rangeKey(): return this.basePrice;
// TODO: Nel toString() aggiungi: ", passenger='" + passengerName + "', from=" + departureAirport + ", to=" + arrivalAirport + ", price=" + basePrice
```

## 🐕 Centro Adozioni (Pet Adoption Center)

### 1. Rinomina le classi:
- `BaseItem` → `Animal`
- `TypeA` → `Dog`
- `TypeB` → `Cat`
- `Registry` → `AdoptionCenter`

### 2. Menu App.java:
```java
private static final String TITLE = "=== Pet Adoption Center ===";
private static final String OPTION_1 = "Mostra animali disponibili";
private static final String OPTION_2 = "Mostra animali adottati";
private static final String OPTION_3 = "Aggiungi un cane";
private static final String OPTION_4 = "Aggiungi un gatto";
private static final String OPTION_5 = "Cerca animali per fascia di età";
private static final String OPTION_6 = "Adotta un animale";
private static final String OPTION_7 = "Rimuovi un animale";
```

### 3. BaseItem (Animal) - Attributi:
```java
private String name;
private int age;
private String breed;
private boolean vaccinated;

// rangeKey(): return this.age;
```

## 📚 Biblioteca

### 1. Rinomina:
- `BaseItem` → `BaseElement`
- `TypeA` → `Libro`
- `TypeB` → `Fumetto`
- `Registry` → `Biblioteca`

### 2. Menu:
```java
private static final String TITLE = "=== Sistema Biblioteca ===";
private static final String OPTION_1 = "Mostra contenuto biblioteca";
private static final String OPTION_2 = "Mostra elementi archiviati";
private static final String OPTION_3 = "Aggiungi libro";
private static final String OPTION_4 = "Aggiungi fumetto";
```

### 3. BaseElement - Attributi:
```java
private String titolo;
private String autore;
private int anno;

// rangeKey(): return this.anno;
```

## 🚗 Concessionario Auto (Car Dealer)

### 1. Rinomina:
- `BaseItem` → `Car`
- `TypeA` → `UsedCar`
- `TypeB` → `NewCar`
- `Registry` → `CarDealer`

### 2. Car - Attributi:
```java
private String VIN;
private String marca;
private String modello;
private int anno;
private int chilometraggio;
private double prezzo;

// rangeKey(): return this.prezzo;
```

## ⚡ Tips Velocissimi

### Copia-Incolla Rapido per Getter/Setter:

**Per String:**
```java
public String getNome() { return nome; }
public void setNome(String nome) { this.nome = nome; }
```

**Per int:**
```java
public int getAge() { return age; }
public void setAge(int age) { this.age = age; }
```

**Per double:**
```java
public double getPrice() { return price; }
public void setPrice(double price) { this.price = price; }
```

**Per boolean:**
```java
public boolean isFlag() { return flag; }
public void setFlag(boolean flag) { this.flag = flag; }
```

### ToString Veloce:
```java
@Override
public String toString() {
    return super.toString().replace("}", "") +
           ", attributo1=" + attributo1 +
           ", attributo2='" + attributo2 + "'" +
           "}";
}
```

### Costruttore con Parametri:
```java
public TypeA(parametri_base, parametri_specifici) {
    super(parametri_base);
    this.attributoSpecifico1 = attributoSpecifico1;
    this.attributoSpecifico2 = attributoSpecifico2;
}
```

## 🕒 Sequenza Veloce (5 minuti totali)

1. **1 min**: Leggi consegna e identifica nomi classi
2. **1 min**: Rinomina le 4 classi e modifica stringhe menu
3. **2 min**: Aggiungi attributi a BaseItem + costruttore + getter/setter  
4. **1 min**: Aggiungi attributi specifici a TypeA e TypeB

**FATTO! Sistema funzionante pronto per l'esame! 🎉**
