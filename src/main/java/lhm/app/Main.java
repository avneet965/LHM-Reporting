package lhm.app;

import java.time.LocalDate;
import lhm.report.Report;
import lhm.util.NoHistoryException;
import lhm.util.OclConstraintException;

// Demo of the use case "Generate Patient History / Treatment Report".
public class Main {

    public static void main(String[] args) {
        SeedData data = new SeedData();
        LocalDate start = LocalDate.of(2026, 1, 1);
        LocalDate end = LocalDate.of(2026, 12, 31);

        System.out.println("\n##### Scenario 1: main flow, all items, with documents, printed #####");
        Report r1 = data.surgeon.requestHistory(data.manager, "P001", start, end, "ALL", "PRINT", true);
        r1.output();

        System.out.println("\n##### Scenario 2: medication only, exported as PDF #####");
        Report r2 = data.surgeon.requestHistory(data.manager, "P001", start, end, "Medication", "PDF", false);
        r2.output();

        System.out.println("\n##### Scenario 3: site manager asks for the course list #####");
        Report r3 = data.siteManager.requestCourseList(data.manager, start, end, "ALL", "PRINT");
        r3.output();

        System.out.println("\n##### Scenario 4: patient without allergies, CSV (new formatter) #####");
        Report r4 = data.consultant.requestHistory(data.manager, "P002", start, end, "ALL", "CSV", false);
        r4.output();

        System.out.println("\n##### Scenario 5: document system down, report still created #####");
        data.dms.setAvailable(false);
        Report r5 = data.surgeon.requestHistory(data.manager, "P001", start, end, "Operation", "PRINT", true);
        r5.output();
        data.dms.setAvailable(true);

        System.out.println("\n##### Scenario 6: alternative flow A1, start date after end date #####");
        try {
            data.surgeon.requestHistory(data.manager, "P001", end, start, "ALL", "PRINT", false);
        } catch (OclConstraintException e) {
            System.out.println("System message: " + e.getMessage());
        }

        System.out.println("\n##### Scenario 7: alternative flow A2, patient not in the legacy system #####");
        try {
            data.surgeon.requestHistory(data.manager, "P999", start, end, "ALL", "PRINT", false);
        } catch (NoHistoryException e) {
            System.out.println("System message: " + e.getMessage());
        }

        System.out.println("\n##### Scenario 8: site manager tries to ask for a patient history #####");
        try {
            data.manager.createReport(data.siteManager, "P001", "FULL_HISTORY", start, end, "ALL", "PRINT", false);
        } catch (OclConstraintException e) {
            System.out.println("System message: " + e.getMessage());
        }
    }
}
