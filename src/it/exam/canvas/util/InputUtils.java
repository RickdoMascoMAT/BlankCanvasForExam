package it.exam.canvas.util;

import java.util.Objects;
import java.util.Scanner;

/**
 * Utility basilari per input tipizzato da terminale.
 * In questo canvas sono opzionali (Registry ha già dei reader minimi),
 * ma puoi usarle in App per input più chiari.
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

