
public class SinglyLinkedList {

    Node head, tail;

    public SinglyLinkedList() {
        head = tail = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void addToTail(int id, String name, String gender,
            double gpa, String major) {

        Student st = new Student(id, name, gender, gpa, major);
        if (isEmpty()) {
            head = tail = new Node(st, null);
        } else {
            tail.next = new Node(st, null);
            tail = tail.next;
        }
    }

    public void addToHead(int i, String n, String g,
            double gpa, String m) {
        Student st = new Student(i, n, g, gpa, m);
        head = new Node(st, head);
        if (tail == null) { //list is empty.
            tail = head;
        }
    }

    public Student deleteFromHead() {
        Student st = null;
        if (isEmpty()) { //No node
            return st;
        } else if (head == tail) { //there is one node.
            st = head.info;
            head = tail = null;
        } else { //many nodes
            st = head.info;
            head = head.next;
        }
        return st;
    }

    public Student deleteFormTail() {
        Student st = null;
        if (isEmpty()) { // no node
            return st;
        } else if (head == tail) { // one node
            st = head.info;
            head = tail = null;
        } else { // many nodes
            Node temp;
            st = tail.info;
            for (temp = head; temp.next != tail; temp = temp.next);
            // temp search for the node before tail;
            temp.next = null;
            tail = temp;
        }
        return st;
    }

    public Student searchByName(String studentName) {
        Student st = null;
        if (isEmpty()) {
            System.out.println("List is empty.");
            return st;
        } else {
            Node temp;
            for (temp = head; temp != null; temp = temp.next) {
                if ((temp.info.name).compareToIgnoreCase(studentName) == 0) {
                    st = temp.info;
                    break;
                }
            }
        }
        return st;
    }
    
    public int countNumberOfStudentByMajor(String searchMajor) {
        int count = 0;
        if(isEmpty()){
            System.out.println(".....");
            return count;
        } else {
            Node temp;
            for(temp = head; temp != null; temp = temp.next){
                if((temp.info.major).compareToIgnoreCase(searchMajor) == 0){
                    count++;
                }
            }
        }
        return count;
    }
    // update
}
