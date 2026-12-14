public class Billing {

    int billId;
    int patientId;
    double consultationFee;
    double medicineCharges;
    double treatmentCharges;
    double totalAmount;

    // Constructor
    public Billing(int billId, int patientId,
                   double consultationFee,
                   double medicineCharges,
                   double treatmentCharges) {

        this.billId = billId;
        this.patientId = patientId;
        this.consultationFee = consultationFee;
        this.medicineCharges = medicineCharges;
        this.treatmentCharges = treatmentCharges;

        calculateTotal();
    }

    // Calculate Total Bill
    public void calculateTotal() {

        totalAmount = consultationFee
                    + medicineCharges
                    + treatmentCharges;
    }

    // Display Bill Details
    public void displayBill() {

        System.out.println("\n================================");
        System.out.println("         HOSPITAL BILL");
        System.out.println("================================");

        System.out.println("Bill ID            : " + billId);
        System.out.println("Patient ID         : " + patientId);

        System.out.println("--------------------------------");

        System.out.println("Consultation Fee   : Rs. " + consultationFee);
        System.out.println("Medicine Charges   : Rs. " + medicineCharges);
        System.out.println("Treatment Charges  : Rs. " + treatmentCharges);

        System.out.println("--------------------------------");

        System.out.println("Total Amount       : Rs. " + totalAmount);

        System.out.println("================================");
    }
}