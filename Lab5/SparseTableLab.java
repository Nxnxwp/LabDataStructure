
public class SparseTableLab {

    public static void main(String[] args) {
        SparseTableLinkedList sp1
                = new SparseTableLinkedList(8000, 300);
        sp1.addRegister(501, 90, 5);
        RegisterNode temp = sp1.students[501];
        System.out.println(temp.courseID);
        sp1.addRegister(501, 45, 0);
        temp = sp1.students[501];
        System.out.println(temp.courseID);
        System.out.println(temp.nextClass.courseID);
        sp1.addRegister(600, 45, 1);
        sp1.addRegister(100, 45, 2);
        temp = sp1.classes[45];
        System.out.print(temp.studentID + " ");
        System.out.print(temp.nextStudent.studentID + " ");
        System.out.println(temp.nextStudent.nextStudent.studentID);
        sp1.addRegister(300, 45, 3);
        sp1.addRegister(2000, 45, 1);
        sp1.printAllStudent(45);
        sp1.addRegister(501, 35, 6);
        temp = sp1.classes[45];
        System.out.println(temp.grade);
        sp1.addRegister(501, 200, 0);
        sp1.addRegister(501, 201, 1);
        sp1.addRegister(501, 202, 0);
        sp1.addRegister(501, 203, 0);
        sp1.addRegister(501, 204, 0);
        System.out.println(sp1.calculateGPA(501));
    }
}
