package lhm.model;

import java.time.LocalDate;
import lhm.report.Report;
import lhm.report.ReportManager;
import lhm.util.Constants;

// A surgeon or a consultant. The speciality attribute tells them apart.
public class Practitioner extends Person {

    private String speciality;

    public Practitioner(String personId, String name, String address, String email, String speciality) {
        super(personId, name, address, email);
        this.speciality = speciality;
    }

    public String getSpeciality() { return speciality; }

    public double estimateCost(TreatmentCourse course) {
        return course.calculateTotalCost();
    }

    // Starts the use case: asks the ReportManager for a full history report.
    public Report requestHistory(ReportManager manager, String patientId, LocalDate startDate,
                                 LocalDate endDate, String category, String format, boolean withDocuments) {
        return manager.createReport(this, patientId, Constants.FULL_HISTORY,
                startDate, endDate, category, format, withDocuments);
    }
}
