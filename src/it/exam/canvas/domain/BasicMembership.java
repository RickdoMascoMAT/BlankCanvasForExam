package it.exam.canvas.domain;

/**
 * TypeA: esempio di sottoclasse per il canvas.
 * Sostituisci i campi con quelli richiesti (es. nome, prezzo, età, ecc.).
 */
public class BasicMembership extends Membership {
    private String accessHours;
    private String lockerIncluded;

    public BasicMembership() {
        super();
        this.accessHours = "";
        this.lockerIncluded = "";
    }

    public BasicMembership(String accessHours, String lockerIncluded, int number1) {
        super();
        this.accessHours = accessHours;
        this.lockerIncluded = lockerIncluded;
    }

    public String getAccessHours() {
        return accessHours;
    }

    public void setAccessHours(String accessHours) {
        this.accessHours = accessHours;
    }

    public String getLockerIncluded() {
        return lockerIncluded;
    }

    public void setLockerIncluded(String lockerIncluded) {
        this.lockerIncluded = lockerIncluded;
    }

    @Override
    public String toString() {
        return super.toString() +
                " [accessHours=" + accessHours +
                ", lockerIncluded=" + lockerIncluded + "]";
    }
}

