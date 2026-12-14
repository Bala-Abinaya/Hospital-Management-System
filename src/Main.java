import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Patient> patients = new ArrayList<>();
        ArrayList<Doctor> doctors = new ArrayList<>();
        ArrayList<Appointment> appointments = new ArrayList<>();
        ArrayList<Billing> bills = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("       HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Register Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Add Doctor");
            System.out.println("5. View All Doctors");
            System.out.println("6. Search Doctor");
            System.out.println("7. Book Appointment");
            System.out.println("8. View Appointments");
            System.out.println("9. Generate Bill");
            System.out.println("10. View All Bills");
            System.out.println("11. Exit");

            System.out.println("======================================");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                // PATIENT REGISTRATION
                case 1:

                    System.out.println("\n--- Patient Registration ---");

                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();

                    boolean patientExists = false;

                    for (Patient p : patients) {
                        if (p.patientId == id) {
                            patientExists = true;
                            break;
                        }
                    }

                    if (patientExists || id <= 0) {
                        System.out.println("Invalid or Existing Patient ID!");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    if (age <= 0 || age > 120 ||
                        !phone.matches("\\d{10}")) {

                        System.out.println("Invalid Age or Phone Number!");
                        break;
                    }

                    patients.add(new Patient(
                        id, name, age, gender, phone
                    ));

                    System.out.println("Patient Registered Successfully!");

                    break;

                // VIEW PATIENTS
                case 2:

                    System.out.println("\n--- Patient Records ---");

                    if (patients.isEmpty()) {
                        System.out.println("No Patient Records Found!");
                    } else {
                        for (Patient p : patients) {
                            p.displayPatient();
                        }
                    }

                    break;

                // SEARCH PATIENT
                case 3:

                    System.out.print("Enter Patient ID: ");
                    int searchId = sc.nextInt();

                    boolean foundPatient = false;

                    for (Patient p : patients) {

                        if (p.patientId == searchId) {
                            p.displayPatient();
                            foundPatient = true;
                            break;
                        }
                    }

                    if (!foundPatient) {
                        System.out.println("Patient Not Found!");
                    }

                    break;

                // ADD DOCTOR
                case 4:

                    System.out.println("\n--- Doctor Registration ---");

                    System.out.print("Enter Doctor ID: ");
                    int doctorId = sc.nextInt();

                    boolean doctorExists = false;

                    for (Doctor d : doctors) {
                        if (d.doctorId == doctorId) {
                            doctorExists = true;
                            break;
                        }
                    }

                    if (doctorExists || doctorId <= 0) {
                        System.out.println("Invalid or Existing Doctor ID!");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String doctorName = sc.nextLine();

                    System.out.print("Enter Specialization: ");
                    String specialization = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String doctorPhone = sc.nextLine();

                    if (!doctorPhone.matches("\\d{10}")) {
                        System.out.println("Invalid Phone Number!");
                        break;
                    }

                    doctors.add(new Doctor(
                        doctorId, doctorName,
                        specialization, doctorPhone
                    ));

                    System.out.println("Doctor Added Successfully!");

                    break;

                // VIEW DOCTORS
                case 5:

                    System.out.println("\n--- Doctor Records ---");

                    if (doctors.isEmpty()) {
                        System.out.println("No Doctor Records Found!");
                    } else {
                        for (Doctor d : doctors) {
                            d.displayDoctor();
                        }
                    }

                    break;

                // SEARCH DOCTOR
                case 6:

                    System.out.print("Enter Doctor ID: ");
                    int searchDoctorId = sc.nextInt();

                    boolean foundDoctor = false;

                    for (Doctor d : doctors) {

                        if (d.doctorId == searchDoctorId) {
                            d.displayDoctor();
                            foundDoctor = true;
                            break;
                        }
                    }

                    if (!foundDoctor) {
                        System.out.println("Doctor Not Found!");
                    }

                    break;

                // BOOK APPOINTMENT
                case 7:

                    System.out.println("\n--- Appointment Booking ---");

                    System.out.print("Enter Appointment ID: ");
                    int appointmentId = sc.nextInt();

                    boolean appointmentExists = false;

                    for (Appointment a : appointments) {
                        if (a.appointmentId == appointmentId) {
                            appointmentExists = true;
                            break;
                        }
                    }

                    if (appointmentExists || appointmentId <= 0) {
                        System.out.println("Invalid or Existing Appointment ID!");
                        break;
                    }

                    System.out.print("Enter Patient ID: ");
                    int appointmentPatientId = sc.nextInt();

                    boolean patientFound = false;

                    for (Patient p : patients) {
                        if (p.patientId == appointmentPatientId) {
                            patientFound = true;
                            break;
                        }
                    }

                    if (!patientFound) {
                        System.out.println("Patient Not Registered!");
                        break;
                    }

                    System.out.print("Enter Doctor ID: ");
                    int appointmentDoctorId = sc.nextInt();

                    boolean doctorFound = false;

                    for (Doctor d : doctors) {
                        if (d.doctorId == appointmentDoctorId) {
                            doctorFound = true;
                            break;
                        }
                    }

                    if (!doctorFound) {
                        System.out.println("Doctor Not Found!");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Appointment Date (DD-MM-YYYY): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Appointment Time: ");
                    String time = sc.nextLine();

                    appointments.add(new Appointment(
                        appointmentId,
                        appointmentPatientId,
                        appointmentDoctorId,
                        date,
                        time
                    ));

                    System.out.println("Appointment Booked Successfully!");

                    break;

                // VIEW APPOINTMENTS
                case 8:

                    System.out.println("\n--- Appointment Records ---");

                    if (appointments.isEmpty()) {
                        System.out.println("No Appointments Found!");
                    } else {
                        for (Appointment a : appointments) {
                            a.displayAppointment();
                        }
                    }

                    break;

                // GENERATE BILL
                case 9:

                    System.out.println("\n--- Billing Management ---");

                    System.out.print("Enter Bill ID: ");
                    int billId = sc.nextInt();

                    boolean billExists = false;

                    for (Billing b : bills) {
                        if (b.billId == billId) {
                            billExists = true;
                            break;
                        }
                    }

                    if (billExists || billId <= 0) {
                        System.out.println("Invalid or Existing Bill ID!");
                        break;
                    }

                    System.out.print("Enter Patient ID: ");
                    int billPatientId = sc.nextInt();

                    boolean billPatientFound = false;

                    for (Patient p : patients) {
                        if (p.patientId == billPatientId) {
                            billPatientFound = true;
                            break;
                        }
                    }

                    if (!billPatientFound) {
                        System.out.println("Patient Not Registered!");
                        break;
                    }

                    System.out.print("Enter Consultation Fee: ");
                    double consultationFee = sc.nextDouble();

                    System.out.print("Enter Medicine Charges: ");
                    double medicineCharges = sc.nextDouble();

                    System.out.print("Enter Treatment Charges: ");
                    double treatmentCharges = sc.nextDouble();

                    if (consultationFee < 0 ||
                        medicineCharges < 0 ||
                        treatmentCharges < 0) {

                        System.out.println("Charges cannot be negative!");
                        break;
                    }

                    Billing bill = new Billing(
                        billId,
                        billPatientId,
                        consultationFee,
                        medicineCharges,
                        treatmentCharges
                    );

                    bills.add(bill);

                    System.out.println("\nBill Generated Successfully!");

                    bill.displayBill();

                    break;

                // VIEW BILLS
                case 10:

                    System.out.println("\n--- Billing Records ---");

                    if (bills.isEmpty()) {
                        System.out.println("No Billing Records Found!");
                    } else {
                        for (Billing b : bills) {
                            b.displayBill();
                        }
                    }

                    break;

                // EXIT
                case 11:

                    System.out.println("\nThank You!");
                    System.out.println("Hospital Management System Closed.");

                    break;

                default:

                    System.out.println("Invalid Choice! Please Try Again.");

            }

        } while (choice != 11);

        sc.close();
    }
}
\