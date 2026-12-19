package lhm.system;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lhm.model.ClinicalDocument;

// Stand-in for the document system that holds the replicated patient documents.
public class DocumentManagementSystem implements IDocumentService {

    private Map<String, List<ClinicalDocument>> documents = new HashMap<>();
    private boolean available = true;

    public void addDocument(String patientId, ClinicalDocument doc) {
        if (!documents.containsKey(patientId)) {
            documents.put(patientId, new ArrayList<ClinicalDocument>());
        }
        documents.get(patientId).add(doc);
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public List<ClinicalDocument> getDocuments(String patientId) {
        if (!available) {
            throw new IllegalStateException("Document system is not reachable");
        }
        if (!documents.containsKey(patientId)) {
            return new ArrayList<>();
        }
        return documents.get(patientId);
    }
}
