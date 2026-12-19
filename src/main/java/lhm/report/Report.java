package lhm.report;

import java.time.LocalDate;
import lhm.patterns.ReportFormatter;
import lhm.util.Constants;
import lhm.util.OclConstraintException;

// Abstraction in the Bridge pattern. It does not print or save anything itself,
// it hands the text over to whichever ReportFormatter it was given.
public abstract class Report {

    private String reportId;
    private LocalDate generatedDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private String category;

    protected AllergyAnalysis allergyAnalysis;
    private ReportFormatter formatter;

    public Report(String reportId, LocalDate startDate, LocalDate endDate, String category) {
        // BR6
        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            throw new OclConstraintException("BR6", "report startDate must not be after endDate");
        }
        this.reportId = reportId;
        this.generatedDate = LocalDate.now();
        this.startDate = startDate;
        this.endDate = endDate;
        if (category == null || category.isEmpty()) {
            this.category = Constants.ALL;
        } else {
            this.category = category;
        }
    }

    public void setFormatter(ReportFormatter formatter) {
        this.formatter = formatter;
    }

    public abstract String generate();

    public String output() {
        // BR9
        if (formatter == null) {
            throw new OclConstraintException("BR9", "no formatter was set before output()");
        }
        String content = generate();
        return formatter.formatAndOutput(content);
    }

    public String getReportId() { return reportId; }
    public LocalDate getGeneratedDate() { return generatedDate; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getCategory() { return category; }
    public AllergyAnalysis getAllergyAnalysis() { return allergyAnalysis; }
}
