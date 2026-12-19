package lhm;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import lhm.app.SeedData;
import lhm.patterns.CsvFormatter;
import lhm.patterns.PdfFormatter;
import lhm.patterns.PrintFormatter;
import lhm.report.Report;
import org.junit.jupiter.api.Test;

public class BridgeTest {

    private SeedData data = new SeedData();
    private LocalDate start = LocalDate.of(2026, 1, 1);
    private LocalDate end = LocalDate.of(2026, 12, 31);

    @Test
    public void sameReport_printAndPdfGiveDifferentOutput() {
        Report r = data.surgeon.requestHistory(data.manager, "P001", 
                start, end, "ALL", "PRINT", false);
        r.setFormatter(new PrintFormatter("Test-Printer"));
        String printed = r.output();
        r.setFormatter(new PdfFormatter("test.pdf"));
        String pdf = r.output();
        assertTrue(printed.startsWith("[PRINT]"));
        assertTrue(pdf.startsWith("[PDF]"));
    }

    @Test
    public void managerChoosesFormatterFromFormatText() {
        Report pdfReport = data.surgeon.requestHistory(data.manager, "P001", start, end, "ALL", "PDF", false);
        Report csvReport = data.surgeon.requestHistory(data.manager, "P001", start, end, "ALL", "CSV", false);
        assertTrue(pdfReport.output().startsWith("[PDF]"));
        assertTrue(csvReport.output().startsWith("[CSV]"));
    }

    @Test
    public void newFormatter_worksWithoutChangingReport() {
        Report r = data.siteManager.requestCourseList(data.manager, start, end, "ALL", "PRINT");
        r.setFormatter(new CsvFormatter());
        assertTrue(r.output().startsWith("[CSV]"));
    }
}
