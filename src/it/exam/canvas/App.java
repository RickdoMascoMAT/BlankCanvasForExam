package it.exam.canvas;

import it.exam.canvas.domain.BaseItem;
import it.exam.canvas.manager.Registry;
import it.exam.canvas.util.InputUtils;
import java.util.List;
import java.util.Scanner;

/**
 * CLASSE MAIN - MENU APPLICAZIONE
 *
 * TODO: Modifica solo le stringhe del MENU e il titolo secondo il tuo esame
 * Il resto è già implementato e funziona per tutti gli esami!
 */
public class App {
    // TODO: Modifica solo queste stringhe secondo il tuo esame
    private static final String TITLE = "=== Exam Blank Canvas ===";
    private static final String OPTION_1 = "Mostra lista PRIMARIA (e.g. prenotazioni riservate, animali disponibili, bici disponibili)";
    private static final String OPTION_2 = "Mostra lista SECONDARIA (e.g. prenotazioni completate, animali adottati, bici noleggiate)";
    private static final String OPTION_3 = "Aggiungi elemento TypeA da input utente";
    private static final String OPTION_4 = "Aggiungi elemento TypeB da input utente";
    private static final String OPTION_5 = "Stampa elementi con valore compreso tra due parametri";
    private static final String OPTION_6 = "Sposta elemento da PRIMARIA a SECONDARIA (es: completa prenotazione, adotta animale)";
    private static final String OPTION_7 = "Rimuovi elemento dalla PRIMARIA (es: cancella prenotazione, rimuovi animale)";

    private static final String MENU =
            "\n" + TITLE + "\n" +
            "1) " + OPTION_1 + "\n" +
            "2) " + OPTION_2 + "\n" +
            "3) " + OPTION_3 + "\n" +
            "4) " + OPTION_4 + "\n" +
            "5) " + OPTION_5 + "\n" +
            "6) " + OPTION_6 + "\n" +
            "7) " + OPTION_7 + "\n" +
            "8) Esci\n";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Registry registry = new Registry();

        // Popolamento iniziale (opzionale - puoi commentare se non serve)
        registry.seedDemo();

        boolean running = true;
        while (running) {
            System.out.println(MENU);
            int choice = InputUtils.readInt(sc, "Seleziona opzione: ");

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
                default -> System.out.println("Opzione non valida. Riprova.");
            }
        }
        sc.close();
    }

    // Metodi helper standard - NON MODIFICARE, funzionano per tutti gli esami
    private static void handleRangeQuery(Scanner sc, Registry registry) {
        double val1 = InputUtils.readDouble(sc, "Inserisci primo valore: ");
        double val2 = InputUtils.readDouble(sc, "Inserisci secondo valore: ");
        List<BaseItem> result = registry.getAllWithinRange(val1, val2);

        if (result.isEmpty()) {
            System.out.println("[Nessun elemento trovato nel range specificato]");
        } else {
            System.out.println("=== Elementi nel range [" + Math.min(val1, val2) + ", " + Math.max(val1, val2) + "] ===");
            result.forEach(System.out::println);
        }
    }

    private static void handleMove(Scanner sc, Registry registry) {
        int id = InputUtils.readInt(sc, "Inserisci ID elemento da spostare: ");
        boolean success = registry.moveToSecondary(id);

        if (success) {
            System.out.println("Elemento spostato con successo!");
        } else {
            System.out.println("Errore: Elemento con ID " + id + " non trovato nella lista primaria.");
        }
    }

    private static void handleRemove(Scanner sc, Registry registry) {
        int id = InputUtils.readInt(sc, "Inserisci ID elemento da rimuovere: ");
        boolean success = registry.removeFromPrimary(id);

        if (success) {
            System.out.println("Elemento rimosso con successo!");
        } else {
            System.out.println("Errore: Elemento con ID " + id + " non trovato nella lista primaria.");
        }
    }
}


