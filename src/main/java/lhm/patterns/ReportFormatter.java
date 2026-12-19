package lhm.patterns;

// Implementor in the Bridge pattern. The report only knows about this interface,
// never about print or PDF directly.
public interface ReportFormatter {

    String formatAndOutput(String content);
}
