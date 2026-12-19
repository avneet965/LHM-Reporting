package lhm.system;

import java.util.HashMap;
import java.util.Map;
import lhm.model.Patient;

// Stand-in for the old LHM records system. It keeps the patients in a map.
public class LegacySystemGateway implements ILegacyRecords {

    private Map<String, Patient> store = new HashMap<>();
    private boolean available = true;

    public void addPatient(Patient patient) {
        store.put(patient.getPersonId(), patient);
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // returns null when the patient is not in the legacy system
    public Patient fetchRecords(String patientId) {
        if (!available) {
            throw new IllegalStateException("Legacy system is not reachable");
        }
        return store.get(patientId);
    }
}
