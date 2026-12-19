package lhm.model;

public class Allergy {

    private String allergen;
    private String severity;

    public Allergy(String allergen, String severity) {
        this.allergen = allergen;
        this.severity = severity;
    }

    public String getAllergen() { return allergen; }
    public String getSeverity() { return severity; }

    public String toString() {
        return allergen + " (" + severity + ")";
    }
}
