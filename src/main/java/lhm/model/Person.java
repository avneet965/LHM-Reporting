package lhm.model;

import lhm.util.OclConstraintException;

// Abstract because nobody in the system is just a "person".
public abstract class Person {

    private String personId;
    private String name;
    private String address;
    private String email;

    public Person(String personId, String name, String address, String email) {
        // BR1
        if (personId == null || personId.trim().isEmpty() || name == null || name.trim().isEmpty()) {
            throw new OclConstraintException("BR1", "personId and name must not be empty");
        }
        this.personId = personId;
        this.name = name;
        this.address = address;
        this.email = email;
    }

    public String getPersonId() { return personId; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getEmail() { return email; }

    public String getDetails() {
        return personId + " | " + name + " | " + address + " | " + email;
    }
}
