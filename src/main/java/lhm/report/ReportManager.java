package lhm.report;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lhm.model.ClinicalDocument;
import lhm.model.Patient;
import lhm.model.Person;
import lhm.model.Practitioner;
import lhm.model.SiteManager;
import lhm.model.TreatmentCourse;
import lhm.patterns.CsvFormatter;
import lhm.patterns.PdfFormatter;
import lhm.patterns.PrintFormatter;
import lhm.patterns.ReportFormatter;
import lhm.system.IDocumentService;
import lhm.system.ILegacyRecords;
import lhm.util.Constants;
import lhm.util.NoHistoryException;
import lhm.util.OclConstraintException;

// Control class. It is also the Client of the Bridge pattern because it picks the formatter.
public class ReportManager {

    private ILegacyRecords legacy;
    private IDocumentService documentService;
    private List<TreatmentCourse> courses = new ArrayList<>();
    private int reportCounter = 0;

    public ReportManager(ILegacyRecords legacy, IDocumentService documentService) {
        this.legacy = legacy;
        this.documentService = documentService;
    }

    public void registerCourse(TreatmentCourse course) {
        courses.add(course);
    }

    public Report createReport(Person requester, String patientId, String type, LocalDate startDate,
                               LocalDate endDate, String category, String format, boolean withDocuments) {

        // BR7: only a practitioner or a site manager may ask for a report
        if (!(requester instanceof Practitioner) && !(requester instanceof SiteManager)) {
            throw new OclConstraintException("BR7", "only a Practitioner or a SiteManager can create reports");
        }

        // BR6, checked here first so the system can state that the range is invalid (alternative flow A1)
        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            throw new OclConstraintException("BR6", "invalid date range: " + startDate + " is after " + endDate);
        }

        reportCounter++;
        String reportId = String.format("REP-%03d", reportCounter);
        Report report;

        if (type.equals(Constants.FULL_HISTORY)) {
            // BR8
            if (!(requester instanceof Practitioner)) {
                throw new OclConstraintException("BR8", "a full history report must be requested by a Practitioner");
            }
            Patient patient = legacy.fetchRecords(patientId);
            if (patient == null) {
                throw new NoHistoryException(patientId); // alternative flow A2
            }
            FullHistoryReport full = new FullHistoryReport(reportId, startDate, endDate, category,
                    patient, (Practitioner) requester);

            if (withDocuments) {
                try {
                    List<ClinicalDocument> docs = documentService.getDocuments(patientId);
                    full.setDocuments(docs);
                } catch (IllegalStateException e) {
                    // the report is still produced, only without the documents
                    full.setNote("Documents could not be retrieved (" + e.getMessage() + ")");
                }
            }
            report = full;

        } else if (type.equals(Constants.COURSE_LIST)) {
            // BR8
            if (!(requester instanceof SiteManager)) {
                throw new OclConstraintException("BR8", "a course list must be requested by a SiteManager");
            }
            report = new TreatmentCourseListReport(reportId, startDate, endDate, category,
                    (SiteManager) requester, courses);
        } else {
            throw new IllegalArgumentException("Unknown report type: " + type);
        }

        report.setFormatter(chooseFormatter(format, reportId));
        return report;
    }

    private ReportFormatter chooseFormatter(String format, String reportId) {
        if (format.equalsIgnoreCase("PDF")) {
            return new PdfFormatter("exports/" + reportId + ".pdf");
        }
        if (format.equalsIgnoreCase("CSV")) {
            return new CsvFormatter();
        }
        return new PrintFormatter("Ward-Printer-01");
    }
}
