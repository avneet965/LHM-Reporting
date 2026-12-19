package lhm.report;

import java.util.ArrayList;
import java.util.List;
import lhm.model.Allergy;
import lhm.model.Patient;

public class AllergyAnalysis {

    private List<String> warnings = new ArrayList<>();

    // makes one warning for every allergy the patient has
    public List<String> analyse(Patient patient) {
        warnings.clear();
        for (Allergy a : patient.getAllergies()) {
            warnings.add("Patient is allergic to " + a.getAllergen() + " (" + a.getSeverity()
                    + "). Check before prescribing.");
        }
        return warnings;
    }

    public List<String> getWarnings() {
        return warnings;
    }
}
