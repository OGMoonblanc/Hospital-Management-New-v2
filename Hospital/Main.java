
import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Hospital Patient Management System");
        // Additional implementation can be added here
        Patient patient = new Patient("P001", "John Doe", 34, Gender.MALE, "Regular Checkup", false);
        Doctor doctor = new Doctor("D001", "Dr. Smith", 45, Gender.FEMALE, "Cardiology", Arrays.asList("Monday 10:00 AM", "Wednesday 2:00 PM"));
        System.out.println(patient.getDetails());
        System.out.println(doctor.getDetails());
        Appointment appointment = new Appointment(patient.getId(), doctor.getId(), LocalDate.now(), "Monday 10:00 AM");
        System.out.println(appointment);
       
    }
}