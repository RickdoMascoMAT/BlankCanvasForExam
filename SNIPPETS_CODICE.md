# 📋 SNIPPETS DI CODICE - COPIA RAPIDA

Collezione di snippet pronti all'uso per l'esame. Copia e adatta al tuo dominio.

---

## 🎯 INDICE RAPIDO
1. [Classi Domain Base](#classi-domain-base)
2. [Override Metodi Comuni](#override-metodi-comuni)
3. [Collections & Ordinamento](#collections--ordinamento)
4. [Ricerca & Filtri](#ricerca--filtri)
5. [Input da Console](#input-da-console)
6. [Gestione Eccezioni](#gestione-eccezioni)
7. [Pattern Comuni Manager](#pattern-comuni-manager)
8. [Enum & Switch](#enum--switch)

---

## 📦 CLASSI DOMAIN BASE

### Classe Base con ID Autoincrementale
```java
public abstract class BaseItem implements Comparable<BaseItem>, Cloneable {
    private static int nextId = 1;
    private final int id;
    private String name;

    public BaseItem(String name) {
        this.id = nextId++;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // Per ricerche per range (prezzo, età, anno...)
    public abstract int rangeKey();

    @Override
    public int compareTo(BaseItem other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return String.format("#%d: %s", id, name);
    }
}
```

### Sottoclasse con Campi Specifici
```java
public class Product extends BaseItem {
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        super(name);
        this.price = price;
        this.quantity = quantity;
    }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public int rangeKey() {
        return (int) price; // Per ricerca per prezzo
    }

    @Override
    public String toString() {
        return String.format("%s | Prezzo: %.2f€ | Qta: %d", 
            super.toString(), price, quantity);
    }
}
```

---

## 🔄 OVERRIDE METODI COMUNI

### equals() e hashCode()
```java
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    BaseItem other = (BaseItem) obj;
    return this.id == other.id;
}

@Override
public int hashCode() {
    return Integer.hashCode(id);
}
```

### compareTo() Personalizzato
```java
// Ordinamento per prezzo crescente
@Override
public int compareTo(Product other) {
    return Double.compare(this.price, other.price);
}

// Ordinamento per nome alfabetico
@Override
public int compareTo(Product other) {
    return this.getName().compareToIgnoreCase(other.getName());
}

// Ordinamento multiplo (prima per tipo, poi per prezzo)
@Override
public int compareTo(Product other) {
    int typeComp = this.category.compareTo(other.category);
    if (typeComp != 0) return typeComp;
    return Double.compare(this.price, other.price);
}
```

---

## 📚 COLLECTIONS & ORDINAMENTO

### Dichiarazione Liste
```java
private List<Product> products = new ArrayList<>();
private List<Order> orders = new ArrayList<>();
```

### Ordinamento Base
```java
// Ordine naturale (compareTo)
Collections.sort(products);

// Ordine inverso
Collections.sort(products, Collections.reverseOrder());

// Con Comparator inline
Collections.sort(products, (p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()));

// Comparator per nome
Collections.sort(products, Comparator.comparing(Product::getName));

// Comparator multiplo
Collections.sort(products, 
    Comparator.comparing(Product::getCategory)
              .thenComparing(Product::getPrice));
```

### Ricerca Binaria (su lista ordinata)
```java
// Lista DEVE essere ordinata prima!
Collections.sort(products);

// Cerca per ID
Product dummy = new Product("", 0, 0);
// Setta l'ID che cerchi nel dummy object
int index = Collections.binarySearch(products, dummy);

if (index >= 0) {
    Product found = products.get(index);
    // trovato!
}
```

---

## 🔍 RICERCA & FILTRI

### Ricerca Lineare Base
```java
// Trova per ID
public Product findById(int id) {
    for (Product p : products) {
        if (p.getId() == id) {
            return p;
        }
    }
    return null;
}

// Trova per nome (case insensitive)
public Product findByName(String name) {
    for (Product p : products) {
        if (p.getName().equalsIgnoreCase(name)) {
            return p;
        }
    }
    return null;
}
```

### Ricerca per Range
```java
// Trova tutti gli item in un range di prezzo
public List<Product> findByPriceRange(double min, double max) {
    List<Product> results = new ArrayList<>();
    for (Product p : products) {
        if (p.getPrice() >= min && p.getPrice() <= max) {
            results.add(p);
        }
    }
    return results;
}

// Con rangeKey() astratto
public List<BaseItem> findByRange(int min, int max) {
    List<BaseItem> results = new ArrayList<>();
    for (BaseItem item : items) {
        int key = item.rangeKey();
        if (key >= min && key <= max) {
            results.add(item);
        }
    }
    return results;
}
```

### Conteggi e Statistiche
```java
// Conta elementi che soddisfano condizione
public int countByCategory(String category) {
    int count = 0;
    for (Product p : products) {
        if (p.getCategory().equals(category)) {
            count++;
        }
    }
    return count;
}

// Calcola somma/media
public double calculateTotalValue() {
    double total = 0;
    for (Product p : products) {
        total += p.getPrice() * p.getQuantity();
    }
    return total;
}
```

---

## ⌨️ INPUT DA CONSOLE

### Utility Input Completa
```java
import java.util.Scanner;

public class InputUtils {
    private static Scanner scanner = new Scanner(System.in);

    public static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Errore: inserisci un numero intero valido.");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Errore: inserisci un numero decimale valido.");
            }
        }
    }

    public static boolean readYesNo(String prompt) {
        while (true) {
            String input = readString(prompt + " (s/n): ").toLowerCase();
            if (input.equals("s") || input.equals("si") || input.equals("y")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            }
            System.out.println("Risposta non valida.");
        }
    }

    public static void waitForEnter() {
        System.out.println("\nPremi INVIO per continuare...");
        scanner.nextLine();
    }
}
```

### Pattern Input nel Manager
```java
public void addProductFromInput() {
    System.out.println("\n=== AGGIUNGI PRODOTTO ===");
    
    String name = InputUtils.readString("Nome prodotto: ");
    double price = InputUtils.readDouble("Prezzo (€): ");
    int quantity = InputUtils.readInt("Quantità: ");
    
    Product p = new Product(name, price, quantity);
    products.add(p);
    
    System.out.println("✓ Prodotto aggiunto: " + p);
}
```

---

## ⚠️ GESTIONE ECCEZIONI

### Try-Catch Base
```java
try {
    // Operazione rischiosa
    int result = Integer.parseInt(input);
    double division = 100 / result;
} catch (NumberFormatException e) {
    System.out.println("Errore: formato numero non valido");
} catch (ArithmeticException e) {
    System.out.println("Errore: divisione per zero");
} catch (Exception e) {
    System.out.println("Errore generico: " + e.getMessage());
}
```

### Metodo con throws
```java
public void saveToFile(String filename) throws IOException {
    BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
    try {
        for (Product p : products) {
            writer.write(p.toString());
            writer.newLine();
        }
    } finally {
        writer.close();
    }
}
```

### Try-with-resources (Java 7+)
```java
public void saveToFile(String filename) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
        for (Product p : products) {
            writer.write(p.toString());
            writer.newLine();
        }
    } catch (IOException e) {
        System.out.println("Errore scrittura file: " + e.getMessage());
    }
}
```

---

## 🏗️ PATTERN COMUNI MANAGER

### Spostamento tra Liste
```java
// Sposta da lista primaria a secondaria
public boolean moveToSecondary(int id) {
    Product p = findById(id);
    if (p == null) {
        System.out.println("Prodotto non trovato.");
        return false;
    }
    
    primaryList.remove(p);
    secondaryList.add(p);
    System.out.println("✓ Prodotto spostato: " + p);
    return true;
}
```

### Rimozione Sicura
```java
// Rimozione con conferma
public boolean removeProduct(int id) {
    Product p = findById(id);
    if (p == null) {
        System.out.println("Prodotto non trovato.");
        return false;
    }
    
    System.out.println("Vuoi eliminare: " + p);
    if (InputUtils.readYesNo("Confermi?")) {
        products.remove(p);
        System.out.println("✓ Prodotto eliminato.");
        return true;
    }
    
    System.out.println("Operazione annullata.");
    return false;
}
```

### Stampa Lista Formattata
```java
public void printProducts() {
    if (products.isEmpty()) {
        System.out.println("Nessun prodotto disponibile.");
        return;
    }
    
    System.out.println("\n=== LISTA PRODOTTI ===");
    System.out.println("Tot: " + products.size() + " prodotti");
    System.out.println("─".repeat(60));
    
    for (Product p : products) {
        System.out.println(p);
    }
    
    System.out.println("─".repeat(60));
}
```

### Popolamento Demo
```java
public void seedDemo() {
    products.add(new Product("Laptop", 899.99, 5));
    products.add(new Product("Mouse", 19.99, 50));
    products.add(new Product("Tastiera", 49.99, 30));
    System.out.println("✓ Dati demo caricati: " + products.size() + " prodotti");
}
```

---

## 🎛️ ENUM & SWITCH

### Definizione Enum
```java
public enum Category {
    ELECTRONICS("Elettronica"),
    CLOTHING("Abbigliamento"),
    FOOD("Alimentari"),
    BOOKS("Libri");
    
    private final String displayName;
    
    Category(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
```

### Switch con Enum
```java
// Switch classico
switch (category) {
    case ELECTRONICS:
        applyElectronicsDiscount();
        break;
    case CLOTHING:
        applyClothingDiscount();
        break;
    case FOOD:
        // Nessuno sconto
        break;
    default:
        System.out.println("Categoria sconosciuta");
}

// Switch expression (Java 14+)
double discount = switch (category) {
    case ELECTRONICS -> 0.15;
    case CLOTHING -> 0.20;
    case FOOD -> 0.05;
    default -> 0.0;
};
```

### Menu con Switch
```java
public void runMenu() {
    boolean running = true;
    
    while (running) {
        printMenu();
        int choice = InputUtils.readInt("Scelta: ");
        
        switch (choice) {
            case 1:
                addProductFromInput();
                break;
            case 2:
                listProducts();
                break;
            case 3:
                removeProduct();
                break;
            case 0:
                running = false;
                System.out.println("Arrivederci!");
                break;
            default:
                System.out.println("Opzione non valida.");
        }
        
        if (running) {
            InputUtils.waitForEnter();
        }
    }
}

private void printMenu() {
    System.out.println("\n╔════════════════════════════╗");
    System.out.println("║    GESTIONE PRODOTTI       ║");
    System.out.println("╠════════════════════════════╣");
    System.out.println("║ 1. Aggiungi prodotto       ║");
    System.out.println("║ 2. Lista prodotti          ║");
    System.out.println("║ 3. Rimuovi prodotto        ║");
    System.out.println("║ 0. Esci                    ║");
    System.out.println("╚════════════════════════════╝");
}
```

---

## 🎨 FORMATTAZIONE OUTPUT

### Box ASCII
```java
public void printBox(String title, String content) {
    int width = 50;
    System.out.println("╔" + "═".repeat(width) + "╗");
    System.out.println("║ " + centerText(title, width - 2) + " ║");
    System.out.println("╠" + "═".repeat(width) + "╣");
    System.out.println("║ " + content + " ".repeat(width - content.length() - 2) + " ║");
    System.out.println("╚" + "═".repeat(width) + "╝");
}

private String centerText(String text, int width) {
    int padding = (width - text.length()) / 2;
    return " ".repeat(padding) + text + " ".repeat(width - text.length() - padding);
}
```

### Tabella Semplice
```java
public void printTable() {
    System.out.printf("%-5s | %-20s | %10s | %8s%n", "ID", "Nome", "Prezzo", "Qta");
    System.out.println("─".repeat(50));
    
    for (Product p : products) {
        System.out.printf("%-5d | %-20s | %10.2f€ | %8d%n",
            p.getId(), p.getName(), p.getPrice(), p.getQuantity());
    }
}
```

---

## 🚀 PATTERN AVANZATI

### Clonazione Deep Copy
```java
@Override
public Product clone() {
    try {
        Product cloned = (Product) super.clone();
        // Se hai oggetti mutabili, clona anche quelli
        // cloned.list = new ArrayList<>(this.list);
        return cloned;
    } catch (CloneNotSupportedException e) {
        throw new AssertionError("Clone not supported");
    }
}
```

### Builder Pattern (opzionale)
```java
public class Product {
    private String name;
    private double price;
    private int quantity;
    
    private Product(Builder builder) {
        this.name = builder.name;
        this.price = builder.price;
        this.quantity = builder.quantity;
    }
    
    public static class Builder {
        private String name;
        private double price;
        private int quantity;
        
        public Builder name(String name) {
            this.name = name;
            return this;
        }
        
        public Builder price(double price) {
            this.price = price;
            return this;
        }
        
        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }
        
        public Product build() {
            return new Product(this);
        }
    }
}

// Uso: Product p = new Product.Builder().name("Laptop").price(899.99).quantity(5).build();
```

---

## 📝 TEMPLATE COMPLETO CLASSE

```java
package it.exam.domain;

import java.util.Objects;

/**
 * Template completo con tutti i metodi comuni
 */
public class Product extends BaseItem {
    // Campi
    private double price;
    private int quantity;
    private String category;
    
    // Costruttore
    public Product(String name, double price, int quantity, String category) {
        super(name);
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }
    
    // Getter/Setter
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    // rangeKey per ricerche
    @Override
    public int rangeKey() {
        return (int) price;
    }
    
    // compareTo per ordinamento
    @Override
    public int compareTo(BaseItem other) {
        if (!(other instanceof Product)) {
            return super.compareTo(other);
        }
        Product otherProduct = (Product) other;
        return Double.compare(this.price, otherProduct.price);
    }
    
    // equals & hashCode
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Product other = (Product) obj;
        return Double.compare(this.price, other.price) == 0 
            && this.quantity == other.quantity
            && Objects.equals(this.category, other.category);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(getId(), price, quantity, category);
    }
    
    // clone
    @Override
    public Product clone() {
        try {
            return (Product) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
    
    // toString
    @Override
    public String toString() {
        return String.format("%s | Cat: %s | Prezzo: %.2f€ | Qta: %d",
            super.toString(), category, price, quantity);
    }
    
    // Metodi business logic
    public double getTotalValue() {
        return price * quantity;
    }
    
    public boolean isInStock() {
        return quantity > 0;
    }
    
    public void addStock(int amount) {
        this.quantity += amount;
    }
    
    public boolean removeStock(int amount) {
        if (quantity >= amount) {
            quantity -= amount;
            return true;
        }
        return false;
    }
}
```

---

## ⚡ TIPS VELOCI

### Pulire la Console (cross-platform)
```java
public static void clearScreen() {
    try {
        if (System.getProperty("os.name").contains("Windows")) {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } else {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    } catch (Exception e) {
        // Fallback: stampa righe vuote
        for (int i = 0; i < 50; i++) System.out.println();
    }
}
```

### Validazione Input
```java
public static String readNonEmpty(String prompt) {
    String input;
    do {
        input = readString(prompt);
        if (input.isEmpty()) {
            System.out.println("Errore: il campo non può essere vuoto.");
        }
    } while (input.isEmpty());
    return input;
}

public static int readPositiveInt(String prompt) {
    int value;
    do {
        value = readInt(prompt);
        if (value <= 0) {
            System.out.println("Errore: inserisci un numero positivo.");
        }
    } while (value <= 0);
    return value;
}
```

---

## 🎯 CHECKLIST ESAME

Prima di consegnare, verifica:
- [ ] Tutte le classi compilano senza errori
- [ ] Override di `toString()` in tutte le classi domain
- [ ] `rangeKey()` implementato se richiesto
- [ ] Input validation nei metodi che leggono da console
- [ ] Gestione casi lista vuota nelle stampe
- [ ] Menu funzionante con tutte le opzioni
- [ ] Commenti sulle parti complesse
- [ ] Nomi variabili/metodi in italiano se richiesto
- [ ] Package rinominato secondo il tema dell'esame

---

**💡 Ultimo Consiglio:** Durante l'esame, apri questo file e usa CTRL+F per cercare velocemente lo snippet che ti serve!

