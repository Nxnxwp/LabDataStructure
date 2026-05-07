
public class Operation {

    Doctor doctor;
    Patient patient;
    Surgery surgery;
    double totalCharge;

    public Operation(Doctor doctor, Patient patient, Surgery surgery) {
        this.doctor = doctor;
        this.patient = patient;
        this.surgery = surgery;
        computeTotalCharge();
    }

    public double computeTotalCharge() {
        totalCharge = doctor.charge + surgery.charge;
        // Discount 0 - 10 : 50%, 11 - 20: 25%, 60 - inf: 25%
        if (patient.getAge() <= 10 && patient.getAge() >= 0) {
            totalCharge *= 0.50;
        } else if (patient.getAge() <= 20 && patient.getAge() >= 11) {
            totalCharge *= 0.75;
        } else if (patient.getAge() > 60) {
            totalCharge *= 0.75;
        }
        patient.charged(totalCharge);
        return totalCharge;
    }
}
