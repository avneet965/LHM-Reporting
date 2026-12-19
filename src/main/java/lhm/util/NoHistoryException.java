package lhm.util;

// Alternative flow A2: the legacy system has nothing stored for the patient.
public class NoHistoryException extends RuntimeException {

    public NoHistoryException(String patientId) {
        super("No history found for patient " + patientId);
    }
}
