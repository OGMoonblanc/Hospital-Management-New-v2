

/**
 * Represents a Patient in the hospital management system.
 * Extends the Person class to include patient-specific attributes.
 */
public class Patient extends Person {
    private String reasonForVisit;
    private boolean checkInStatus;

/**
 * Constructs a Patient object with the specified details.
 * Calls the constructor of the Person class to initialize common attributes.
 * The reason for visit and check-in status are specific to the Patient class.
 * @param id             the unique identifier for the patient
 * @param name           the name of the patient
 * @param age            the age of the patient
 * @param gender         the gender of the patient
 * @param reasonForVisit the reason for the patient's visit
 * @param checkInStatus  the check-in status of the patient
 */
    public Patient(String id, String name, int age, Gender gender, String reasonForVisit, boolean checkInStatus) {
        super(id, name, age, gender);
        this.reasonForVisit = reasonForVisit;
        this.checkInStatus = checkInStatus;
    }

    @Override
    /**
     * Returns the role of this person, which is "Patient".
     *
     * @return the role of the person
     */
    public String getRole() {
        return "Patient";
    }

    @Override
    /**
     * Returns the details of the patient including ID, name, age, gender, reason for visit, and check-in status.
     * Overrides the getDetails method from the Person class.
     *  @return a string containing the patient's details. ID, name, age, gender, reason for visit, and check-in status.
     */
    public String getDetails() {
        return "ID: " + getId() + ", Name: " + getName() + ", Age: " + getAge() + ", Gender: " + getGender() +
               ", Reason for visit: " + reasonForVisit + ", Check-In Status: " + checkInStatus;
    }

    /**
     * Returns the reason for the patient's visit.
     * This may be an illness, check-up, or any other reason for visiting the hospital.
     * @return the reason for visit
     */
    public String getReasonForVisit() {
        return reasonForVisit;
    }

    /**
     * Sets the reason for the patient's visit.
     * This method allows updating the reason for the patient's visit in case of changes.
     * @param reasonForVisit the new reason for visit to set
     */
    public void setReasonForVisit(String reasonForVisit) {
        this.reasonForVisit = reasonForVisit;
    }

    /**
     * Returns the reason for the patient's visit.
     * If the checkInStatus is false, it means that the patient is not currently checked in to the hospital. 
     * In other words, the patient has either not arrived yet, 
     * has already checked out, or is not present in the hospital at this time
     * @return the reason for visit
     */
    public boolean isCheckInStatus() {
        return checkInStatus;
    }

    /**
     * Sets the check-in status of the patient.
     * This method allows updating the check-in status, 
     * which can be useful for tracking whether the patient is currently in the hospital.
     * @param checkInStatus the new check-in status to set
     */
    public void setCheckInStatus(boolean checkInStatus) {
        this.checkInStatus = checkInStatus;
    }
}