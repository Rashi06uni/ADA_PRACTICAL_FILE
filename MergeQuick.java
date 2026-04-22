import java.util.Random;

public class MergeQuick {

    static long mergeComparisons = 0;
    static long quickComparisons = 0;

    // ---------- MERGE SORT ----------
    static void merge(int arr[], int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;

        int L[] = new int[n1];
        int R[] = new int[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[l + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[m + 1 + j];

        int i = 0, j = 0, k = l;

        while (i < n1 && j < n2) {
            mergeComparisons++;
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static void mergeSort(int arr[], int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    // ---------- QUICK SORT ----------
    static int partition(int arr[], int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            quickComparisons++;
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    static void quickSort(int arr[], int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // ---------- GENERATORS ----------
    static int[] generateRandom(int n) {
        Random r = new Random();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = r.nextInt(1000);
        return arr;
    }

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        int sizes[] = {10, 20, 30, 40};

        for (int n : sizes) {

            int arr1[] = generateRandom(n);
            int arr2[] = arr1.clone();

            mergeComparisons = 0;
            quickComparisons = 0;

            mergeSort(arr1, 0, n - 1);
            quickSort(arr2, 0, n - 1);

            System.out.println("Input Size: " + n);
            System.out.println("Merge Sort Comparisons: " + mergeComparisons);
            System.out.println("Quick Sort Comparisons: " + quickComparisons);
            System.out.println("----------------------------------");
        }
    }
}