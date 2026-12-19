package lhm.system;

import java.util.List;
import lhm.model.ClinicalDocument;

public interface IDocumentService {

    List<ClinicalDocument> getDocuments(String patientId);
}
