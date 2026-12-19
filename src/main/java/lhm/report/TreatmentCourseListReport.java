package lhm.report;

import java.time.LocalDate;
import java.util.List;
import lhm.model.SiteManager;
import lhm.model.TreatmentCourse;

public class TreatmentCourseListReport extends Report {

    private SiteManager requestedBy;
    private List<TreatmentCourse> courses;

    public TreatmentCourseListReport(String reportId, LocalDate startDate, LocalDate endDate, String category,
                                     SiteManager requestedBy, List<TreatmentCourse> courses) {
        super(reportId, startDate, endDate, category);
        this.requestedBy = requestedBy;
        this.courses = courses;
    }

    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== LHM TREATMENT COURSE LIST ===\n");
        sb.append("Report ").append(getReportId()).append(", site ").append(requestedBy.getSite())
                .append(", requested by ").append(requestedBy.getName()).append("\n");
        sb.append("From ").append(getStartDate()).append(" to ").append(getEndDate()).append("\n\n");

        double total = 0;
        for (TreatmentCourse c : courses) {
            boolean inRange = !c.getStartDate().isBefore(getStartDate()) && !c.getStartDate().isAfter(getEndDate());
            if (inRange) {
                sb.append(String.format("  %s | %s | %s | %d items | GBP %.2f%n", c.getCourseId(),
                        c.getPatient().getName(), c.getStatus(), c.getItems().size(), c.getFinalCost()));
                total = total + c.getFinalCost();
            }
        }
        sb.append(String.format("%nTotal value: GBP %.2f%n", total));
        sb.append("=== END OF REPORT ===");
        return sb.toString();
    }
}
