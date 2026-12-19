package lhm.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Patient extends Person {

    private LocalDate registrationDate;
    private List<Allergy> allergies = new ArrayList<>();
    private List<TreatmentCourse> treatmentCourses = new ArrayList<>();

    public Patient(String personId, String name, String address, String email, LocalDate registrationDate) {
        super(personId, name, address, email);
        this.registrationDate = registrationDate;
    }

    public LocalDate getRegistrationDate() { return registrationDate; }

    // The patient creates its own allergies (composition), so an Allergy
    // object cannot exist without a Patient.
    public void addAllergy(String allergen, String severity) {
        allergies.add(new Allergy(allergen, severity));
    }

    public List<Allergy> getAllergies() {
        return new ArrayList<>(allergies);
    }

    public void addTreatmentCourse(TreatmentCourse course) {
        if (course != null && !treatmentCourses.contains(course)) {
            treatmentCourses.add(course);
        }
    }

    public List<TreatmentCourse> getTreatmentCourses() {
        return new ArrayList<>(treatmentCourses);
    }
}
