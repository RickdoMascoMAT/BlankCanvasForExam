package it.exam.canvas.manager;

import it.exam.canvas.domain.Membership;
import it.exam.canvas.domain.BasicMembership;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Collectors;


public class Registry {
    private final List<Membership> activeMembership;   // es. reserved/available
    private final List<Membership> deactivatedMembership; // es. completed/adopted

    public Registry() {
        this.activeMembership = new ArrayList<>();
        this.deactivatedMembership = new ArrayList<>();
    }

    public List<Membership> getActiveMembership() { return activeMembership; }
    public List<Membership> getDeactivatedMembership() { return deactivatedMembership; }

    // --- Adders from input
    public void addBasicFromInput(Scanner sc) {
        // TODO: adegua le richieste ai campi specifici
        System.out.print("memberName (String): ");
        String f1 = sc.nextLine().trim();
        System.out.print("startDate (int): ");
        String f2 = sc.nextLine().trim();
        System.out.print("endDate (int): ");
        int n1 = parseIntSafe(sc);
        System.out.print("durationMonth[yearmonthday example 20251225: year=2025 month=december(12) day=25] (int): ");
        int n2 = parseIntSafe(sc);
        System.out.print("monthlyFee (double): ");
        double v1 = parseDoubleSafe(sc);
        System.out.print("isPaid (bool): ");
        double b1 = parseDoubleSafe(sc);
        System.out.print("accessHours (String): ");
        String f3 = sc.nextLine().trim();
        System.out.print("lockerIncluded (bool): ");
        String b2 = sc.nextLine().trim();
        activeMembership.add(new BasicMembership(f1, f2, n2));
    }

    public void addPremiumFromInput(Scanner sc) {
        // TODO: adegua le richieste ai campi specifici
        System.out.print("field1 (String): ");
        String f1 = sc.nextLine().trim();
        System.out.print("field2 (String): ");
        String f2 = sc.nextLine().trim();
        System.out.print("number1 (int): ");
        int n1 = parseIntSafe(sc);
        System.out.print("value1 (double): ");
        double v1 = parseDoubleSafe(sc);
        activeMembership.add(new BasicMembership(f1, f2, n1));
    }

    // --- Finders
    public Membership findInPrimary(int id) {
        return activeMembership.stream().filter(it -> it.getId() == id).findFirst().orElse(null);
    }

    public Membership findInSecondary(int id) {
        return deactivatedMembership.stream().filter(it -> it.getId() == id).findFirst().orElse(null);
    }

    // --- Range query (inclusivo) su rangeKey() (override nelle sottoclassi se serve)
    public List<Membership> getAllWithinRange(double a, double b) {
        double min = Math.min(a, b), max = Math.max(a, b);
        return concat(activeMembership, deactivatedMembership).stream()
                .filter(it -> {
                    double k = it.rangeKey();
                    return k >= min && k <= max;
                })
                .sorted() // rispetta compareTo del BaseItem/sottoclasse
                .collect(Collectors.toList());
    }

    // --- Move/Remove operations
    public boolean moveToSecondary(int id) {
        Membership it = findInPrimary(id);
        if (it == null) return false;
        activeMembership.remove(it);
        deactivatedMembership.add(it);
        return true;
    }

    public boolean removeFromPrimary(int id) {
        Membership it = findInPrimary(id);
        if (it == null) return false;
        return activeMembership.remove(it);
    }

    // --- Print helpers
    public void printPrimary() {
        if (activeMembership.isEmpty()) {
            System.out.println("[Vuoto]");
            return;
        }
        activeMembership.stream().sorted().forEach(System.out::println);
    }

    public void printSecondary() {
        if (deactivatedMembership.isEmpty()) {
            System.out.println("[Vuoto]");
            return;
        }
        deactivatedMembership.stream().sorted().forEach(System.out::println);
    }

    // --- Seed helper
    public void seedDemo() {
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

