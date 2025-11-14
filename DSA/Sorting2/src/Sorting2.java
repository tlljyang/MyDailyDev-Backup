import java.util.*;

public class Sorting2 { /*Comparison of 2 sorting algorithms*/
    public static void insertionSort(int[] A) {
        for (int i = 1; i < A.length; i++) {
            int key = A[i];
            int j = i - 1;
            while (j >= 0 && A[j] > key) {// A[j] < key for descending order
                A[j + 1] = A[j];// shift the value to the right
                j--;// decrement the index
            }
            A[j + 1] = key;
        }
    }

    public static void mergeSort(int[] A) {
        mergeSort(A, 0, A.length - 1);// recursive call
    }

    private static void mergeSort(int[] A, int left, int right) {
        if (left < right) {// base case
            int center = (left + right) / 2;
            mergeSort(A, left, center);
            mergeSort(A, center + 1, right);
            merge(A, left, center, right);
        }
    }

    private static void merge(int[] A, int left, int center, int right) {
        int[] temp = new int[right - left + 1];
        int i = left;
        int j = center + 1;
        int k = 0;
        while (i <= center) {// left half
            temp[k++] = A[i++];// copy left half to temp
        }
        while (j <= right) {// right half
            temp[k++] = A[j++];// copy right half to temp
        }
        for (i = left; i <= right; i++) {// merge temp back to A
            A[i] = temp[i - left];// copy temp back to A
        }
    }

    public static void main(String[] args) {
        /*YOUR CODE HERE, to test the time effectivity of the both sorting methods above*/
        int length = 100000;
        Random random = new Random();
        int[] A1 = new int[length];
        for (int i = 0; i < A1.length; i++)
            A1[i] = random.nextInt(1000);
        int[] A2 = A1.clone();
        long start = System.currentTimeMillis();
        insertionSort(A1);// ascending order
        long end = System.currentTimeMillis();
        System.out.println((end - start));
        start = System.currentTimeMillis();
        mergeSort(A2);// descending order
        end = System.currentTimeMillis();
        System.out.println((end - start));
    }
}