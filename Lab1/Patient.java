
public class Patient extends Person {

    String bloodType;
    double unpaid;

    public Patient(String bloodType, int id, String name, int age, String gender) {
        super(id, name, age, gender);
        this.bloodType = bloodType;
        unpaid = 0;
    }

    public String getBloodType() {
        return bloodType;
    }

    public double getUnpaid() {
        return unpaid;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public void pay(double payment) {
        unpaid -= payment;
    }

    public void charged(double expense) {
        unpaid += expense;
    }

    public String toString() {
        String s = super.toString() + ". ";
        return s + bloodType + ", " + unpaid;
    }
}
