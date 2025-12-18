package it.exam.canvas.domain;

/**
 * PRIMA SOTTOCLASSE - Template facile da usare
 *
 * TODO: Rinomina questa classe secondo il tuo esame (es: DomesticBooking, Dog, Libro, MuscolarBike, etc.)
 * TODO: Estende BaseItem
 *
 * ESEMPI DI ATTRIBUTI SPECIFICI DA AGGIUNGERE:
 *
 * Per Sistema Prenotazioni Voli:
 * - boolean baggageIncluded
 * - String region (es: North, Center, South)
 *
 * Per Centro Adozioni:
 * - boolean trained (addestrato)
 * - String size (es: small, medium, large)
 *
 * Per Biblioteca:
 * - String ISBN
 * - int DOI
 *
 * Per Concessionario:
 * - String VIN
 * - String marca, modello
 * - int chilometraggio
 */
public class TypeA extends BaseItem {
    // TODO: Dichiara qui gli attributi specifici, esempi:
    // private boolean baggageIncluded;  // per voli domestici
    // private String region;            // per voli domestici

    // private boolean trained;          // per cani
    // private String size;              // per cani

    // private String ISBN;              // per libri
    // private int DOI;                  // per libri

    // TODO: Implementa costruttore base che chiama super()
    public TypeA() {
        super();
        // TODO: Inizializza attributi specifici con valori di default
    }

    // TODO: Implementa costruttore con parametri
    // public TypeA(parametri base classe, parametri specifici) {
    //     super(parametri base classe);
    //     this.attributoSpecifico1 = attributoSpecifico1;
    //     this.attributoSpecifico2 = attributoSpecifico2;
    // }

    // TODO: Implementa getter e setter per gli attributi specifici
    // public boolean isBaggageIncluded() { return baggageIncluded; }
    // public void setBaggageIncluded(boolean baggageIncluded) { this.baggageIncluded = baggageIncluded; }
    // public String getRegion() { return region; }
    // public void setRegion(String region) { this.region = region; }

    // TODO: Override toString() per includere i nuovi campi
    // @Override
    // public String toString() {
    //     return super.toString().replace("}", "") +
    //            ", baggageIncluded=" + baggageIncluded +
    //            ", region='" + region + "'" +
    //            "}";
    // }

    // TODO: Override rangeKey() se necessario per ricerche specifiche
    // @Override
    // public double rangeKey() {
    //     return super.rangeKey(); // o return attributoSpecificoPerRicerca;
    // }
}

