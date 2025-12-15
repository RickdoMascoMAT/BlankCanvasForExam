package it.exam.canvas.domain;

/**
 * TypeB: seconda sottoclasse per il canvas.
 * Sostituisci/espandi i campi con quelli del tuo esercizio (es. baggageIncluded, region, ecc.).
 */
public class TypeB extends BaseItem {
    // TODO: rinomina/aggiungi campi specifici
    private boolean flag;   // es. baggageIncluded / vaccinated / visaRequired
    private String label;   // es. region / size / passportNumber
    private double extra;   // es. borderTax / materialCost / cableCost

    public TypeB() {
        super();
        this.flag = false;
        this.label = "";
        this.extra = 0.0;
    }

    public TypeB(boolean flag, String label, double extra) {
        super();
        this.flag = flag;
        this.label = label;
        this.extra = extra;
    }

    public boolean isFlag() { return flag; }
    public void setFlag(boolean flag) { this.flag = flag; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public double getExtra() { return extra; }
    public void setExtra(double extra) { this.extra = extra; }

    @Override
    public String toString() {
        return super.toString() +
                " [flag=" + flag +
                ", label=" + label +
                ", extra=" + extra + "]";
    }
}

