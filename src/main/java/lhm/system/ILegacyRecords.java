package lhm.system;

import lhm.model.Patient;

// Required interface of the reporting system (the legacy system provides it).
public interface ILegacyRecords {

    Patient fetchRecords(String patientId);
}
