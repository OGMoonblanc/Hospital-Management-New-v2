
import java.util.List;

/**
 * Represents a Doctor in the hospital management system.
 * Extends the Person class to include doctor-specific attributes.
 */
public class Doctor extends Person {
    private String specialisation;
    private List<String> availableSlots;

    /**
     * Constructs a Doctor object with the specified details.
     * Calls the constructor of the Person class to initialize common attributes.
     * The specialisation and available slots are specific to the Doctor class.
     *
     * @param id             the unique identifier for the doctor
     * @param name           the name of the doctor
     * @param age            the age of the doctor
     * @param gender         the gender of the doctor
     * @param specialisation the specialisation of the doctor
     * @param availableSlots the list of available slots for the doctor
     */

    public Doctor(String id, String name, int age, Gender gender, String specialisation, List<String> availableSlots) {
        super(id, name, age, gender);
        this.specialisation = specialisation;
        this.availableSlots = availableSlots;
    }

    @Override
    /**
     * Returns the role of this person, which is "Doctor".
     *
     * @return the role of the person
     */
    public String getRole() {
        return "Doctor";
    }

    @Override
    /**
     * Returns the details of the doctor including ID, name, gender, age, specialisation, and available slots.
     *  @return a string containing the doctor's details. ID, name, age and gender are inherited from Person and are
     * called using the getters from Person class.
     */

    public String getDetails() {
        return "ID: " + getId() + ", Name: " + getName() + ", Age: " + getAge() + ", Gender: " + getGender() +
               ", Specialisation: " + specialisation + ", Available Slots: " + availableSlots;
    }

    /**
     * Returns the specialisation of the doctor.
     *
     * @return the specialisation of the doctor
     */
    public String getSpecialisation() {
        return specialisation;
    }

    /**
     * Returns the list of available slots for the doctor.
     *
     * @return the list of available slots
     */
    public List<String> getAvailableSlots() {
        return availableSlots;
    }

    /**
     * Sets the specialisation of the doctor.
     *
     * @param specialisation the new specialisation to set
     */
    public void setSpecialisation(String specialisation) {
        this.specialisation = specialisation;
    }

    /**
     * Sets the list of available slots for the doctor.
     *
     * @param availableSlots the new list of available slots to set
     */
    public void setAvailableSlots(List<String> availableSlots) {
        this.availableSlots = availableSlots;
    }
}