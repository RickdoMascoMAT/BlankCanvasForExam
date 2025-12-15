package it.exam.canvas.manager;

import it.exam.canvas.domain.BaseItem;
import it.exam.canvas.domain.TypeA;
import it.exam.canvas.domain.TypeB;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Registry: gestore generico con due liste (primaria e secondaria),
 * in analogia con "prenotazioni vs completate", "disponibili vs adottate", ecc.
 *
 * NOTA: questo è un canvas. Le implementazioni lasciano TODO o placeholder
 * per facilitare la personalizzazione durante l'esame.
 */
public class Registry {
    private final List<BaseItem> primary;   // es. reserved/available
    private final List<BaseItem> secondary; // es. completed/adopted

    public Registry() {
        this.primary = new ArrayList<>();
        this.secondary = new ArrayList<>();
    }

    public List<BaseItem> getPrimary() { return primary; }
    public List<BaseItem> getSecondary() { return secondary; }

    // --- Adders from input
    public void addTypeAFromInput(Scanner sc) {
        // TODO: adegua le richieste ai campi specifici
        System.out.print("field1 (String): ");
        String f1 = sc.nextLine().trim();
        System.out.print("field2 (String): ");
        String f2 = sc.nextLine().trim();
        System.out.print("number1 (int): ");
        int n1 = parseIntSafe(sc);
        System.out.print("value1 (double): ");
        double v1 = parseDoubleSafe(sc);
        primary.add(new TypeA(f1, f2, n1, v1));
    }

    public void addTypeBFromInput(Scanner sc) {
        // TODO: adegua le richieste ai campi specifici
        System.out.print("flag (true/false): ");
        boolean flag = parseBooleanSafe(sc);
        System.out.print("label (String): ");
        String label = sc.nextLine().trim();
        System.out.print("extra (double): ");
        double extra = parseDoubleSafe(sc);
        primary.add(new TypeB(flag, label, extra));
    }

    // --- Finders
    public BaseItem findInPrimary(int id) {
        return primary.stream().filter(it -> it.getId() == id).findFirst().orElse(null);
    }

    public BaseItem findInSecondary(int id) {
        return secondary.stream().filter(it -> it.getId() == id).findFirst().orElse(null);
    }

    // --- Range query (inclusivo) su rangeKey() (override nelle sottoclassi se serve)
    public List<BaseItem> getAllWithinRange(double a, double b) {
        double min = Math.min(a, b), max = Math.max(a, b);
        return concat(primary, secondary).stream()
                .filter(it -> {
                    double k = it.rangeKey();
                    return k >= min && k <= max;
                })
                .sorted() // rispetta compareTo del BaseItem/sottoclasse
                .collect(Collectors.toList());
    }

    // --- Move/Remove operations
    public boolean moveToSecondary(int id) {
        BaseItem it = findInPrimary(id);
        if (it == null) return false;
        primary.remove(it);
        secondary.add(it);
        return true;
    }

    public boolean removeFromPrimary(int id) {
        BaseItem it = findInPrimary(id);
        if (it == null) return false;
        return primary.remove(it);
    }

    // --- Print helpers
    public void printPrimary() {
        if (primary.isEmpty()) {
            System.out.println("[Vuoto]");
            return;
        }
        primary.stream().sorted().forEach(System.out::println);
    }

    public void printSecondary() {
        if (secondary.isEmpty()) {
            System.out.println("[Vuoto]");
            return;
        }
        secondary.stream().sorted().forEach(System.out::println);
    }

    // --- Seed helper
    public void seedDemo() {
        primary.add(new TypeA("Alice", "DemoA", 1, 10.5));
        primary.add(new TypeB(true, "DemoB", 5.0));
    }

    // --- Internal utils (minimal, per canvas)
    private static int parseIntSafe(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            try { return Integer.parseInt(s); } catch (NumberFormatException e) { System.out.print("Inserisci un intero valido: "); }
        }
    }

    private static double parseDoubleSafe(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            try { return Double.parseDouble(s); } catch (NumberFormatException e) { System.out.print("Inserisci un double valido: "); }
        }
    }

    private static boolean parseBooleanSafe(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim().toLowerCase();
            if (Objects.equals(s, "true") || Objects.equals(s, "t") || Objects.equals(s, "yes") || Objects.equals(s, "y") || Objects.equals(s, "1")) return true;
            if (Objects.equals(s, "false") || Objects.equals(s, "f") || Objects.equals(s, "no") || Objects.equals(s, "n") || Objects.equals(s, "0")) return false;
            System.out.print("Inserisci true/false (y/n): ");
        }
    }

    private static <T> List<T> concat(List<T> a, List<T> b) {
        List<T> res = new ArrayList<>(a.size() + b.size());
        res.addAll(a); res.addAll(b);
        return res;
    }
}

