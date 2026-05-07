
public class Hospital {

    public static void main(String[] args) {
        Doctor d1 = new Doctor(101, "Tony", 30, "Male");
        d1.addSpecialty("Cardiology");
        d1.addSpecialty("Heart Attack");
        System.out.println(d1.toString());

        Surgery s1 = new Surgery("stomach", 300, 200);
        s1.addTool("Knife");
        s1.addTool("hammer");

        Patient p1 = new Patient("A", 1001, "Jimmy", 20, "Male");
        Patient p2 = new Patient("O", 1002, "Sarah", 22, "Female");
        d1.charge = 10000;
        Operation op1 = new Operation(d1, p1, s1);
        System.out.println(p1.getUnpaid());
        Operation op2 = new Operation(d1, p1, s1);
        System.out.println(p1.getUnpaid());
        p1.pay(10000);
        Operation op3 = new Operation(d1, p1, s1);
        System.out.println(p1.getUnpaid());
    }
}
