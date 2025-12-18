package it.exam.canvas.util;

import java.util.Objects;
import java.util.Scanner;

/**
 * UTILITY PER INPUT DA TERMINALE
 *
 * Classe di utilità per leggere input dall'utente con validazione.
 * Queste utility sono già implementate e possono essere usate così come sono.
 *
 * METODI DISPONIBILI:
 * - readString(Scanner, prompt) : legge una stringa
 * - readInt(Scanner, prompt) : legge un intero con validazione
 * - readDouble(Scanner, prompt) : legge un double con validazione
 * - readBoolean(Scanner, prompt) : legge un boolean (true/false)
 *
 * UTILIZZO:
 * Scanner sc = new Scanner(System.in);
 * String nome = InputUtils.readString(sc, "Inserisci nome: ");
 * int eta = InputUtils.readInt(sc, "Inserisci età: ");
 * double prezzo = InputUtils.readDouble(sc, "Inserisci prezzo: ");
 * boolean flag = InputUtils.readBoolean(sc, "Inserisci true/false: ");
 */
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
            try { return Integer.parseInt(s); } catch (NumberFormatException e) { System.out.print("Inserisci un intero valido: "); }
        }
    }

    public static double readDouble(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (true) {
            String s = sc.nextLine().trim();
            try { return Double.parseDouble(s); } catch (NumberFormatException e) { System.out.print("Inserisci un double valido: "); }
        }
    }

    public static boolean readBoolean(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (true) {
            String s = sc.nextLine().trim().toLowerCase();
            if (Objects.equals(s, "true") || Objects.equals(s, "t") || Objects.equals(s, "yes") || Objects.equals(s, "y") || Objects.equals(s, "1")) return true;
            if (Objects.equals(s, "false") || Objects.equals(s, "f") || Objects.equals(s, "no") || Objects.equals(s, "n") || Objects.equals(s, "0")) return false;
            System.out.print("Inserisci true/false (y/n): ");
        }
    }
}

