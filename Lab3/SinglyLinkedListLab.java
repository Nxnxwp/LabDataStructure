public class SinglyLinkedListLab {
    public static void main(String[] args) {
        SinglyLinkedList sll = new SinglyLinkedList();
        sll.addToTail(1, "John", "male", 3.90, "CS");
        sll.addToTail(2, "Ann", "female", 3.96, "IT");
        sll.addToTail(3, "Saw", "male", 4.00, "CE");
        // John -> Ann -> Saw
        System.out.println(sll.head.info.name); //John
        System.out.println((sll.head.next.info.name) + " " 
                            + sll.head.next.info.gpa); //Ann
        System.out.println(sll.head.next.next.info.name); //Saw
        System.out.println(sll.tail.info.name); //Saw

        sll.addToHead(4, "Pita", "male" , 3.30, "CS");
        sll.addToHead(5, "WhoWhoWho", "male" , 2.40, "Robotics");
        // WhoWhoWho -> Pita -> John -> Ann -> Saw
        System.out.println(sll.head.info.name); //WhoWhoWho
        System.out.println(sll.head.next.next.next.info.name); //Ann
        
        Student deletedNode = sll.deleteFromHead();
        // Pita -> John -> Ann -> Saw
        System.out.println(deletedNode.name);
        System.out.println(sll.head.info.name);

        SinglyLinkedList sll2 = new SinglyLinkedList();
        sll2.addToHead(11, "Anutin", "male", 2.0, "Engineer");
        Student x = sll2.deleteFromHead(); //testing the deletion of one-node list
        System.out.println(x.name);
        x = sll2.deleteFromHead();
        // System.out.println(x.name); // error due not null.name
        x = sll.deleteFormTail();
        // Pita -> John -> Ann
        System.out.println(x.name);
        System.out.println(sll.tail.info.name);
        x = sll.searchByName("Pita");
        System.out.println(x.ID);
        int c = sll.countNumberOfStudentByMajor("CS");
        System.out.println("There are " + c + " CS students.");
         int co = sll.countNumberOfStudentByMajor("DSI");
        System.out.println("There are " + co + " DSI students.");
        int cou = sll.countNumberOfStudentByMajor("IT");
        System.out.println("There are " + cou + " IT students.");
    }
}
