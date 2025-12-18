# 🚀 PATTERN AVANZATI - Esami Complessi

> Complemento al CHEATSHEET_ESAME.md per gestire gerarchie complesse, autenticazione, log, ruoli e associazioni

**Quando usare questi pattern:**
- Esami con 3+ sottoclassi
- Sistema di autenticazione (login/logout)
- Gestione ruoli (Cliente/Dipendente/Admin)
- Log e audit trail
- Associazioni complesse tra classi
- Menu multi-livello

---

## 📑 INDICE RAPIDO

1. [Gerarchie Complesse (3+ Sottoclassi + Ruoli)](#sezione-1)
2. [Autenticazione e Sicurezza](#sezione-2)
3. [Pattern Log e Audit](#sezione-3)
4. [Associazioni tra Classi](#sezione-4)
5. [Validazione Avanzata](#sezione-5)
6. [Manager Multipli](#sezione-6)
7. [Menu Multi-Livello](#sezione-7)
8. [Pattern Pagamenti](#sezione-8)

---

<a name="sezione-1"></a>
## 🏗️ SEZIONE 1: GERARCHIE COMPLESSE

### Pattern: Utente → Cliente / Dipendente / Amministratore

```java
// Classe base astratta
public abstract class Utente implements Comparable<Utente> {
    private static int unique_id = -1;
    private final int id;
    
    // Attributi autenticazione
    private String email;
    private String password;
    private boolean logged;
    private boolean sospeso;
    
    protected Utente(String email, String password) {
        this.id = ++unique_id;
        this.email = email;
        this.password = password;
        this.logged = false;
        this.sospeso = false;
    }
    
    // Metodo astratto per ruolo
    public abstract String getRuolo();
    
    // Autenticazione
    public boolean login(String email, String password) {
        if (this.email.equals(email) && this.password.equals(password) && !sospeso) {
            this.logged = true;
            return true;
        }
        return false;
    }
    
    public void logout() {
        this.logged = false;
    }
    
    // Getter/Setter
    public int getId() { return id; }
    public String getEmail() { return email; }
    public boolean isLogged() { return logged; }
    public boolean isSospeso() { return sospeso; }
    public void setSospeso(boolean sospeso) { this.sospeso = sospeso; }
    
    // Sicurezza: NO getter password!
    public boolean verificaPassword(String password) {
        return this.password.equals(password);
    }
    
    public void cambiaPassword(String nuovaPassword) {
        this.password = nuovaPassword;
    }
    
    @Override
    public int compareTo(Utente other) {
        return this.email.compareTo(other.email);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Utente other = (Utente) obj;
        return id == other.id;
    }
}
```

### Sottoclassi con Ruoli

```java
// CLIENTE
public class Cliente extends Utente {
    private List<Prenotazione> prenotazioni;
    
    public Cliente(String email, String password) {
        super(email, password);
        this.prenotazioni = new ArrayList<>();
    }
    
    @Override
    public String getRuolo() {
        return "CLIENTE";
    }
    
    public void aggiungiPrenotazione(Prenotazione p) {
        prenotazioni.add(p);
    }
    
    public List<Prenotazione> getPrenotazioni() {
        return new ArrayList<>(prenotazioni); // defensive copy
    }
}

// DIPENDENTE
public class Dipendente extends Utente {
    private String dipartimento;
    
    public Dipendente(String email, String password, String dipartimento) {
        super(email, password);
        this.dipartimento = dipartimento;
    }
    
    @Override
    public String getRuolo() {
        return "DIPENDENTE";
    }
    
    public String getDipartimento() { return dipartimento; }
}

// AMMINISTRATORE
public class Amministratore extends Utente {
    private List<String> permessi;
    
    public Amministratore(String email, String password) {
        super(email, password);
        this.permessi = Arrays.asList("VIEW_LOGS", "SUSPEND_USER", "MANAGE_ALL");
    }
    
    @Override
    public String getRuolo() {
        return "AMMINISTRATORE";
    }
    
    public boolean haPermesso(String permesso) {
        return permessi.contains(permesso);
    }
    
    public void sospendiUtente(Utente utente) {
        if (haPermesso("SUSPEND_USER")) {
            utente.setSospeso(true);
        }
    }
}
```

---

<a name="sezione-2"></a>
## 🔐 SEZIONE 2: AUTENTICAZIONE E SICUREZZA

### UserManager con HashMap (Lookup Veloce O(1))

```java
public class UserManager {
    // HashMap per ricerca veloce per email
    private Map<String, Utente> utentiPerEmail;
    private Utente utenteCorrente;
    private LogManager logManager;
    
    public UserManager(LogManager logManager) {
        this.utentiPerEmail = new HashMap<>();
        this.utenteCorrente = null;
        this.logManager = logManager;
    }
    
    // REGISTRAZIONE con validazione
    public boolean registra(String email, String password, String tipoUtente) {
        // 1. Email univoca?
        if (utentiPerEmail.containsKey(email)) {
            System.out.println("Errore: Email già registrata");
            return false;
        }
        
        // 2. Email valida?
        if (!ValidationUtils.isEmailValida(email)) {
            System.out.println("Errore: Email non valida");
            return false;
        }
        
        // 3. Password sicura?
        if (!ValidationUtils.isPasswordSicura(password)) {
            System.out.println(ValidationUtils.getPasswordErrorMessage(password));
            return false;
        }
        
        // 4. Crea utente
        Utente nuovoUtente = switch (tipoUtente.toUpperCase()) {
            case "CLIENTE" -> new Cliente(email, password);
            case "DIPENDENTE" -> new Dipendente(email, password, "Default");
            case "AMMINISTRATORE" -> new Amministratore(email, password);
            default -> null;
        };
        
        if (nuovoUtente == null) {
            System.out.println("Tipo utente non valido");
            return false;
        }
        
        utentiPerEmail.put(email, nuovoUtente);
        logManager.registraLog(nuovoUtente, "REGISTRAZIONE_COMPLETATA");
        System.out.println("✓ Registrazione completata: " + email);
        return true;
    }
    
    // LOGIN
    public boolean login(String email, String password) {
        Utente utente = utentiPerEmail.get(email);
        
        if (utente == null) {
            logManager.registraLog(null, "LOGIN_FALLITO: Email " + email + " non trovata");
            System.out.println("Errore: Email non registrata");
            return false;
        }
        
        if (utente.isSospeso()) {
            logManager.registraLog(utente, "LOGIN_FALLITO: Account sospeso");
            System.out.println("Errore: Account sospeso. Contatta l'amministratore");
            return false;
        }
        
        if (utente.login(email, password)) {
            utenteCorrente = utente;
            logManager.registraLog(utente, "LOGIN_SUCCESS");
            System.out.println("✓ Login effettuato come: " + utente.getRuolo());
            return true;
        }
        
        logManager.registraLog(utente, "LOGIN_FALLITO: Password errata");
        System.out.println("Errore: Password errata");
        return false;
    }
    
    // LOGOUT
    public void logout() {
        if (utenteCorrente != null) {
            logManager.registraLog(utenteCorrente, "LOGOUT");
            utenteCorrente.logout();
            System.out.println("✓ Logout effettuato");
            utenteCorrente = null;
        }
    }
    
    // RECUPERO PASSWORD
    public boolean recuperaPassword(String email) {
        Utente utente = utentiPerEmail.get(email);
        if (utente == null) {
            System.out.println("Email non trovata");
            return false;
        }
        
        // Simulazione invio email
        System.out.println("📧 Email di recupero inviata a: " + email);
        System.out.println("(In produzione: genera token temporaneo)");
        logManager.registraLog(utente, "RECUPERO_PASSWORD_RICHIESTO");
        return true;
    }
    
    // CAMBIO PASSWORD
    public boolean cambiaPassword(String email, String vecchiaPassword, String nuovaPassword) {
        Utente utente = utentiPerEmail.get(email);
        
        if (utente == null || !utente.verificaPassword(vecchiaPassword)) {
            System.out.println("Email o password errata");
            return false;
        }
        
        if (!ValidationUtils.isPasswordSicura(nuovaPassword)) {
            System.out.println(ValidationUtils.getPasswordErrorMessage(nuovaPassword));
            return false;
        }
        
        utente.cambiaPassword(nuovaPassword);
        logManager.registraLog(utente, "PASSWORD_MODIFICATA");
        System.out.println("✓ Password aggiornata con successo");
        return true;
    }
    
    // Getter
    public Utente getUtenteCorrente() {
        return utenteCorrente;
    }
    
    public boolean isSessioneAttiva() {
        return utenteCorrente != null && utenteCorrente.isLogged();
    }
    
    public Utente findByEmail(String email) {
        return utentiPerEmail.get(email);
    }
}
```

---

<a name="sezione-3"></a>
## 📝 SEZIONE 3: PATTERN LOG E AUDIT

### Classe Log con Timestamp

```java
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Log {
    private static int unique_id = -1;
    private final int id;
    
    private Utente utente;  // può essere null per azioni di sistema
    private String azione;
    private LocalDateTime timestamp;
    
    public Log(Utente utente, String azione) {
        this.id = ++unique_id;
        this.utente = utente;
        this.azione = azione;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getter
    public int getId() { return id; }
    public Utente getUtente() { return utente; }
    public String getAzione() { return azione; }
    public LocalDateTime getTimestamp() { return timestamp; }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String utenteInfo = (utente != null) 
            ? utente.getEmail() + " (ID=" + utente.getId() + ")"
            : "SISTEMA";
        
        return String.format("[%s] %s | %s",
            timestamp.format(formatter),
            utenteInfo,
            azione
        );
    }
}
```

### LogManager con Analisi

```java
import java.util.stream.Collectors;
import java.util.Map;

public class LogManager {
    private List<Log> logs;
    
    public LogManager() {
        this.logs = new ArrayList<>();
    }
    
    // Registra azione
    public void registraLog(Utente utente, String azione) {
        Log log = new Log(utente, azione);
        logs.add(log);
    }
    
    // Visualizza tutti (solo Admin)
    public void visualizzaLogs(Utente richiedente) {
        if (!(richiedente instanceof Amministratore)) {
            System.out.println("❌ Errore: Permesso negato");
            return;
        }
        
        if (logs.isEmpty()) {
            System.out.println("[Nessun log]");
            return;
        }
        
        System.out.println("\n=== LOG DI SISTEMA (" + logs.size() + " entries) ===");
        logs.forEach(System.out::println);
    }
    
    // Filtra per utente
    public List<Log> getLogPerUtente(Utente utente) {
        return logs.stream()
            .filter(log -> log.getUtente() != null && 
                          log.getUtente().getId() == utente.getId())
            .collect(Collectors.toList());
    }
    
    // Filtra per azione
    public List<Log> getLogPerAzione(String azioneKeyword) {
        return logs.stream()
            .filter(log -> log.getAzione().contains(azioneKeyword))
            .collect(Collectors.toList());
    }
    
    // ANALISI AI - Comportamenti sospetti
    public void analizzaComportamentiSospetti() {
        System.out.println("\n=== 🤖 Analisi AI dei Log ===");
        
        // 1. Login falliti ripetuti
        Map<String, Long> loginFalliti = logs.stream()
            .filter(log -> log.getAzione().contains("LOGIN_FALLITO"))
            .filter(log -> log.getUtente() != null)
            .collect(Collectors.groupingBy(
                log -> log.getUtente().getEmail(),
                Collectors.counting()
            ));
        
        System.out.println("\n🔍 Login falliti:");
        loginFalliti.forEach((email, count) -> {
            if (count >= 3) {
                System.out.println("  ⚠️ SOSPETTO: " + email + " - " + count + " tentativi falliti");
            } else {
                System.out.println("  ✓ " + email + " - " + count + " tentativi");
            }
        });
        
        // 2. Attività insolite (troppe prenotazioni)
        Map<String, Long> azioniPerUtente = logs.stream()
            .filter(log -> log.getAzione().contains("PRENOTAZIONE_CREATA"))
            .filter(log -> log.getUtente() != null)
            .collect(Collectors.groupingBy(
                log -> log.getUtente().getEmail(),
                Collectors.counting()
            ));
        
        System.out.println("\n🔍 Attività prenotazioni:");
        azioniPerUtente.forEach((email, count) -> {
            if (count > 10) {
                System.out.println("  ⚠️ ANOMALIA: " + email + " - " + count + " prenotazioni (sospetto bot)");
            } else {
                System.out.println("  ✓ " + email + " - " + count + " prenotazioni");
            }
        });
        
        // 3. Account sospesi
        long accountSospesi = logs.stream()
            .filter(log -> log.getAzione().contains("ACCOUNT_SOSPESO"))
            .count();
        
        System.out.println("\n📊 Statistiche sicurezza:");
        System.out.println("  - Account sospesi: " + accountSospesi);
        System.out.println("  - Totale log: " + logs.size());
    }
    
    // Statistiche generali
    public void stampaStatistiche() {
        System.out.println("\n=== 📊 Statistiche Log ===");
        System.out.println("Totale log: " + logs.size());
        
        long loginSuccess = logs.stream()
            .filter(log -> log.getAzione().contains("LOGIN_SUCCESS"))
            .count();
        
        long loginFailed = logs.stream()
            .filter(log -> log.getAzione().contains("LOGIN_FALLITO"))
            .count();
        
        long registrazioni = logs.stream()
            .filter(log -> log.getAzione().contains("REGISTRAZIONE"))
            .count();
        
        System.out.println("Login riusciti: " + loginSuccess);
        System.out.println("Login falliti: " + loginFailed);
        System.out.println("Registrazioni: " + registrazioni);
    }
}
```

---

<a name="sezione-4"></a>
## 🔗 SEZIONE 4: ASSOCIAZIONI TRA CLASSI

### Composizione: Prenotazione → Pagamento + Taxi

```java
import java.time.LocalDate;

public class Prenotazione {
    private static int unique_id = -1;
    private final int id;
    
    private Cliente cliente;           // Associazione many-to-one
    private LocalDate dataVisita;
    private int numeroPostiPrenotati;
    
    // Associazioni opzionali (nullable)
    private Pagamento pagamento;       // one-to-one
    private ServizioTaxi taxi;         // one-to-one opzionale
    
    public Prenotazione(Cliente cliente, LocalDate dataVisita, int posti) {
        this.id = ++unique_id;
        this.cliente = cliente;
        this.dataVisita = dataVisita;
        this.numeroPostiPrenotati = posti;
        this.pagamento = null;
        this.taxi = null;
    }
    
    // Associa pagamento
    public void aggiungiPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }
    
    // Associa taxi
    public void aggiungiTaxi(ServizioTaxi taxi) {
        this.taxi = taxi;
    }
    
    // Verifica stato
    public boolean isPagata() {
        return pagamento != null && pagamento.isCompletato();
    }
    
    public boolean hasTaxi() {
        return taxi != null;
    }
    
    // Calcola costo totale
    public double calcolaCostoTotale(double prezzoVisitaUnitario) {
        double totale = prezzoVisitaUnitario * numeroPostiPrenotati;
        if (taxi != null) {
            totale += taxi.getPrezzo();
        }
        return totale;
    }
    
    // Getter
    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public LocalDate getDataVisita() { return dataVisita; }
    public int getNumeroPostiPrenotati() { return numeroPostiPrenotati; }
    public Pagamento getPagamento() { return pagamento; }
    public ServizioTaxi getTaxi() { return taxi; }
    
    @Override
    public String toString() {
        return String.format("Prenotazione{id=%d, cliente=%s, data=%s, posti=%d, taxi=%s, pagata=%s}",
            id, cliente.getEmail(), dataVisita, numeroPostiPrenotati,
            hasTaxi() ? "SI" : "NO",
            isPagata() ? "SI" : "NO"
        );
    }
}
```

### Classe Pagamento con Enum

```java
import java.time.LocalDateTime;

public class Pagamento {
    public enum MetodoPagamento {
        CONTANTI, CARTA_CREDITO, PAYPAL, BONIFICO
    }
    
    private static int unique_id = -1;
    private final int id;
    
    private double importo;
    private String valuta;
    private LocalDateTime dataPagamento;
    private MetodoPagamento metodo;
    private boolean completato;
    
    public Pagamento(double importo, String valuta, MetodoPagamento metodo) {
        this.id = ++unique_id;
        this.importo = importo;
        this.valuta = valuta;
        this.metodo = metodo;
        this.completato = false;
        this.dataPagamento = null;
    }
    
    // Completa pagamento
    public boolean completa() {
        if (completato) {
            System.out.println("⚠️ Pagamento già completato");
            return false;
        }
        
        this.completato = true;
        this.dataPagamento = LocalDateTime.now();
        System.out.println("✓ Pagamento completato: " + importo + " " + valuta);
        return true;
    }
    
    // Simulazione PayPal
    public static Pagamento pagaConPayPal(double importo, String emailCliente) {
        System.out.println("\n🔗 Reindirizzamento a PayPal...");
        System.out.println("   Importo: " + importo + " EUR");
        System.out.println("   Email: " + emailCliente);
        System.out.println("   [Simulazione: pagamento autorizzato]");
        
        Pagamento p = new Pagamento(importo, "EUR", MetodoPagamento.PAYPAL);
        p.completa();
        return p;
    }
    
    // Getter
    public int getId() { return id; }
    public double getImporto() { return importo; }
    public boolean isCompletato() { return completato; }
    public MetodoPagamento getMetodo() { return metodo; }
    
    @Override
    public String toString() {
        return String.format("Pagamento{id=%d, importo=%.2f %s, metodo=%s, completato=%s}",
            id, importo, valuta, metodo, completato ? "SI" : "NO");
    }
}
```

### Classe ServizioTaxi

```java
public class ServizioTaxi {
    private static int unique_id = -1;
    private final int id;
    
    private String indirizzoPartenza;
    private boolean andataRitorno;
    private double prezzo;
    
    public ServizioTaxi(String indirizzoPartenza, boolean andataRitorno) {
        this.id = ++unique_id;
        this.indirizzoPartenza = indirizzoPartenza;
        this.andataRitorno = andataRitorno;
        // Calcolo prezzo semplificato
        this.prezzo = andataRitorno ? 50.0 : 30.0;
    }
    
    public int getId() { return id; }
    public String getIndirizzoPartenza() { return indirizzoPartenza; }
    public boolean isAndataRitorno() { return andataRitorno; }
    public double getPrezzo() { return prezzo; }
    
    @Override
    public String toString() {
        return String.format("Taxi{da=%s, tipo=%s, prezzo=%.2f EUR}",
            indirizzoPartenza,
            andataRitorno ? "Andata/Ritorno" : "Solo andata",
            prezzo);
    }
}
```

---

<a name="sezione-5"></a>
## ✅ SEZIONE 5: VALIDAZIONE AVANZATA

### ValidationUtils - Regex e Controlli

```java
import java.time.LocalDate;

public final class ValidationUtils {
    private ValidationUtils() {} // non istanziabile
    
    // EMAIL (RFC 5322 semplificato)
    public static boolean isEmailValida(String email) {
        if (email == null || email.isEmpty()) return false;
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(regex);
    }
    
    // PASSWORD SICURA
    // Requisiti: min 8 char, 1 maiuscola, 1 minuscola, 1 numero
    public static boolean isPasswordSicura(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        boolean hasMaiuscola = password.chars().anyMatch(Character::isUpperCase);
        boolean hasMinuscola = password.chars().anyMatch(Character::isLowerCase);
        boolean hasNumero = password.chars().anyMatch(Character::isDigit);
        
        return hasMaiuscola && hasMinuscola && hasNumero;
    }
    
    // Messaggio errore dettagliato
    public static String getPasswordErrorMessage(String password) {
        if (password == null || password.isEmpty()) {
            return "Password vuota";
        }
        if (password.length() < 8) {
            return "Password troppo corta (minimo 8 caratteri)";
        }
        if (!password.chars().anyMatch(Character::isUpperCase)) {
            return "Password deve contenere almeno una MAIUSCOLA";
        }
        if (!password.chars().anyMatch(Character::isLowerCase)) {
            return "Password deve contenere almeno una minuscola";
        }
        if (!password.chars().anyMatch(Character::isDigit)) {
            return "Password deve contenere almeno un numero (0-9)";
        }
        return "Password valida";
    }
    
    // CODICE FISCALE ITALIANO
    public static boolean isCodiceFiscaleValido(String cf) {
        if (cf == null) return false;
        // Formato: RSSMRA85M01H501Z (6 lettere + 2 cifre + 1 lettera + 2 cifre + 1 lettera + 3 cifre + 1 lettera)
        String regex = "^[A-Z]{6}\\d{2}[A-Z]\\d{2}[A-Z]\\d{3}[A-Z]$";
        return cf.matches(regex);
    }
    
    // TELEFONO ITALIANO
    public static boolean isTelefonoValido(String telefono) {
        if (telefono == null) return false;
        // Accetta: +39 333 1234567, 3331234567, 0461123456
        String cleaned = telefono.replaceAll("\\s", "");
        String regex = "^(\\+39)?\\d{9,10}$";
        return cleaned.matches(regex);
    }
    
    // DATA FUTURA
    public static boolean isDataFutura(LocalDate data) {
        return data != null && data.isAfter(LocalDate.now());
    }
    
    // DATA PASSATA
    public static boolean isDataPassata(LocalDate data) {
        return data != null && data.isBefore(LocalDate.now());
    }
    
    // RANGE NUMERICO
    public static boolean isInRange(int valore, int min, int max) {
        return valore >= min && valore <= max;
    }
    
    public static boolean isInRange(double valore, double min, double max) {
        return valore >= min && valore <= max;
    }
    
    // STRINGA NON VUOTA
    public static boolean isNonEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }
    
    // LUNGHEZZA STRINGA
    public static boolean isLengthInRange(String str, int min, int max) {
        return str != null && str.length() >= min && str.length() <= max;
    }
}
```

---

<a name="sezione-6"></a>
## 📦 SEZIONE 6: MANAGER MULTIPLI

### PrenotazioneManager

```java
public class PrenotazioneManager {
    private List<Prenotazione> prenotazioni;
    private LogManager logManager;
    private double prezzoVisitaCorrente;
    
    public PrenotazioneManager(LogManager logManager) {
        this.prenotazioni = new ArrayList<>();
        this.logManager = logManager;
        this.prezzoVisitaCorrente = 15.0;  // default
    }
    
    // CREA PRENOTAZIONE
    public Prenotazione creaPrenotazione(Cliente cliente, LocalDate data, int posti) {
        // Validazione
        if (!ValidationUtils.isDataFutura(data)) {
            System.out.println("❌ La data deve essere futura");
            return null;
        }
        
        if (!ValidationUtils.isInRange(posti, 1, 20)) {
            System.out.println("❌ Numero posti deve essere tra 1 e 20");
            return null;
        }
        
        Prenotazione p = new Prenotazione(cliente, data, posti);
        prenotazioni.add(p);
        cliente.aggiungiPrenotazione(p);
        
        logManager.registraLog(cliente, "PRENOTAZIONE_CREATA: ID=" + p.getId());
        System.out.println("✓ Prenotazione creata! ID: " + p.getId());
        return p;
    }
    
    // AGGIUNGI TAXI
    public boolean aggiungiTaxi(int idPrenotazione, String indirizzo, 
                                boolean andataRitorno, Cliente cliente) {
        Prenotazione p = findPrenotazione(idPrenotazione);
        
        if (p == null) {
            System.out.println("❌ Prenotazione non trovata");
            return false;
        }
        
        if (!p.getCliente().equals(cliente)) {
            System.out.println("❌ Non autorizzato");
            return false;
        }
        
        if (p.hasTaxi()) {
            System.out.println("❌ Taxi già presente");
            return false;
        }
        
        ServizioTaxi taxi = new ServizioTaxi(indirizzo, andataRitorno);
        p.aggiungiTaxi(taxi);
        
        logManager.registraLog(cliente, "TAXI_AGGIUNTO: Prenotazione " + idPrenotazione);
        System.out.println("✓ Taxi aggiunto: " + taxi);
        return true;
    }
    
    // PROCESSA PAGAMENTO
    public boolean processaPagamento(int idPrenotazione, String metodoPagamento, 
                                     Cliente cliente) {
        Prenotazione p = findPrenotazione(idPrenotazione);
        
        if (p == null || !p.getCliente().equals(cliente)) {
            System.out.println("❌ Prenotazione non trovata");
            return false;
        }
        
        if (p.isPagata()) {
            System.out.println("❌ Già pagata");
            return false;
        }
        
        double costoTotale = p.calcolaCostoTotale(prezzoVisitaCorrente);
        Pagamento pagamento;
        
        switch (metodoPagamento.toUpperCase()) {
            case "PAYPAL" -> {
                pagamento = Pagamento.pagaConPayPal(costoTotale, cliente.getEmail());
            }
            case "CARTA" -> {
                pagamento = new Pagamento(costoTotale, "EUR", 
                                         Pagamento.MetodoPagamento.CARTA_CREDITO);
                System.out.println("💳 Inserisci dati carta...");
                System.out.println("   [Simulazione: pagamento autorizzato]");
                pagamento.completa();
            }
            case "CONTANTI" -> {
                pagamento = new Pagamento(costoTotale, "EUR", 
                                         Pagamento.MetodoPagamento.CONTANTI);
                System.out.println("💶 Pagamento da effettuare alla visita: " + costoTotale + " EUR");
                // NON completare ora
            }
            default -> {
                System.out.println("❌ Metodo non valido");
                return false;
            }
        }
        
        p.aggiungiPagamento(pagamento);
        logManager.registraLog(cliente, "PAGAMENTO: " + costoTotale + " EUR (" + metodoPagamento + ")");
        return true;
    }
    
    // CANCELLA PRENOTAZIONE
    public boolean cancellaPrenotazione(int idPrenotazione, Cliente cliente) {
        Prenotazione p = findPrenotazione(idPrenotazione);
        
        if (p == null || !p.getCliente().equals(cliente)) {
            return false;
        }
        
        // Verifica se può cancellare (es: almeno 24h prima)
        if (p.getDataVisita().isBefore(LocalDate.now().plusDays(1))) {
            System.out.println("❌ Impossibile cancellare (visita tra meno di 24h)");
            return false;
        }
        
        prenotazioni.remove(p);
        logManager.registraLog(cliente, "PRENOTAZIONE_CANCELLATA: ID=" + idPrenotazione);
        System.out.println("✓ Prenotazione cancellata");
        return true;
    }
    
    // VISUALIZZA PER CLIENTE
    public void visualizzaPrenotazioniCliente(Cliente cliente) {
        List<Prenotazione> prenotazioniCliente = prenotazioni.stream()
            .filter(p -> p.getCliente().equals(cliente))
            .sorted((p1, p2) -> p1.getDataVisita().compareTo(p2.getDataVisita()))
            .collect(Collectors.toList());
        
        if (prenotazioniCliente.isEmpty()) {
            System.out.println("[Nessuna prenotazione]");
            return;
        }
        
        System.out.println("\n=== Le tue prenotazioni (" + prenotazioniCliente.size() + ") ===");
        prenotazioniCliente.forEach(System.out::println);
    }
    
    // VISUALIZZA TUTTE (Dipendente/Admin)
    public void visualizzaTuttePrenotazioni(Utente richiedente) {
        if (!(richiedente instanceof Dipendente || richiedente instanceof Amministratore)) {
            System.out.println("❌ Permesso negato");
            return;
        }
        
        if (prenotazioni.isEmpty()) {
            System.out.println("[Nessuna prenotazione]");
            return;
        }
        
        System.out.println("\n=== Tutte le prenotazioni (" + prenotazioni.size() + ") ===");
        prenotazioni.stream()
            .sorted((p1, p2) -> p1.getDataVisita().compareTo(p2.getDataVisita()))
            .forEach(System.out::println);
    }
    
    // AGGIORNA PREZZO (Dipendente)
    public void aggiornaPrezzoVisita(double nuovoPrezzo, Dipendente dipendente) {
        if (!ValidationUtils.isInRange(nuovoPrezzo, 5.0, 100.0)) {
            System.out.println("❌ Prezzo deve essere tra 5 e 100 EUR");
            return;
        }
        
        this.prezzoVisitaCorrente = nuovoPrezzo;
        logManager.registraLog(dipendente, "PREZZO_AGGIORNATO: " + nuovoPrezzo + " EUR");
        System.out.println("✓ Prezzo aggiornato: " + nuovoPrezzo + " EUR");
    }
    
    public double getPrezzoVisitaCorrente() {
        return prezzoVisitaCorrente;
    }
    
    private Prenotazione findPrenotazione(int id) {
        return prenotazioni.stream()
            .filter(p -> p.getId() == id)
            .findFirst()
            .orElse(null);
    }
}
```

---

<a name="sezione-7"></a>
## 🎛️ SEZIONE 7: MENU MULTI-LIVELLO

### App con Routing per Ruoli

```java
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Inizializzazione manager
        LogManager logManager = new LogManager();
        UserManager userManager = new UserManager(logManager);
        PrenotazioneManager prenotazioneManager = new PrenotazioneManager(logManager);
        
        // Menu principale
        menuPreLogin(sc, userManager, prenotazioneManager, logManager);
        
        sc.close();
        System.out.println("Programma terminato");
    }
    
    // MENU PRE-LOGIN
    private static void menuPreLogin(Scanner sc, UserManager um, 
                                     PrenotazioneManager pm, LogManager lm) {
        while (true) {
            System.out.println("\n╔═══════════════════════════╗");
            System.out.println("║  SISTEMA PRENOTAZIONI     ║");
            System.out.println("╚═══════════════════════════╝");
            System.out.println("1) 🔐 Login");
            System.out.println("2) 📝 Registrazione");
            System.out.println("3) 🔑 Recupera password");
            System.out.println("4) ❌ Esci");
            
            int scelta = InputUtils.readInt(sc, "\n➤ Scelta: ");
            
            switch (scelta) {
                case 1 -> {
                    if (handleLogin(sc, um)) {
                        // Routing basato su ruolo
                        routeToMenuByRole(sc, um, pm, lm);
                    }
                }
                case 2 -> handleRegistrazione(sc, um);
                case 3 -> handleRecuperoPassword(sc, um);
                case 4 -> {
                    System.out.println("👋 Arrivederci!");
                    return;
                }
                default -> System.out.println("❌ Opzione non valida");
            }
        }
    }
    
    // ROUTING PER RUOLO
    private static void routeToMenuByRole(Scanner sc, UserManager um, 
                                          PrenotazioneManager pm, LogManager lm) {
        Utente utente = um.getUtenteCorrente();
        
        if (utente instanceof Cliente) {
            menuCliente(sc, um, pm, (Cliente) utente);
        } else if (utente instanceof Dipendente) {
            menuDipendente(sc, um, pm, lm, (Dipendente) utente);
        } else if (utente instanceof Amministratore) {
            menuAmministratore(sc, um, lm, (Amministratore) utente);
        }
    }
    
    // MENU CLIENTE
    private static void menuCliente(Scanner sc, UserManager um, 
                                    PrenotazioneManager pm, Cliente cliente) {
        while (um.isSessioneAttiva()) {
            System.out.println("\n╔═══════════════════════════╗");
            System.out.println("║  MENU CLIENTE             ║");
            System.out.println("║  " + cliente.getEmail().substring(0, Math.min(20, cliente.getEmail().length())));
            System.out.println("╚═══════════════════════════╝");
            System.out.println("1) 📋 Le mie prenotazioni");
            System.out.println("2) ➕ Nuova prenotazione");
            System.out.println("3) 🚕 Aggiungi taxi");
            System.out.println("4) 💳 Effettua pagamento");
            System.out.println("5) ❌ Cancella prenotazione");
            System.out.println("6) 🔓 Logout");
            
            int scelta = InputUtils.readInt(sc, "\n➤ Scelta: ");
            
            switch (scelta) {
                case 1 -> pm.visualizzaPrenotazioniCliente(cliente);
                case 2 -> handleCreaPrenotazione(sc, pm, cliente);
                case 3 -> handleAggiungiTaxi(sc, pm, cliente);
                case 4 -> handlePagamento(sc, pm, cliente);
                case 5 -> handleCancellaPrenotazione(sc, pm, cliente);
                case 6 -> {
                    um.logout();
                    return;
                }
                default -> System.out.println("❌ Opzione non valida");
            }
        }
    }
    
    // MENU DIPENDENTE
    private static void menuDipendente(Scanner sc, UserManager um, 
                                       PrenotazioneManager pm, LogManager lm,
                                       Dipendente dipendente) {
        while (um.isSessioneAttiva()) {
            System.out.println("\n╔═══════════════════════════╗");
            System.out.println("║  MENU DIPENDENTE          ║");
            System.out.println("╚═══════════════════════════╝");
            System.out.println("1) 📋 Tutte le prenotazioni");
            System.out.println("2) 💶 Aggiorna prezzo visita");
            System.out.println("3) 📊 Visualizza statistiche");
            System.out.println("4) 🔓 Logout");
            
            int scelta = InputUtils.readInt(sc, "\n➤ Scelta: ");
            
            switch (scelta) {
                case 1 -> pm.visualizzaTuttePrenotazioni(dipendente);
                case 2 -> {
                    double prezzo = InputUtils.readDouble(sc, "Nuovo prezzo (EUR): ");
                    pm.aggiornaPrezzoVisita(prezzo, dipendente);
                }
                case 3 -> lm.stampaStatistiche();
                case 4 -> {
                    um.logout();
                    return;
                }
                default -> System.out.println("❌ Opzione non valida");
            }
        }
    }
    
    // MENU AMMINISTRATORE
    private static void menuAmministratore(Scanner sc, UserManager um, 
                                           LogManager lm, Amministratore admin) {
        while (um.isSessioneAttiva()) {
            System.out.println("\n╔═══════════════════════════╗");
            System.out.println("║  MENU AMMINISTRATORE      ║");
            System.out.println("╚═══════════════════════════╝");
            System.out.println("1) 📜 Visualizza log di sistema");
            System.out.println("2) 🤖 Analisi AI comportamenti");
            System.out.println("3) 🚫 Sospendi utente");
            System.out.println("4) 📊 Statistiche log");
            System.out.println("5) 🔓 Logout");
            
            int scelta = InputUtils.readInt(sc, "\n➤ Scelta: ");
            
            switch (scelta) {
                case 1 -> lm.visualizzaLogs(admin);
                case 2 -> lm.analizzaComportamentiSospetti();
                case 3 -> handleSospendiUtente(sc, um, admin);
                case 4 -> lm.stampaStatistiche();
                case 5 -> {
                    um.logout();
                    return;
                }
                default -> System.out.println("❌ Opzione non valida");
            }
        }
    }
    
    // ========== HELPER METHODS ==========
    
    private static boolean handleLogin(Scanner sc, UserManager um) {
        System.out.println("\n=== LOGIN ===");
        String email = InputUtils.readString(sc, "Email: ");
        String password = InputUtils.readString(sc, "Password: ");
        return um.login(email, password);
    }
    
    private static void handleRegistrazione(Scanner sc, UserManager um) {
        System.out.println("\n=== REGISTRAZIONE ===");
        String email = InputUtils.readString(sc, "Email: ");
        String password = InputUtils.readString(sc, "Password: ");
        
        if (!ValidationUtils.isPasswordSicura(password)) {
            System.out.println("❌ " + ValidationUtils.getPasswordErrorMessage(password));
            return;
        }
        
        String tipo = InputUtils.readString(sc, "Tipo (CLIENTE/DIPENDENTE): ").toUpperCase();
        um.registra(email, password, tipo);
    }
    
    private static void handleRecuperoPassword(Scanner sc, UserManager um) {
        String email = InputUtils.readString(sc, "Email: ");
        um.recuperaPassword(email);
    }
    
    private static void handleCreaPrenotazione(Scanner sc, PrenotazioneManager pm, Cliente cliente) {
        System.out.println("\n=== NUOVA PRENOTAZIONE ===");
        System.out.println("Prezzo visita: " + pm.getPrezzoVisitaCorrente() + " EUR");
        
        String dataStr = InputUtils.readString(sc, "Data visita (YYYY-MM-DD): ");
        LocalDate data;
        try {
            data = LocalDate.parse(dataStr);
        } catch (Exception e) {
            System.out.println("❌ Data non valida");
            return;
        }
        
        int posti = InputUtils.readInt(sc, "Numero posti: ");
        pm.creaPrenotazione(cliente, data, posti);
    }
    
    private static void handleAggiungiTaxi(Scanner sc, PrenotazioneManager pm, Cliente cliente) {
        int id = InputUtils.readInt(sc, "ID prenotazione: ");
        String indirizzo = InputUtils.readString(sc, "Indirizzo partenza: ");
        boolean andataRitorno = InputUtils.readBoolean(sc, "Andata e ritorno? (y/n): ");
        
        pm.aggiungiTaxi(id, indirizzo, andataRitorno, cliente);
    }
    
    private static void handlePagamento(Scanner sc, PrenotazioneManager pm, Cliente cliente) {
        int id = InputUtils.readInt(sc, "ID prenotazione: ");
        
        System.out.println("\n💳 Metodo pagamento:");
        System.out.println("1) PayPal");
        System.out.println("2) Carta di credito");
        System.out.println("3) Contanti (alla visita)");
        
        int metodo = InputUtils.readInt(sc, "Scelta: ");
        String metodoPagamento = switch (metodo) {
            case 1 -> "PAYPAL";
            case 2 -> "CARTA";
            case 3 -> "CONTANTI";
            default -> "CARTA";
        };
        
        pm.processaPagamento(id, metodoPagamento, cliente);
    }
    
    private static void handleCancellaPrenotazione(Scanner sc, PrenotazioneManager pm, Cliente cliente) {
        int id = InputUtils.readInt(sc, "ID prenotazione: ");
        pm.cancellaPrenotazione(id, cliente);
    }
    
    private static void handleSospendiUtente(Scanner sc, UserManager um, Amministratore admin) {
        String email = InputUtils.readString(sc, "Email utente da sospendere: ");
        Utente utente = um.findByEmail(email);
        
        if (utente == null) {
            System.out.println("❌ Utente non trovato");
            return;
        }
        
        if (utente instanceof Amministratore) {
            System.out.println("❌ Impossibile sospendere un amministratore");
            return;
        }
        
        admin.sospendiUtente(utente);
        System.out.println("✓ Utente sospeso: " + email);
    }
}
```

---

<a name="sezione-8"></a>
## 💳 SEZIONE 8: PATTERN PAGAMENTI

### Già coperto nella Sezione 4 (classe Pagamento)

Elementi chiave:
- ✅ Enum per metodi pagamento
- ✅ Flag `completato`
- ✅ Timestamp pagamento
- ✅ Simulazione PayPal
- ✅ Gestione pagamento "alla visita" (non completato subito)

---

## 📋 CHECKLIST PATTERN AVANZATI

### Quando implementare un esame complesso, verifica:

**Gerarchie (Sezione 1):**
- [ ] Classe base `Utente` con email, password, logged, sospeso
- [ ] 3 sottoclassi: Cliente, Dipendente, Amministratore
- [ ] Metodo astratto `getRuolo()`
- [ ] `equals()` per ID, `compareTo()` per email

**Autenticazione (Sezione 2):**
- [ ] UserManager con HashMap<String, Utente>
- [ ] Registrazione con validazione email + password
- [ ] Login con check sospensione
- [ ] Logout
- [ ] Recupero password (simulato)
- [ ] Cambio password

**Log (Sezione 3):**
- [ ] Classe Log con timestamp (LocalDateTime)
- [ ] LogManager con ArrayList<Log>
- [ ] Registra azioni: login, registrazione, prenotazioni, pagamenti
- [ ] Visualizzazione log (solo Admin)
- [ ] Analisi AI comportamenti sospetti

**Associazioni (Sezione 4):**
- [ ] Prenotazione → Cliente (many-to-one)
- [ ] Prenotazione → Pagamento (one-to-one opzionale)
- [ ] Prenotazione → ServizioTaxi (one-to-one opzionale)
- [ ] Metodi `aggiungiPagamento()`, `aggiungiTaxi()`
- [ ] Calcolo costo totale con taxi opzionale

**Validazione (Sezione 5):**
- [ ] ValidationUtils con metodi statici
- [ ] Regex email
- [ ] Password sicura (8+ char, maiuscola, minuscola, numero)
- [ ] Messaggio errore dettagliato
- [ ] Data futura
- [ ] Range numerico

**Manager (Sezione 6):**
- [ ] PrenotazioneManager separato
- [ ] Metodi CRUD: crea, visualizza, cancella
- [ ] Associazione taxi
- [ ] Processamento pagamento
- [ ] Aggiornamento prezzo (solo Dipendente)

**Menu (Sezione 7):**
- [ ] Menu pre-login (Login/Registrazione/Recupero/Esci)
- [ ] Routing basato su ruolo (instanceof)
- [ ] Menu Cliente (prenotazioni, taxi, pagamenti)
- [ ] Menu Dipendente (visualizza tutte, aggiorna prezzi)
- [ ] Menu Admin (log, sospensioni, statistiche)
- [ ] Logout da ogni menu

---

## ⏱️ TEMPO STIMATO ESAME COMPLESSO

| Fase | Minuti | Totale |
|------|--------|--------|
| Lettura consegna + UML mentale | 20 | 20 |
| Classe Utente + 3 sottoclassi | 40 | 60 |
| UserManager + autenticazione | 40 | 100 |
| Classi supporto (Prenotazione, Pagamento, Log, Taxi) | 30 | 130 |
| PrenotazioneManager + LogManager | 30 | 160 |
| Menu multi-livello | 30 | 190 |
| Test + fix errori | 20 | 210 |

**Totale: ~3.5 ore** (per esame molto articolato come `forseConsegna.txt`)

---

## 🎯 IMPORT NECESSARI

```java
// Per Log e Pagamento
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Per Prenotazione
import java.time.LocalDate;

// Per HashMap
import java.util.HashMap;
import java.util.Map;

// Per List e ArrayList
import java.util.List;
import java.util.ArrayList;

// Per Streams
import java.util.stream.Collectors;

// Per Arrays
import java.util.Arrays;

// Per Scanner
import java.util.Scanner;
```

---

## 🚨 ERRORI COMUNI PATTERN AVANZATI

### ❌ Dimenticare validazione ruolo
```java
// SBAGLIATO
public void visualizzaLogs() {
    logs.forEach(System.out::println);
}

// GIUSTO
public void visualizzaLogs(Utente richiedente) {
    if (!(richiedente instanceof Amministratore)) {
        System.out.println("Permesso negato");
        return;
    }
    logs.forEach(System.out::println);
}
```

### ❌ Password in chiaro nel toString
```java
// SBAGLIATO - espone password!
@Override
public String toString() {
    return "Utente{email=" + email + ", password=" + password + "}";
}

// GIUSTO
@Override
public String toString() {
    return "Utente{email=" + email + ", logged=" + logged + "}";
}
```

### ❌ Non controllare associazioni null
```java
// SBAGLIATO
public double calcolaCostoTotale() {
    return prezzoBase + taxi.getPrezzo();  // NullPointerException!
}

// GIUSTO
public double calcolaCostoTotale() {
    double totale = prezzoBase;
    if (taxi != null) {
        totale += taxi.getPrezzo();
    }
    return totale;
}
```

### ❌ HashMap vs ArrayList per ricerca
```java
// LENTO - O(n) per ogni ricerca
List<Utente> utenti = new ArrayList<>();
Utente u = utenti.stream()
    .filter(utente -> utente.getEmail().equals(email))
    .findFirst().orElse(null);

// VELOCE - O(1)
Map<String, Utente> utenti = new HashMap<>();
Utente u = utenti.get(email);
```

---

## 🏆 CONCLUSIONE

Ora hai:
1. ✅ Pattern base (CHEATSHEET_ESAME.md) - per esami da 90 min
2. ✅ Pattern avanzati (questo file) - per esami complessi ~3.5 ore

**Per esame semplice:** Usa CHEATSHEET_ESAME.md
**Per esame complesso:** Usa CHEATSHEET_ESAME.md + PATTERN_AVANZATI.md

**Buono studio! 🚀**

