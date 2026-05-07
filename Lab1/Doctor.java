
import java.util.Vector;

public class Doctor extends Person {

    Vector<String> specialty;
    double charge;

    public Doctor(int id, String name, int age, String gender) {
        super(id, name, age, gender);
        specialty = new Vector<>(10);
    }

    public int addSpecialty(String newSpecialty) {
        specialty.addElement(newSpecialty);
        return specialty.size();
    }

    @Override
    public String toString() {
        String s = super.toString() + ". ";
        s += "Doctor specialty: ";
        for (String string : specialty) {
            s += string + ", ";
        }
        return s;
    }

}
