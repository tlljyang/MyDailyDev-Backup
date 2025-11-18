import java.util.*;

public class MaxHeap {
    int[] A;
    int size;// size of heap

    public MaxHeap(int[] A) {
        this.A = A;
        this.size = 0;// initially heap is empty
    }

    public boolean insert(int x) {
        if (size >= A.length) {
            return false;// heap is full
        }
        int y = size++;
        while (y > 0 && x > A[(y - 1) / 2]) {
            A[y] = A[(y - 1) / 2];
            y = (y - 1) / 2;// move up
        }
        A[y] = x;// insert x at position y
        return true;// insertion successful
    }

    public int deleteMax() {
        if (size <= 0) {
            return -1;// heap is empty
        }
        int max = A[0];
        int x = A[--size];
        int y = 0;
        while (y * 2 + 1 < size) {
            int z = y * 2 + 1;
            if (z + 1 < size && A[z + 1] > A[z]) {
                z++;
            }// find child with greater value
            if (x >= A[z]) {
                break;
            }// x is smaller than child, so done
            A[y] = A[z];
            y = z;// move down to child
        }
        A[y] = x;// insert x at position y
        return max;
    }

    public static void heapSort(int[] A) {
        MaxHeap heap = new MaxHeap(A);
        for (int j : A) {
            heap.insert(j);
        }// build heap
        for (int i = A.length - 1; i >= 0; i--) {
            A[i] = heap.deleteMax();
        }// sort heap in descending order
    }

    public static void main(String[] args) {
        int n = 100000;// size of array
        int[] A = new int[n];
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            A[i] = rand.nextInt(1000);
        }// generate random array
        long startTime = System.currentTimeMillis();
        heapSort(A);
        long endTime = System.currentTimeMillis();
        System.out.println(endTime - startTime);// print time taken to sort array
    }
}

