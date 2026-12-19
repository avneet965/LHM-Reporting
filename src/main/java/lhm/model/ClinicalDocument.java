package lhm.model;

import java.time.LocalDate;

public class ClinicalDocument {

    private String documentId;
    private String title;
    private LocalDate uploadDate;

    public ClinicalDocument(String documentId, String title, LocalDate uploadDate) {
        this.documentId = documentId;
        this.title = title;
        this.uploadDate = uploadDate;
    }

    public String getDocumentId() { return documentId; }
    public String getTitle() { return title; }
    public LocalDate getUploadDate() { return uploadDate; }

    public String toString() {
        return documentId + " - " + title + " (uploaded " + uploadDate + ")";
    }
}
