package it.exam.canvas.domain;

/**
 * TypeA: esempio di sottoclasse per il canvas.
 * Sostituisci i campi con quelli richiesti (es. nome, prezzo, età, ecc.).
 */
public class TypeA extends BaseItem {
    // TODO: rinomina/aggiungi campi secondo il tema dell'esame
    private String field1; // es. passengerName / name / titolo
    private String field2; // es. departureAirport / breed / autore
    private int number1;   // es. age / year / priority
    private double value1; // es. basePrice / cost / price

    public TypeA() {
        super();
        // default placeholder
        this.field1 = "";
        this.field2 = "";
        this.number1 = 0;
        this.value1 = 0.0;
    }

    public TypeA(String field1, String field2, int number1, double value1) {
        super();
        this.field1 = field1;
        this.field2 = field2;
        this.number1 = number1;
        this.value1 = value1;
    }

    // Getter/Setter - modifica secondo necessità
    public String getField1() { return field1; }
    public void setField1(String field1) { this.field1 = field1; }

    public String getField2() { return field2; }
    public void setField2(String field2) { this.field2 = field2; }

    public int getNumber1() { return number1; }
    public void setNumber1(int number1) { this.number1 = number1; }

    public double getValue1() { return value1; }
    public void setValue1(double value1) { this.value1 = value1; }

    @Override
    public double rangeKey() {
        // Usa value1 come chiave per ricerche tra due valori (e.g. prezzo)
        return this.value1;
    }

    @Override
    public String toString() {
        return super.toString() +
                " [field1=" + field1 +
                ", field2=" + field2 +
                ", number1=" + number1 +
                ", value1=" + value1 + "]";
    }
}

