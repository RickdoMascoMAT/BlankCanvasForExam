package it.exam.canvas.domain;

/**
 * SECONDA SOTTOCLASSE - Template facile da usare
 *
 * TODO: Rinomina questa classe secondo il tuo esame (es: InternationalBooking, Cat, Fumetto, EBike, etc.)
 * TODO: Estende BaseItem
 *
 * ESEMPI DI ATTRIBUTI SPECIFICI DA AGGIUNGERE:
 *
 * Per Sistema Prenotazioni Voli:
 * - String passportNumber
 * - double borderTax
 * - boolean visaRequired
 *
 * Per Centro Adozioni:
 * - boolean indoor (vive in casa)
 * - boolean longHair (pelo lungo)
 *
 * Per Biblioteca:
 * - String tipologia (es: Fantascienza, Marvel, Manga)
 *
 * Per Concessionario:
 * - String additionalFeatures
 * - boolean certified
 */
public class TypeB extends BaseItem {
    // TODO: Dichiara qui gli attributi specifici, esempi:
    // private String passportNumber;    // per voli internazionali
    // private double borderTax;         // per voli internazionali
    // private boolean visaRequired;     // per voli internazionali

    // private boolean indoor;           // per gatti
    // private boolean longHair;         // per gatti

    // private String tipologia;         // per fumetti

    // TODO: Implementa costruttore base che chiama super()
    public TypeB() {
        super();
        // TODO: Inizializza attributi specifici con valori di default
    }

    // TODO: Implementa costruttore con parametri
    // public TypeB(parametri base classe, parametri specifici) {
    //     super(parametri base classe);
    //     this.attributoSpecifico1 = attributoSpecifico1;
    //     this.attributoSpecifico2 = attributoSpecifico2;
    // }

    // TODO: Implementa getter e setter per gli attributi specifici
    // public String getPassportNumber() { return passportNumber; }
    // public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }
    // public double getBorderTax() { return borderTax; }
    // public void setBorderTax(double borderTax) { this.borderTax = borderTax; }
    // public boolean isVisaRequired() { return visaRequired; }
    // public void setVisaRequired(boolean visaRequired) { this.visaRequired = visaRequired; }

    // TODO: Override toString() per includere i nuovi campi
    // @Override
    // public String toString() {
    //     return super.toString().replace("}", "") +
    //            ", passportNumber='" + passportNumber + "'" +
    //            ", borderTax=" + borderTax +
    //            ", visaRequired=" + visaRequired +
    //            "}";
    // }

    // TODO: Override rangeKey() se necessario per ricerche specifiche
    // @Override
    // public double rangeKey() {
    //     return super.rangeKey(); // o return attributoSpecificoPerRicerca;
    // }
}

