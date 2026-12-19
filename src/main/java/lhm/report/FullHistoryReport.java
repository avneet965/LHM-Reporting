package lhm.report;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lhm.model.ClinicalDocument;
import lhm.model.Patient;
import lhm.model.Practitioner;
import lhm.model.TreatmentCourse;
import lhm.model.TreatmentItem;

public class FullHistoryReport extends Report {

    private Patient patient;
    private Practitioner requestedBy;
    private List<ClinicalDocument> documents = new ArrayList<>();
    private String note = "";

    public FullHistoryReport(String reportId, LocalDate startDate, LocalDate endDate, String category,
                             Patient patient, Practitioner requestedBy) {
        super(reportId, startDate, endDate, category);
        this.patient = patient;
        this.requestedBy = requestedBy;

        // BR5: the analysis only exists when the patient has allergies
        if (!patient.getAllergies().isEmpty()) {
            allergyAnalysis = new AllergyAnalysis();
            allergyAnalysis.analyse(patient);
        }
    }

    public void setDocuments(List<ClinicalDocument> documents) {
        this.documents = new ArrayList<>(documents);
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== LHM FULL PATIENT HISTORY REPORT ===\n");
        sb.append("Report ").append(getReportId()).append(", generated ").append(getGeneratedDate()).append("\n");
        sb.append("Requested by ").append(requestedBy.getName()).append(" (").append(requestedBy.getSpeciality()).append(")\n");
        sb.append("Category ").append(getCategory()).append(", from ").append(getStartDate())
                .append(" to ").append(getEndDate()).append("\n");
        sb.append("Patient: ").append(patient.getDetails()).append("\n");

        if (allergyAnalysis != null) {
            sb.append("\nALLERGY WARNINGS\n");
            for (String w : allergyAnalysis.getWarnings()) {
                sb.append("  ! ").append(w).append("\n");
            }
        }

        sb.append("\nTREATMENT HISTORY\n");
        int count = 0;
        for (TreatmentCourse course : patient.getTreatmentCourses()) {
            List<TreatmentItem> items = course.getItemsByCategory(getCategory(), getStartDate(), getEndDate());
            if (!items.isEmpty()) {
                sb.append("  Course ").append(course.getCourseId()).append(" (").append(course.getStatus()).append(")\n");
                for (TreatmentItem item : items) {
                    sb.append("    - ").append(item).append("\n");
                    count++;
                }
            }
        }
        if (count == 0) {
            sb.append("  No items match this category and date range\n");
        }

        if (!documents.isEmpty()) {
            sb.append("\nDOCUMENTS\n");
            for (ClinicalDocument d : documents) {
                sb.append("  - ").append(d).append("\n");
            }
        }
        if (!note.isEmpty()) {
            sb.append("\nNOTE: ").append(note).append("\n");
        }
        sb.append("=== END OF REPORT ===");
        return sb.toString();
    }
}
