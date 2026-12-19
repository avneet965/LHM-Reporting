package lhm.patterns;

public class PrintFormatter implements ReportFormatter {

    private String printerName;

    public PrintFormatter(String printerName) {
        this.printerName = printerName;
    }

    public String formatAndOutput(String content) {
        String output = "[PRINT] Sending to printer " + printerName + "\n" + content + "\n[PRINT] Job finished";
        System.out.println(output);
        return output;
    }
}
