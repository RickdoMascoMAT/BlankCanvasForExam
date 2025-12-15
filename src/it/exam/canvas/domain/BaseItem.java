package it.exam.canvas.domain;

/**
 * BaseItem: classe base generica per gli esami OOP.
 * - Genera un id univoco autoincrementale (a partire da -1 -> 0 al primo oggetto).
 * - Implementa Comparable e Cloneable (ordinamento e confronto basati sull'id).
 * - Espone un "rangeKey" per ricerche tra due valori: di default usa l'id,
 *   ma le sottoclassi possono override per usare prezzo, età, anno, ecc.
 *
 * TODO: Personalizza equals/compareTo se vuoi ordinare per altri campi.
 */
public abstract class BaseItem implements Comparable<BaseItem>, Cloneable {
    private static int UNIQUE = -1; // inizializzato a -1, incrementato in ogni costruttore

    private final int id; // assegnato internamente al costruttore

    protected BaseItem() {
        this.id = ++UNIQUE; // incrementa e assegna
    }

    public int getId() {
        return id;
    }

    /**
     * Valore chiave per ricerche "between" (inclusivo). Di default: id.
     * Override nelle sottoclassi per usare attributi come prezzo, età, anno, ecc.
     */
    public double rangeKey() {
        return this.id;
    }

    @Override
    public int compareTo(BaseItem other) {
        // Ordinamento crescente per id (default). TODO: personalizza se serve
        return Integer.compare(this.id, other.id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BaseItem that = (BaseItem) obj;
        return this.id == that.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public BaseItem clone() {
        try {
            return (BaseItem) super.clone(); // shallow copy: sufficiente per canvas
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Clone not supported", e);
        }
    }

    @Override
    public String toString() {
        // TODO: Le sottoclassi dovrebbero estendere questa rappresentazione con i propri campi
        return getClass().getSimpleName() + "{id=" + id + "}";
    }
}

