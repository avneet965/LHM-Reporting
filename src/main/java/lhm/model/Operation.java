package lhm.model;

import java.time.LocalDate;
import lhm.util.Constants;

public class Operation extends TreatmentItem {

    private String type; // "Surgery" or "Vaccination"

    public Operation(String itemId, LocalDate date, String category, double cost, String type) {
        super(itemId, date, category, cost);
        this.type = type;
    }

    public String getType() { return type; }

    // surgery has a 15% surcharge, a vaccination does not
    public double getCost() {
        if (type.equalsIgnoreCase("Surgery")) {
            return getBaseCost() * Constants.SURGERY_SURCHARGE;
        }
        return getBaseCost();
    }

    public String toString() {
        return super.toString() + " (" + type + ")";
    }
}
