package lhm.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lhm.util.Constants;
import lhm.util.OclConstraintException;

public class TreatmentCourse {

    private String courseId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double estimatedCost;
    private double finalCost;
    private String status;
    private Patient patient;
    private Practitioner contactPractitioner;
    private List<TreatmentItem> items = new ArrayList<>();
    private List<ClinicalDocument> documents = new ArrayList<>();

    // The constructor needs a first item because a course must always have at least one (BR4).
    public TreatmentCourse(String courseId, LocalDate startDate, LocalDate endDate, double estimatedCost,
                           String status, Patient patient, Practitioner contactPractitioner,
                           TreatmentItem firstItem) {
        // BR3
        if (endDate != null && startDate.isAfter(endDate)) {
            throw new OclConstraintException("BR3", "course start date is after its end date");
        }
        // BR4
        if (firstItem == null) {
            throw new OclConstraintException("BR4", "a course needs at least one treatment item");
        }
        this.courseId = courseId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.estimatedCost = estimatedCost;
        this.status = status;
        this.patient = patient;
        this.contactPractitioner = contactPractitioner;
        items.add(firstItem);
        finalCost = calculateTotalCost();
        if (patient != null) {
            patient.addTreatmentCourse(this);
        }
    }

    public void addItem(TreatmentItem item) {
        if (item == null) {
            throw new OclConstraintException("BR4", "cannot add a null treatment item");
        }
        items.add(item);
        finalCost = calculateTotalCost();
    }

    public void addDocument(ClinicalDocument doc) {
        if (doc != null) {
            documents.add(doc);
        }
    }

    // BR10 (post-condition): every item returned matches the category and lies inside the date interval.
    public List<TreatmentItem> getItemsByCategory(String category, LocalDate from, LocalDate to) {
        List<TreatmentItem> result = new ArrayList<>();
        for (TreatmentItem item : items) {
            boolean categoryOk = category.equalsIgnoreCase(Constants.ALL)
                    || item.getCategory().equalsIgnoreCase(category);
            boolean dateOk = !item.getDate().isBefore(from) && !item.getDate().isAfter(to);
            if (categoryOk && dateOk) {
                result.add(item);
            }
        }
        return result;
    }

    public double calculateTotalCost() {
        double total = 0;
        for (TreatmentItem item : items) {
            total = total + item.getCost();
        }
        return total;
    }

    public String getCourseId() { return courseId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public double getEstimatedCost() { return estimatedCost; }
    public double getFinalCost() { return finalCost; }
    public String getStatus() { return status; }
    public Patient getPatient() { return patient; }
    public Practitioner getContactPractitioner() { return contactPractitioner; }
    public List<TreatmentItem> getItems() { return new ArrayList<>(items); }
    public List<ClinicalDocument> getDocuments() { return new ArrayList<>(documents); }
}
