import java.util.*;

public class Sorting3 { /*Comparison of 3 sorting algorithms*/
    public static void insertionSort(int[] A) {
        insertionSort(A, 0, A.length - 1);
    }

    private static void insertionSort(int[] A, int left, int right) {
        // This insertionSort is called by quickSort when the sub-array size is small
        for(int p=left + 1; p<=right; p++) {
            int key = A[p];
            int i = p-1;
            while(i>=0 && A[i]>key) {
                A[i+1] = A[i];
                i--;
            }
            A[i+1] = key;
        }
    }

    public static void mergeSort(int[] A) {
        mergeSort(A, 0, A.length-1);
    }

    private static void mergeSort(int[] A, int left, int right) {
        if(left >= right)
            return;
        int center = (left + right) / 2;
        mergeSort(A, left, center);
        mergeSort(A, center + 1, right);
        merge(A, left, center, right);
    }

    private static void merge(int[] A, int left, int center, int right) {
        int i1 = left, i2 = center + 1, i = 0;
        int[] B = new int[right - left + 1];
        while(i1<=center && i2 <= right)
            if(A[i1] < A[i2])
                B[i++] = A[i1++];
            else
                B[i++] = A[i2++];
        while(i1<=center)
            B[i++] = A[i1++];
        while(i2<=right)
            B[i++] = A[i2++];
        for(i=0; i<B.length; i++)
            A[left + i] = B[i];
    }

    public static void quickSort(int[] A) {
        quickSort(A, 0, A.length-1);
    }

    private static void quickSort(int[] A, int l, int r) {
        // Use insertion sort for small arrays
        if (r - l <= 10) {
            insertionSort(A, l, r);
            return;
        }

        // Partition the array and get pivot position
        int pivotIndex = partition(A, l, r);

        // Recursively sort left and right partitions
        quickSort(A, l, pivotIndex - 1);
        quickSort(A, pivotIndex + 1, r);
    }

    private static int partition(int[] A, int l, int r) {
        // Use median-of-three for pivot selection
        median3(A, l, r);

        // Set pivot and indices
        int p = A[r - 1];
        int i = l + 1;
        int j = r - 2;

        while (true) {
            // Move right until element >= pivot is found
            while (A[i] < p) {
                i++;
            }
            // Move j left until element <= pivot is found
            while (A[j] > p) {
                j--;
            }

            if (i < j) {
                // Swap elements at i and j
                swap(A, i, j);
                i++;
                j--;
            } else {
                break;
            }
        }

        // Place pivot in correct position
        swap(A, i, r - 1);
        return i;
    }

    private static void median3(int[] A, int l, int r) {
        int c = (l + r) / 2;

        // Order left, center, and right elements
        if (A[l] > A[c]) {
            swap(A, l, c);
        }
        if (A[l] > A[r]) {
            swap(A, l, r);
        }
        if (A[c] > A[r]) {
            swap(A, c, r);
        }

        // Place median at right-1 position
        swap(A, c, r - 1);
    }

    private static void swap(int[] A, int i, int j) {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }
    public static void main(String[] args) {
        // Test the time efficiency of the three sorting methods
        int size = 100000;
        int[] A1 = new int[size];
        Random r = new Random();
        // Generate random array
        for (int i = 0; i < size; i++) {
            A1[i] = r.nextInt(1000); // Range [0, 999]
        }
        // Create identical arrays
        int[] A2 = Arrays.copyOf(A1, A1.length);
        int[] A3 = Arrays.copyOf(A1, A1.length);
        // Test insertion sort
        long startTime = System.currentTimeMillis();
        insertionSort(A1);
        long endTime = System.currentTimeMillis();
        System.out.println("Insertion: " + (endTime - startTime));
        // Test merge sort
        startTime = System.currentTimeMillis();
        mergeSort(A2);
        endTime = System.currentTimeMillis();
        System.out.println("Merge: " + (endTime - startTime));
        // Test quick sort
        startTime = System.currentTimeMillis();
        quickSort(A3);
        endTime = System.currentTimeMillis();
        System.out.println("Quick: " + (endTime - startTime));
    }

}