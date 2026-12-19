LHM Reporting System - Applied Software Engineering, Assignment 2
Use case: Generate Patient History / Treatment Report

Folders
  src/main/java/lhm/app       Main (console demo) and SeedData (test data)
  src/main/java/lhm/model     Person, Patient, Practitioner, SiteManager, Allergy,
                              TreatmentCourse, TreatmentItem, Operation, Medication, ClinicalDocument
  src/main/java/lhm/report    Report, FullHistoryReport, TreatmentCourseListReport,
                              ReportManager, AllergyAnalysis
  src/main/java/lhm/patterns  Bridge pattern: ReportFormatter, PrintFormatter, PdfFormatter, CsvFormatter
  src/main/java/lhm/system    Stand-ins for the legacy system and the document system
  src/main/java/lhm/util      OclConstraintException, NoHistoryException, Constants
  src/test/java/lhm           OclRulesTest, UseCaseFlowTest, BridgeTest (JUnit 5)

Run (JDK 17 or newer)
  Maven:   mvn test            (tests)
           mvn compile exec:java -Dexec.mainClass=lhm.app.Main     (demo, needs the exec plugin)
  NetBeans / IntelliJ: open the folder as a Maven project, run lhm.app.Main
  Command line without Maven (JUnit jars needed for the tests):
           javac -d out/main $(find src/main -name "*.java")
           java -cp out/main lhm.app.Main

Notes
  The legacy system, the document system and the PDF export are simulated.
  Rules BR1 to BR10 are explained in the report (Task 2).
