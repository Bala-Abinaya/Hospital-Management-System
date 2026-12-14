public class Appointment {

    int appointmentId;
    int patientId;
    int doctorId;
    String appointmentDate;
    String appointmentTime;

    // Constructor
    public Appointment(int appointmentId, int patientId,
                       int doctorId, String appointmentDate,
                       String appointmentTime) {

        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    // Display Appointment Details
    public void displayAppointment() {

        System.out.println("\n--------------------------------");
        System.out.println("      APPOINTMENT DETAILS");
        System.out.println("--------------------------------");

        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Patient ID     : " + patientId);
        System.out.println("Doctor ID      : " + doctorId);
        System.out.println("Date           : " + appointmentDate);
        System.out.println("Time           : " + appointmentTime);

        System.out.println("--------------------------------");
    }
}