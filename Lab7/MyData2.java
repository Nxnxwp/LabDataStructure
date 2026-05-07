

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */


public class MyData2 {

    int[] data;
    int size;

    MyData2(int capacity) {
        data = new int[capacity];
        size = 0;
    }

    MyData2() {
        this(100);
    }

    int add(int newValue) {
        data[size] = newValue;
        size++;
        return size;
    }

    void printAll() {
        String s = "";
        for (int i = 0; i < size; i++) {
            s += data[i] + " ";
        }
        System.out.println(s);
    }

    public void swap(int indexI, int indexJ) {
        int temp = data[indexI];
        data[indexI] = data[indexJ];
        data[indexJ] = temp;
    }

    public void cloneTo(MyData2 d) {
        for (int i = 0; i < size; i++) {
            d.add(data[i]);
        }
    }

    public void radixSort() {
        int radix = 10;
        int digits = 5;
        ourQueue[] q = new ourQueue[10]; //new array (of queues)
        for(int i = 0; i < radix; i++) {
            q[i] = new ourQueue(30); //initiate each queue
        }
        int factor = 1;
        for(int pass = 1; pass <= digits; factor *= radix, pass++) {
            //send data to proper q
            for(int datai = 0; datai < size; datai++) {
                q[(data[datai] / factor) % radix].enqueue(data[datai]);
            }
            //dequeue from q[0] to q[9]. put then back to data
            int datai = 0;
            for(int i = 0; i < radix; i++) {
                while(!q[i].isEmpty()) {
                    data[datai++] = q[i].dequeue();
                }
            }
        }
    }

    public void mergeSort(int first, int last) {
        if (first < last) {
            int mid = (first + last) / 2;
            mergeSort(first, mid);
            mergeSort(mid + 1, last);
            merge(first, last);
        }
    }

    public void merge(int first, int last) { //merge and sort
        int[] result = new int[last - first + 1];
        int mid = (first + last) / 2;
        int iResult = 0;
        int left = first;
        int right = mid + 1;
        while (left <= mid && right <= last) {
            if (data[left] < data[right]) {
                result[iResult] = data[left];
                iResult++; left++;
            } else {
                result[iResult] = data[right];
                iResult++; right++;
            }
        }
        while (left <= mid) {
            result[iResult] = data[left];
            iResult++; left++;
        }
        while (right <= last) {
            result[iResult] = data[right];
            iResult++; right++;
        }
        for(iResult = 0; iResult < last-first + 1; iResult++) {
            data[first + iResult] = result[iResult];
        }
    }

    public void bubbleSort() { //lighter go up (to 0)
        for (int i = 0; i < size - 1; i++) {
            for (int j = size - 1; j > i; j--) {
                if (data[j] < data[j - 1]) {
                    swap(j, j - 1);
                }
            }
        }
    }

    public void bubbleSort2() { // heavier go down (to size-1)
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - 1; j++) {
                if (data[j] > data[j + 1]) {
                    swap(j, j + 1);
                }
            }
        }
    }

    public void quickSort(int first, int last) {
        if (first >= last) { //anchor is when there is only one item.
            return;
        }
        int pivotIndex = first;
        int left = first + 1;
        int right = last;
        while (left <= right) {
            while (left <= last && data[left] < data[pivotIndex]) {
                left++;
            }
            //left search for a number that is bigger than pivot
            while (right >= first && data[right] > data[pivotIndex]) {
                right--;
            }
            //right search for a number that is smaller than pivot
            if (left < right) {
                swap(left, right);
                left++;
                right--;
            }
        }
        swap(pivotIndex, right);
        quickSort(first, right - 1);
        quickSort(right + 1, last);
    }

    public void insertionSort() {
        for (int i = 1; i < size; i++) {
            int insertedData = data[i];
            int j;
            for (j = i - 1; j >= 0 && data[j] > insertedData; j--) {
                data[j + 1] = data[j];
            }
            data[j + 1] = insertedData;
        }
    }

    public void selectionSort() {
        for (int i = 0; i < size - 1; i++) {
            int smallestIndex = i;
            for (int j = i + 1; j < size; j++) { //search for ith smallest
                if (data[j] < data[smallestIndex]) {
                    smallestIndex = j;
                }
            }
            swap(i, smallestIndex);
        }
    }

}
