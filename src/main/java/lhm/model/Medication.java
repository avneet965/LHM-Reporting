package lhm.model;

import java.time.LocalDate;
import lhm.util.Constants;

public class Medication extends TreatmentItem {

    private String dose;
    private boolean isRepeat;

    public Medication(String itemId, LocalDate date, String category, double cost, String dose, boolean isRepeat) {
        super(itemId, date, category, cost);
        this.dose = dose;
        this.isRepeat = isRepeat;
    }

    public String getDose() { return dose; }
    public boolean isRepeat() { return isRepeat; }

    // a repeat prescription adds a dispensing fee
    public double getCost() {
        if (isRepeat) {
            return getBaseCost() + Constants.REPEAT_FEE;
        }
        return getBaseCost();
    }

    public String toString() {
        return super.toString() + " dose " + dose + (isRepeat ? ", repeat" : "");
    }
}
