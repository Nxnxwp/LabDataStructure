/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Student
 */
public class SortingLab {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        MyData2 d1 = new MyData2(60);
        d1.add(60); d1.add(400); d1.add(9301); d1.add(200);
        d1.add(20); d1.add(40); d1.add(3266); d1.add(211);
        d1.add(33); d1.add(50068); d1.add(903); d1.add(2);
        d1.add(66); d1.add(70); d1.add(333); d1.add(111);
        d1.add(22222); d1.add(71234); d1.add(54321);
        d1.printAll();

        MyData2 d2 = new MyData2(60);
        d1.cloneTo(d2);
        d2.selectionSort();
        System.out.print("d2 Selection Sort: ");
        d2.printAll();

        MyData2 d3 = new MyData2(60);
        d1.cloneTo(d3);
        d3.printAll();
        System.out.print("Insertion Sort on d3:");
        d3.insertionSort();
        d3.printAll();

        MyData2 d4 = new MyData2(60);
        d1.cloneTo(d4);
        d4.printAll();
        System.out.print("Bubble Sort find min on d4:");
        d4.bubbleSort();
        d4.printAll();

        MyData2 d5 = new MyData2(60);
        d1.cloneTo(d5);
        d5.printAll();
        System.out.print("Bubble Sort find max on d5:");
        d5.bubbleSort2();
        d5.printAll();

        MyData2 d6 = new MyData2(60);
        d1.cloneTo(d6);
        d6.printAll();
        System.out.print("Quicksort on d6:");
        d6.quickSort(0, d6.size - 1);
        d6.printAll();

        MyData2 d7 = new MyData2(60);
        d1.cloneTo(d7);
        d7.printAll();
        System.out.print("Mergesort on d7:");
        d7.mergeSort(0, d7.size - 1);
        d7.printAll();

        MyData2 d8 = new MyData2(60);
        d1.cloneTo(d8);
        d8.printAll();
        System.out.print("Radixsort on d8:");
        d8.radixSort();
        d8.printAll();
        System.out.println("------------ Mr. Nontouch Parinyaprach. 68130500817 ------------");
    }

}
