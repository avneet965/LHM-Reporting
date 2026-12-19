package lhm;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import lhm.app.SeedData;
import lhm.model.Medication;
import lhm.model.Operation;
import lhm.model.Patient;
import lhm.model.TreatmentCourse;
import lhm.model.TreatmentItem;
import lhm.report.FullHistoryReport;
import lhm.report.Report;
import lhm.util.OclConstraintException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// One test (or two) for every business rule BR1 to BR10.
public class OclRulesTest {

    private SeedData data;
    private LocalDate start = LocalDate.of(2026, 1, 1);
    private LocalDate end = LocalDate.of(2026, 12, 31);

    @BeforeEach
    public void setUp() {
        data = new SeedData();
    }

    private String ruleOf(Runnable action) {
        try {
            action.run();
        } catch (OclConstraintException e) {
            return e.getRuleId();
        }
        return "none";
    }

    @Test
    public void br1_personNeedsIdAndName() {
        assertEquals("BR1", ruleOf(() -> new Patient("", "Sam", "a", "b", start)));
        assertEquals("BR1", ruleOf(() -> new Patient("P5", null, "a", "b", start)));
        assertEquals("none", ruleOf(() -> new Patient("P5", "Sam", "a", "b", start)));
    }

    @Test
    public void br2_costCannotBeNegative() {
        assertEquals("BR2", ruleOf(() -> new Medication("M9", start, "Medication", -1.0, "5mg", false)));
        assertEquals("none", ruleOf(() -> new Medication("M9", start, "Medication", 0.0, "5mg", false)));
    }

    @Test
    public void br3_courseStartMustNotBeAfterEnd() {
        TreatmentItem item = new Medication("M9", start, "Medication", 10.0, "5mg", false);
        assertEquals("BR3", ruleOf(() -> new TreatmentCourse("C9", end, start, 10.0, "Ongoing",
                data.daniel, data.surgeon, item)));
    }

    @Test
    public void br4_courseNeedsAtLeastOneItem() {
        assertEquals("BR4", ruleOf(() -> new TreatmentCourse("C9", start, end, 10.0, "Ongoing",
                data.daniel, data.surgeon, null)));
        assertEquals("BR4", ruleOf(() -> data.course1.addItem(null)));
        assertTrue(data.course1.getItems().size() >= 1);
    }

    @Test
    public void br5_analysisExistsOnlyWhenPatientHasAllergies() {
        Report withAllergies = data.surgeon.requestHistory(data.manager, "P001", start, end, "ALL", "PRINT", false);
        Report noAllergies = data.consultant.requestHistory(data.manager, "P002", start, end, "ALL", "PRINT", false);
        assertNotNull(withAllergies.getAllergyAnalysis());
        assertEquals(2, withAllergies.getAllergyAnalysis().getWarnings().size());
        assertNull(noAllergies.getAllergyAnalysis());
    }

    @Test
    public void br6_reportStartMustNotBeAfterEnd() {
        assertEquals("BR6", ruleOf(() -> new FullHistoryReport("R1", end, 
                start, "ALL", data.priya, data.surgeon)));
        assertEquals("BR6", ruleOf(() ->
                data.surgeon.requestHistory(data.manager, "P001", end, 
                start, "ALL", "PRINT", false)));
    }

    @Test
    public void br7_onlyPractitionerOrSiteManagerCanCreateReports() {
        assertEquals("BR7", ruleOf(() ->
                data.manager.createReport(data.priya, "P001", "FULL_HISTORY", 
                        start, end, "ALL", "PRINT", false)));
        assertEquals("BR7", ruleOf(() ->
                data.manager.createReport(null, "P001", "FULL_HISTORY", 
                        start, end, "ALL", "PRINT", false)));
    }

    @Test
    public void br8_reportTypeMustMatchTheRole() {
        assertEquals("BR8", ruleOf(() ->
                data.manager.createReport(data.siteManager, "P001", "FULL_HISTORY", start, end, "ALL", "PRINT", false)));
        assertEquals("BR8", ruleOf(() ->
                data.manager.createReport(data.surgeon, null, "COURSE_LIST", start, end, "ALL", "PRINT", false)));
    }

    @Test
    public void br9_formatterMustBeSetBeforeOutput() {
        FullHistoryReport r = new FullHistoryReport("R1", start, end, "ALL", data.priya, data.surgeon);
        assertEquals("BR9", ruleOf(() -> r.output()));
        Report fromManager = data.surgeon.requestHistory(data.manager, "P001", start, end, "ALL", "PRINT", false);
        assertEquals("none", ruleOf(() -> fromManager.output()));
    }

    @Test
    public void br10_reportItemsMatchCategoryAndInterval() {
        LocalDate from = LocalDate.of(2026, 2, 11);
        LocalDate to = LocalDate.of(2026, 3, 1);
        List<TreatmentItem> items = data.course1.getItemsByCategory("Medication", from, to);
        assertEquals(2, items.size());
        for (TreatmentItem item : items) {
            assertEquals("Medication", item.getCategory());
            assertFalse(item.getDate().isBefore(from));
            assertFalse(item.getDate().isAfter(to));
        }
    }
}
