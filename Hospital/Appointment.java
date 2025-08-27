
import java.time.LocalDate;

/**
 * Represents an Appointment in the hospital management system.
 * Contains details about the patient, doctor, date, and time of the appointment.
 */
public class Appointment {
    private final String patientID;
    private final String doctorID;
    private final LocalDate date;
    private final String time;

    //Default constructor for the appointment class
    public Appointment(String patientID, String doctorID, LocalDate date, String time) {
        this.patientID = patientID;
        this.doctorID = doctorID;
        this.date = date;
        this.time = time;
    }

    /*
     * Getters for the appointment class
     */

    /**
     * Returns the patient ID associated with this appointment.
     * @return the patient ID
     */
    public String getPatientID() {
        return patientID;
    }

    /**
     * Returns the doctor ID associated with this appointment.
     * @return the doctor ID
     */
    public String getDoctorID() {
        return doctorID;
    }

    /**
     * Returns the date of the appointment.
     * @return the date of the appointment
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Returns the time of the appointment.
     * @return the time of the appointment
     */
    public String getTime() {
        return time;
    }


    public String toCSV() {
        return patientID + "," + doctorID + "," + date + "," + time;
    }

    /**
     * Static method to create an Appointment object from a CSV string.
     * The CSV format is expected to be: patientID,doctorID,date,time
     *
     * @param csvData the CSV string containing appointment details
     * @return an Appointment object
     */
    public static Appointment fromCSV(String csvData) {
        String[] data = csvData.split(",");
        String patientID = data[0];
        String doctorID = data[1];
        LocalDate date = LocalDate.parse(data[2]);
        String time = data[3];
        return new Appointment(patientID, doctorID, date, time);
    }
    /**
     * Returns a string representation of the appointment details.
     * @return a string containing the appointment details
     */
    @Override
    public String toString() {
        return "Appointment{" +
                "patientID='" + patientID + '\'' +
                ", doctorID='" + doctorID + '\'' +
                ", date=" + date +
                ", time='" + time + '\'' +
                '}';    
    }    
}