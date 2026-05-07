
public class SortingLab {

    public static void main(String[] args) {
        MyData d1 = new MyData(60);
        d1.add(60);
        d1.add(400);
        d1.add(93);
        d1.add(200);
        d1.add(20);
        d1.add(40);
        d1.add(32);
        d1.add(211);
        d1.add(33);
        d1.add(500);
        d1.add(903);
        d1.add(2);
        d1.add(66);
        d1.add(70);
        d1.add(333);
        d1.add(111);
        d1.printAll();

        MyData d2 = new MyData(60);
        d1.cloneTo(d2);
        d2.selectionSort();
        System.out.print("d2 Selection Sort: ");
        d2.printAll();

        MyData d3 = new MyData(60);
        d1.cloneTo(d3);
        d3.printAll();
        System.out.print("Insertion Sort on d3: ");
        d3.insertionSort();
        d3.printAll();

        MyData d4 = new MyData(60);
        d1.cloneTo(d4);
        d4.printAll();
        System.out.print("Bubble Sort find min on d4: ");
        d4.bubbleSort();
        d4.printAll();

        MyData d5 = new MyData(60);
        d1.cloneTo(d5);
        d5.printAll();
        System.out.print("Bubble Sort find max on d5: ");
        d5.bubbleSort2();
        d5.printAll();

        MyData d6 = new MyData(60);
        d1.cloneTo(d6);
        d6.printAll();
        System.out.print("Quick Sort on d6: ");
        d6.quickSort(0, d6.size - 1);
        d6.printAll();
    }
}
