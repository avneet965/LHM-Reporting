package lhm.patterns;

// Added only to show that a new format needs one new class and no change to Report.
public class CsvFormatter implements ReportFormatter {

    public String formatAndOutput(String content) {
        String output = "[CSV] " + content.replace("\n", "\n[CSV] ");
        System.out.println(output);
        return output;
    }
}
