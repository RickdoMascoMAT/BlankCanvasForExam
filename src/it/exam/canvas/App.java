package it.exam.canvas;

import it.exam.canvas.domain.Membership;
import it.exam.canvas.manager.Registry;
import it.exam.canvas.util.InputUtils;

import java.util.List;
import java.util.Scanner;

/**
 * App CLI - Menu 8 opzioni, cablato al Registry. Canvas minimale e compilabile.
 * TODO: Rinomina i testi e l'handling secondo il tema d'esame (voli, adozioni, ecc.).
 */
public class App {
    private static final String MENU =
            "\n=== Exam Blank Canvas ===\n" +
            "1) Mostra lista PRIMARIA (e.g. prenotate/disponibili)\n" +
            "2) Mostra lista SECONDARIA (e.g. completate/adottate)\n" +
            "3) Aggiungi elemento TypeA (da input)\n" +
            "4) Aggiungi elemento TypeB (da input)\n" +
            "5) Stampa elementi con rangeKey compresa tra due valori\n" +
            "6) Sposta elemento (id) da PRIMARIA a SECONDARIA\n" +
            "7) Rimuovi elemento (id) dalla PRIMARIA\n" +
            "8) Esci\n";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Registry registry = new Registry();

        // Seed di esempio: uno TypeA e uno TypeB
        registry.seedDemo();

        boolean running = true;
        while (running) {
            System.out.println(MENU);
            int choice = InputUtils.readInt(sc, "Seleziona opzione: ");
            switch (choice) {
                case 1 -> registry.printPrimary();
                case 2 -> registry.printSecondary();
                case 3 -> registry.addBasicFromInput(sc);
                case 4 -> registry.addPremiumFromInput(sc);
                case 5 -> handleRangeQuery(sc, registry);
                case 6 -> handleMove(sc, registry);
                case 7 -> handleRemove(sc, registry);
                case 8 -> running = false;
                default -> System.out.println("Opzione non valida.");
            }
        }
        System.out.println("Bye.");
    }

    private static void handleRangeQuery(Scanner sc, Registry registry) {
        double a = InputUtils.readDouble(sc, "Inserisci primo valore (double): ");
        double b = InputUtils.readDouble(sc, "Inserisci secondo valore (double): ");
        List<Membership> res = registry.getAllWithinRange(a, b);
        if (res.isEmpty()) System.out.println("[Nessun elemento nel range]");
        else res.forEach(System.out::println);
    }

    private static void handleMove(Scanner sc, Registry registry) {
        int id = InputUtils.readInt(sc, "Inserisci id da spostare: ");
        boolean ok = registry.moveToSecondary(id);
        System.out.println(ok ? "Spostato." : "Id non trovato nella PRIMARIA.");
    }

    private static void handleRemove(Scanner sc, Registry registry) {
        int id = InputUtils.readInt(sc, "Inserisci id da rimuovere: ");
        boolean ok = registry.removeFromPrimary(id);
        System.out.println(ok ? "Rimosso." : "Id non trovato nella PRIMARIA.");
    }
}

