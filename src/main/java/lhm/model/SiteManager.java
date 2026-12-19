package lhm.model;

import java.time.LocalDate;
import lhm.report.Report;
import lhm.report.ReportManager;
import lhm.util.Constants;

public class SiteManager extends Person {

    private String site;

    public SiteManager(String personId, String name, String address, String email, String site) {
        super(personId, name, address, email);
        this.site = site;
    }

    public String getSite() { return site; }

    public Report requestCourseList(ReportManager manager, LocalDate startDate, LocalDate endDate,
                                    String category, String format) {
        return manager.createReport(this, null, Constants.COURSE_LIST,
                startDate, endDate, category, format, false);
    }
}
