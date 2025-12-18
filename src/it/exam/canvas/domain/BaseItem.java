package it.exam.canvas.domain;

/**
 * CLASSE BASE GENERICA - Parti standard già implementate!
 *
 * TODO: Rinomina questa classe secondo il tuo esame (es: Booking, Animal, Bike, etc.)
 * TODO: Aggiungi gli attributi specifici del tuo esame dopo basePrice
 *
 * PARTI GIÀ IMPLEMENTATE (NON MODIFICARE):
 * - unique_id statico e id finale
 * - Implementazione Comparable e Cloneable
 * - Metodi equals, compareTo, hashCode, clone, toString base
 * - Metodo rangeKey() per le ricerche
 *
 * DA AGGIUNGERE:
 * - Attributi specifici del tuo esame
 * - Costruttori con parametri
 * - Getter e setter per i nuovi attributi
 * - Override toString() per includere i nuovi attributi
 */
public abstract class BaseItem implements Comparable<BaseItem>, Cloneable {
    // Parti standard - NON MODIFICARE
    private static int unique_id = -1;
    private final int id;

    // TODO: Aggiungi qui gli attributi comuni del tuo esame, ad esempio:
    // private String name;          // nome, title, passengerName, etc.
    // private String category;      // tipo, breed, region, etc.
    // private int year;            // anno, age, etc.
    // private double basePrice;    // prezzo, costo, etc.

    // Costruttore base - NON MODIFICARE
    protected BaseItem() {
        this.id = ++unique_id;
    }

    // TODO: Aggiungi costruttore con parametri per inizializzare tutti gli attributi (tranne id)

    // Getter per id - NON MODIFICARE
    public int getId() {
        return id;
    }

    // TODO: Aggiungi getter e setter per tutti gli attributi specifici del tuo esame

    /**
     * Metodo per ricerche range - Personalizza se necessario
     * Di default usa l'id, override per usare prezzo, età, anno, etc.
     */
    public double rangeKey() {
        return this.id;  // TODO: Cambia in basePrice, age, year se serve per il tuo esame
    }

    // Implementazioni standard - NON MODIFICARE (funzionano per tutti gli esami)
    @Override
    public int compareTo(BaseItem other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BaseItem baseItem = (BaseItem) obj;
        return id == baseItem.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public BaseItem clone() {
        try {
            return (BaseItem) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Clone not supported", e);
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id=" + id +
               // TODO: Aggiungi qui i tuoi attributi specifici, es:
               // ", name='" + name + "'" +
               // ", category='" + category + "'" +
               // ", year=" + year +
               // ", basePrice=" + basePrice +
               "}";
    }
}


