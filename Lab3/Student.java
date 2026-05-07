
public class Student {

    int ID;    String name;
    String gender;    double gpa;
    String major;

    public Student(int ID, String name, String gender, double gpa, String major) {
        this.ID = ID;
        this.name = name;
        this.gender = gender;
        this.gpa = gpa;
        this.major = major;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0 && gpa <= 4.0) {
            this.gpa = gpa;
        }

    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

}
