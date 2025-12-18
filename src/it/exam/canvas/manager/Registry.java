package it.exam.canvas.manager;

import it.exam.canvas.domain.BaseItem;
import it.exam.canvas.domain.TypeA;
import it.exam.canvas.domain.TypeB;
import it.exam.canvas.util.InputUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * CLASSE MANAGER/REGISTRY - Parti standard già implementate!
 *
 * TODO: Rinomina questa classe secondo il tuo esame (es: ReservationSystem, AdoptionCenter, etc.)
 *
 * PARTI GIÀ IMPLEMENTATE (NON MODIFICARE):
 * - Due ArrayList (primary e secondary)
 * - Costruttore che inizializza le liste vuote
 * - Tutti i metodi standard che si ripetono in ogni esame
 * - Metodi di input con validazione
 *
 * DA PERSONALIZZARE:
 * - I metodi addTypeAFromInput e addTypeBFromInput per i tuoi attributi specifici
 * - Il metodo seedDemo per i dati di esempio
 */
public class Registry {
    // Liste standard - NON MODIFICARE
    private final List<BaseItem> primary;   // Lista primaria (es: reserved, available, biblioteca)
    private final List<BaseItem> secondary; // Lista secondaria (es: completed, adopted, servizi erogati)

    // Costruttore standard - NON MODIFICARE
    public Registry() {
        this.primary = new ArrayList<>();
        this.secondary = new ArrayList<>();
    }

    // Getter standard - NON MODIFICARE
    public List<BaseItem> getPrimary() {
        return primary;
    }

    public List<BaseItem> getSecondary() {
        return secondary;
    }

    // Metodi di ricerca standard - NON MODIFICARE (funzionano per tutti gli esami)
    public BaseItem findPrimary(int id) {
        return primary.stream().filter(item -> item.getId() == id).findFirst().orElse(null);
    }

    public BaseItem findSecondary(int id) {
        return secondary.stream().filter(item -> item.getId() == id).findFirst().orElse(null);
    }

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

    public boolean moveToSecondary(int id) {
        BaseItem item = findPrimary(id);
        if (item == null) return false;
        primary.remove(item);
        secondary.add(item);
        return true;
    }

    public boolean removeFromPrimary(int id) {
        BaseItem item = findPrimary(id);
        if (item == null) return false;
        return primary.remove(item);
    }

    // Metodi di stampa standard - NON MODIFICARE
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

    // TODO: Personalizza questi metodi secondo gli attributi del tuo esame
    public void addTypeAFromInput(Scanner sc) {
        System.out.println("=== Aggiunta TypeA ===");
        // TODO: Richiedi input per tutti gli attributi della classe base + TypeA
        // Esempio per sistema prenotazioni:
        // String passengerName = InputUtils.readString(sc, "Nome passeggero: ");
        // String departureAirport = InputUtils.readString(sc, "Aeroporto partenza: ");
        // String arrivalAirport = InputUtils.readString(sc, "Aeroporto arrivo: ");
        // String date = InputUtils.readString(sc, "Data (YYYY-MM-DD): ");
        // double basePrice = InputUtils.readDouble(sc, "Prezzo base: ");
        // boolean baggageIncluded = InputUtils.readBoolean(sc, "Bagaglio incluso (true/false): ");
        // String region = InputUtils.readString(sc, "Regione: ");

        // TypeA typeA = new TypeA(parametri...);
        // primary.add(typeA);

        System.out.println("TODO: Implementa addTypeAFromInput");
    }

    public void addTypeBFromInput(Scanner sc) {
        System.out.println("=== Aggiunta TypeB ===");
        // TODO: Richiedi input per tutti gli attributi della classe base + TypeB
        // Esempio per sistema prenotazioni:
        // String passengerName = InputUtils.readString(sc, "Nome passeggero: ");
        // String departureAirport = InputUtils.readString(sc, "Aeroporto partenza: ");
        // String arrivalAirport = InputUtils.readString(sc, "Aeroporto arrivo: ");
        // String date = InputUtils.readString(sc, "Data (YYYY-MM-DD): ");
        // double basePrice = InputUtils.readDouble(sc, "Prezzo base: ");
        // String passportNumber = InputUtils.readString(sc, "Numero passaporto: ");
        // double borderTax = InputUtils.readDouble(sc, "Tassa di frontiera: ");
        // boolean visaRequired = InputUtils.readBoolean(sc, "Visto richiesto (true/false): ");

        // TypeB typeB = new TypeB(parametri...);
        // primary.add(typeB);

        System.out.println("TODO: Implementa addTypeBFromInput");
    }

    // TODO: Personalizza con dati di esempio per il tuo esame
    public void seedDemo() {
        System.out.println("TODO: Aggiungi alcuni elementi di esempio alla lista primaria");
        // Esempio per sistema prenotazioni:
        // primary.add(new TypeA("Mario Rossi", "FCO", "MXP", "2025-04-15", 150.0, true, "Centro"));
        // primary.add(new TypeB("Anna Verdi", "FCO", "JFK", "2025-05-20", 800.0, "AB1234567", 50.0, true));
    }
}


