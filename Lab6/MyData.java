
public class MyData {

    int[] data;
    int size;

    MyData(int capacity) {
        data = new int[capacity];
        size = 0;
    }

    MyData() {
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

    public void cloneTo(MyData d) {
        for (int i = 0; i < size; i++) {
            d.add(data[i]);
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

    public void bubbleSort2() { // heavier go down (to size - 1)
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
            while (left <= last && data[left] < data[pivotIndex]) { //left search for a number that is bigger than pivot
                left++;
            }
            while (right >= first && data[right] > data[pivotIndex]) { //right search for a number that is smaller than pivot
                right--;
            }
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
                if (data[j] > insertedData) {
                    data[j + 1] = data[j];
                }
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
