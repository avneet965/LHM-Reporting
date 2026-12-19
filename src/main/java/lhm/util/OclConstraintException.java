package lhm.util;

// Thrown whenever one of the OCL business rules (BR1 to BR10) is broken.
public class OclConstraintException extends RuntimeException {

    private String ruleId;

    public OclConstraintException(String ruleId, String message) {
        super(ruleId + " violated: " + message);
        this.ruleId = ruleId;
    }

    public String getRuleId() {
        return ruleId;
    }
}
