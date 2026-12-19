package lhm.app;

import java.time.LocalDate;
import lhm.model.ClinicalDocument;
import lhm.model.Medication;
import lhm.model.Operation;
import lhm.model.Patient;
import lhm.model.Practitioner;
import lhm.model.SiteManager;
import lhm.model.TreatmentCourse;
import lhm.report.ReportManager;
import lhm.system.DocumentManagementSystem;
import lhm.system.LegacySystemGateway;

// Builds the test data used by Main and by the unit tests.
public class SeedData {

    public LegacySystemGateway legacy = new LegacySystemGateway();
    public DocumentManagementSystem dms = new DocumentManagementSystem();
    public ReportManager manager = new ReportManager(legacy, dms);

    public Practitioner surgeon;
    public Practitioner consultant;
    public SiteManager siteManager;
    public Patient priya;
    public Patient daniel;
    public TreatmentCourse course1;
    public TreatmentCourse course2;
    public TreatmentCourse course3;

    public SeedData() {
        surgeon = new Practitioner("PR01", "Dr Sarah Khan", "12 Harley Street", "s.khan@lhm.example", "Surgeon");
        consultant = new Practitioner("PR02", "Dr Tom Reid", "4 Wimpole Street", "t.reid@lhm.example", "Consultant");
        siteManager = new SiteManager("SM01", "Emma Clark", "LHM Head Office", "e.clark@lhm.example", "London");

        // Patient 1 has two allergies and two treatment courses
        priya = new Patient("P001", "Priya Sharma", "8 Oak Road", "priya@mail.example", 
                LocalDate.of(2025, 1, 15));
        priya.addAllergy("Penicillin", "Severe");
        priya.addAllergy("Latex", "Moderate");

        course1 = new TreatmentCourse("C001", LocalDate.of(2026, 2, 1), 
                LocalDate.of(2026, 3, 1), 2500.0,
                "Completed", priya, surgeon,
                new Operation("OP01", LocalDate.of(2026, 2, 10), "Operation", 2000.0, "Surgery"));
        course1.addItem(new Medication("MD01", LocalDate.of(2026, 2, 12), "Medication", 40.0, 
                "500mg", false));
        course1.addItem(new Medication("MD02", LocalDate.of(2026, 2, 26), "Medication", 40.0, 
                "500mg", true));
        course1.addDocument(new ClinicalDocument("D001", "Surgery consent form", LocalDate.of(2026, 2, 9)));

        course2 = new TreatmentCourse("C002", LocalDate.of(2026, 5, 5), null, 300.0,
                "Ongoing", priya, consultant,
                new Operation("OP02", LocalDate.of(2026, 5, 6), "Vaccination", 60.0, "Vaccination"));

        // Patient 2 has no allergies
        daniel = new Patient("P002", "Daniel Moore", "27 Mill Lane", "daniel@mail.example", LocalDate.of(2025, 6, 3));
        course3 = new TreatmentCourse("C003", LocalDate.of(2026, 4, 2), LocalDate.of(2026, 4, 20), 150.0,
                "Completed", daniel, consultant,
                new Medication("MD03", LocalDate.of(2026, 4, 3), "Medication", 25.0, "10mg", false));

        legacy.addPatient(priya);
        legacy.addPatient(daniel);
        manager.registerCourse(course1);
        manager.registerCourse(course2);
        manager.registerCourse(course3);

        dms.addDocument("P001", new ClinicalDocument("D001", "Surgery consent form", LocalDate.of(2026, 2, 9)));
        dms.addDocument("P001", new ClinicalDocument("D002", "Discharge letter", LocalDate.of(2026, 3, 1)));
    }
}
