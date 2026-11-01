public class SearchAndSort {
    static void main() {
        int[] numbers = {4,5,2,3,1};
        insertionSort(numbers);
        printArray(numbers);
    }

    static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }

    static void selectionSort(int[] array) {
        // Loop throughout the array, start from 0 index element
        for (int i = 0; i < array.length; i++) {
            int min = array[i]; // Remember the minimum element
            int minIndex = i; // Remember the index

            // Loop throughout unsorted elements
            for (int j = i + 1; j < array.length; j++) {
                // If other minimum element found on the unsorted elements
                if (min > array[j]) {
                    // Remember their index
                    min = array[j];
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                // Swap with the current minimum element
                array[minIndex] = array[i];
                array[i] = min;
            }
        }
    }

    static void insertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    static int linearSearch(int[] array, int key) {
        for (int i = 0; i < array.length; i++) {
            if (key == array[i]) {
                return i;
            }
        }
        return -1;
    }

    static int binarySearch(int[] array, int key) {
        int left = 0;
        int right = array.length - 1;

        while (right >= left) {
            int mid = (left + right) / 2;
            if (key < array[mid]) {
                right = mid - 1;
            } else if (key == array[mid]) {
                return mid;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }
}
