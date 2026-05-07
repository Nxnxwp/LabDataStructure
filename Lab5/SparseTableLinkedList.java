
public class SparseTableLinkedList {

    RegisterNode[] students;
    RegisterNode[] classes;

    public SparseTableLinkedList(int amountofStudents, int amountofClasses) {
        students = new RegisterNode[amountofStudents];
        classes = new RegisterNode[amountofClasses];
    }

    public RegisterNode addRegister(int newStudentID, int newClassID) {
        if (!isRegister(newStudentID, newClassID)) {
            RegisterNode newRegis = new RegisterNode(newStudentID, newClassID);
            RegisterNode temp;
            //work among classes of the new student
            if (students[newStudentID] == null) { //first registration of this student
                students[newStudentID] = newRegis;
            } else if (newClassID < students[newStudentID].courseID) {
                // addToHead among classes of this student
                newRegis.nextClass = students[newStudentID];
                students[newStudentID] = newRegis;
            } else {
                for (temp = students[newStudentID];
                        temp.nextClass != null
                        && temp.nextClass.courseID < newClassID;
                        temp = temp.nextClass) {
                }
                newRegis.nextClass = temp.nextClass;
                temp.nextClass = newRegis;
            }

            //work among students of this class;
            if (classes[newClassID] == null) {
                // first registration of this class
                classes[newClassID] = newRegis;
            } else if (newStudentID < classes[newClassID].studentID) {
                // addToHead among students of this class
                newRegis.nextStudent = classes[newClassID];
                classes[newClassID] = newRegis;
            } else {
                for (temp = classes[newClassID];
                        temp.nextStudent != null
                        && temp.nextStudent.studentID < newStudentID;
                        temp = temp.nextStudent) {
                }
                newRegis.nextStudent = temp.nextStudent;
                temp.nextStudent = newRegis;
            }
            return newRegis;
        }
        return null;
    }

    public RegisterNode addRegister (int newStudentID, int newClassID, int newGrade) {
        RegisterNode n = addRegister(newStudentID, newClassID);
        n.setGrade(newGrade);
        return n;
    }

    public double calculateGPA(int studentID){
        double[] gradePoint = { 4.0, 3.6, 3.3, //A, A-, B+
                                3.0, 2.6, 2.3, //B, B-, C+
                                2.0, 1.6, 1.0, //C, C-, D
                                0.0 };         // F
        double sumAllPoints = 0; int amountofClasses = 0;
        for( RegisterNode temp = students[studentID]; 
            temp != null; 
            temp = temp.nextClass) {
                sumAllPoints += gradePoint[temp.grade];
                amountofClasses++;
        }
        double gpa = sumAllPoints / amountofClasses;
        return gpa;
    }

    public void printAllStudent(int classID) {
        RegisterNode temp;
        for (temp = classes[classID];
                temp != null;
                temp = temp.nextStudent) {
            System.out.print(temp.studentID + " ");
        }
        System.out.println();
    }

    public boolean isRegister(int studentID, int classID) {
        RegisterNode temp;
        if (students[studentID] == null) {
            return false;
        } else {
            for (temp = students[studentID]; // head of this student
                    temp != null && temp.courseID < classID;
                    temp = temp.nextClass) {
            }
            if (temp == null || temp.courseID > classID) {
                return false;
            } else {
                return true; // temp.courseID == classID
            }
        }
    }

}
