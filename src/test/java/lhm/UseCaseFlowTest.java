package lhm;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import lhm.app.SeedData;
import lhm.model.Operation;
import lhm.model.Medication;
import lhm.report.Report;
import lhm.util.NoHistoryException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UseCaseFlowTest {

    private SeedData data;
    private LocalDate start = LocalDate.of(2026, 1, 1);
    private LocalDate end = LocalDate.of(2026, 12, 31);

    @BeforeEach
    public void setUp() {
        data = new SeedData();
    }

    @Test
    public void mainFlow_fullHistoryContainsPatientAndItems() {
        Report r = data.surgeon.requestHistory(data.manager, "P001", 
                start, end, "ALL", "PRINT", false);
        String text = r.generate();
        assertTrue(text.contains("Priya Sharma"));
        assertTrue(text.contains("OP01"));
        assertTrue(text.contains("MD02"));
        assertTrue(text.contains("ALLERGY WARNINGS"));
    }

    @Test
    public void categoryFilter_onlyMedicationIsListed() {
        Report r = data.surgeon.requestHistory(data.manager, "P001", 
                start, end, "Medication", "PRINT", false);
        String text = r.generate();
        assertTrue(text.contains("MD01"));
        assertFalse(text.contains("OP01"));
    }

    @Test
    public void dateFilter_itemsOutsideTheRangeAreLeftOut() {
        Report r = data.surgeon.requestHistory(data.manager, "P001", start,
                LocalDate.of(2026, 3, 31), "ALL", "PRINT", false);
        assertFalse(r.generate().contains("OP02"));
    }

    @Test
    public void noMatchingItems_reportSaysSo() {
        Report r = data.surgeon.requestHistory(data.manager, "P001", start, end, "Dental", "PRINT", false);
        assertTrue(r.generate().contains("No items match"));
    }

    @Test
    public void documentsAreAddedOnlyWhenRequested() {
        Report with = data.surgeon.requestHistory(data.manager, "P001", 
                start, end, "ALL", "PRINT", true);
        Report without = data.surgeon.requestHistory(data.manager, "P001", 
                start, end, "ALL", "PRINT", false);
        assertTrue(with.generate().contains("D002"));
        assertFalse(without.generate().contains("D002"));
    }

    @Test
    public void alternativeFlowA2_noHistoryFound() {
        assertThrows(NoHistoryException.class, () ->
                data.surgeon.requestHistory(data.manager, "P999", 
                        start, end, "ALL", "PRINT", false));
    }

    @Test
    public void documentSystemDown_reportStillCreatedWithNote() {
        data.dms.setAvailable(false);
        Report r = data.surgeon.requestHistory(data.manager, "P001", 
                start, end, "ALL", "PRINT", true);
        assertTrue(r.generate().contains("Documents could not be retrieved"));
    }

    @Test
    public void legacySystemDown_throwsException() {
        data.legacy.setAvailable(false);
        assertThrows(IllegalStateException.class, () ->
                data.surgeon.requestHistory(data.manager, "P001", start, end, "ALL", "PRINT", false));
    }

    @Test
    public void courseList_siteManagerSeesAllPatientsCourses() {
        Report r = data.siteManager.requestCourseList(data.manager, start, end, "ALL", "PRINT");
        String text = r.generate();
        assertTrue(text.contains("C001"));
        assertTrue(text.contains("C003"));
        assertTrue(text.contains("Daniel Moore"));
    }

    @Test
    public void costs_surgeryHasSurchargeAndRepeatHasFee() {
        Operation surgery = new Operation("X1", start, "Operation", 100.0, "Surgery");
        Operation vaccine = new Operation("X2", start, "Vaccination", 100.0, "Vaccination");
        Medication repeat = new Medication("X3", start, "Medication", 20.0, "5mg", true);
        assertEquals(115.0, surgery.getCost(), 0.001);
        assertEquals(100.0, vaccine.getCost(), 0.001);
        assertEquals(25.0, repeat.getCost(), 0.001);
    }

    @Test
    public void courseTotal_isSumOfItemCosts() {
        // 2000 * 1.15 + 40 + (40 + 5)
        assertEquals(2385.0, data.course1.calculateTotalCost(), 0.001);
        assertEquals(2385.0, data.surgeon.estimateCost(data.course1), 0.001);
    }
}
