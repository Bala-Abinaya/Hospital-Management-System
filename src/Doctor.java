public class Doctor {

    int doctorId;
    String name;
    String specialization;
    String phone;

    // Constructor
    public Doctor(int doctorId, String name,
                  String specialization, String phone) {

        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.phone = phone;
    }

    // Display Doctor Details
    public void displayDoctor() {

        System.out.println("\n--------------------------------");
        System.out.println("         DOCTOR DETAILS");
        System.out.println("--------------------------------");

        System.out.println("Doctor ID       : " + doctorId);
        System.out.println("Doctor Name     : " + name);
        System.out.println("Specialization  : " + specialization);
        System.out.println("Phone Number    : " + phone);

        System.out.println("--------------------------------");
    }
}