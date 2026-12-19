package lhm.patterns;

// The PDF export is simulated: it only prints what a real exporter would save.
public class PdfFormatter implements ReportFormatter {

    private String filePath;

    public PdfFormatter(String filePath) {
        this.filePath = filePath;
    }

    public String formatAndOutput(String content) {
        String output = "[PDF] Saving file " + filePath + "\n" + content + "\n[PDF] File saved";
        System.out.println(output);
        return output;
    }
}


