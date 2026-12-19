package lhm.model;

import java.time.LocalDate;
import lhm.util.OclConstraintException;

// Abstract: every item (operation, medication) works out its cost in its own way.
public abstract class TreatmentItem {

    private String itemId;
    private LocalDate date;
    private String category;
    private double cost;

    public TreatmentItem(String itemId, LocalDate date, String category, double cost) {
        // BR2
        if (cost < 0) {
            throw new OclConstraintException("BR2", "cost cannot be negative (got " + cost + ")");
        }
        this.itemId = itemId;
        this.date = date;
        this.category = category;
        this.cost = cost;
    }

    public String getItemId() { return itemId; }
    public LocalDate getDate() { return date; }
    public String getCategory() { return category; }
    protected double getBaseCost() { return cost; }

    public abstract double getCost();

    public String toString() {
        return date + " " + itemId + " [" + category + "] GBP " + String.format("%.2f", getCost());
    }
}
