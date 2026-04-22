// import java.util.*;

// public class BinarySearch {

//     // ---------- Linear Search ----------
//     public static int linearSearch(int[] arr, int key) {
//         for (int i = 0; i < arr.length; i++) {
//             if (arr[i] == key)
//                 return i;
//         }
//         return -1;
//     }

//     // ---------- Binary Search ----------
//     public static int binarySearch(int[] arr, int key) {
//         int low = 0, high = arr.length - 1;

//         while (low <= high) {
//             int mid = (low + high) / 2;

//             if (arr[mid] == key)
//                 return mid;
//             else if (arr[mid] < key)
//                 low = mid + 1;
//             else
//                 high = mid - 1;
//         }
//         return -1;
//     }

//     public static void main(String[] args) {

//         System.out.println("Name: RASHI YADAV");
//         System.out.println("Roll No: 2401350003\n");

//         int sizes[] = {10, 100, 500, 1000};
//         Random rand = new Random();

//         for (int n : sizes) {

//             int arr[] = new int[n];

//             for (int i = 0; i < n; i++) {
//                 arr[i] = rand.nextInt(1000);
//             }

//             Arrays.sort(arr);

//             int keyBest = arr[0];
//             int keyAvg = arr[n / 2];
//             int keyWorst = -1;

//             // Linear Search
//             long start = System.nanoTime();
//             linearSearch(arr, keyBest);
//             long linearBest = System.nanoTime() - start;

//             start = System.nanoTime();
//             linearSearch(arr, keyAvg);
//             long linearAvg = System.nanoTime() - start;

//             start = System.nanoTime();
//             linearSearch(arr, keyWorst);
//             long linearWorst = System.nanoTime() - start;

//             // Binary Search
//             start = System.nanoTime();
//             binarySearch(arr, keyBest);
//             long binaryBest = System.nanoTime() - start;

//             start = System.nanoTime();
//             binarySearch(arr, keyAvg);
//             long binaryAvg = System.nanoTime() - start;

//             start = System.nanoTime();
//             binarySearch(arr, keyWorst);
//             long binaryWorst = System.nanoTime() - start;

//             System.out.println("Input Size: " + n);
//             System.out.println("Linear Best: " + linearBest);
//             System.out.println("Linear Avg: " + linearAvg);
//             System.out.println("Linear Worst: " + linearWorst);

//             System.out.println("Binary Best: " + binaryBest);
//             System.out.println("Binary Avg: " + binaryAvg);
//             System.out.println("Binary Worst: " + binaryWorst);

//             System.out.println("----------------------------------");
//         }
//     }
// }


import java.util.*;

public class  BinarySearch {

    // ---------- Linear Search ----------
    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key)
                return i;
        }
        return -1;
    }

    // ---------- Binary Search ----------
    public static int binarySearch(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key)
                return mid;
            else if (arr[mid] < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        int sizes[] = {10, 100, 500, 1000};
        Random rand = new Random();

        for (int n : sizes) {

            int arr[] = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = rand.nextInt(1000);
            }

            Arrays.sort(arr);

            int keyBest = arr[0];
            int keyAvg = arr[n / 2];
            int keyWorst = -1;

            // Linear Search
            long start = System.nanoTime();
            linearSearch(arr, keyBest);
            long linearBest = System.nanoTime() - start;

            start = System.nanoTime();
            linearSearch(arr, keyAvg);
            long linearAvg = System.nanoTime() - start;

            start = System.nanoTime();
            linearSearch(arr, keyWorst);
            long linearWorst = System.nanoTime() - start;

            // Binary Search
            start = System.nanoTime();
            binarySearch(arr, keyBest);
            long binaryBest = System.nanoTime() - start;

            start = System.nanoTime();
            binarySearch(arr, keyAvg);
            long binaryAvg = System.nanoTime() - start;

            start = System.nanoTime();
            binarySearch(arr, keyWorst);
            long binaryWorst = System.nanoTime() - start;

            System.out.println("Input Size: " + n);
            System.out.println("Linear Best: " + linearBest);
            System.out.println("Linear Avg: " + linearAvg);
            System.out.println("Linear Worst: " + linearWorst);

            System.out.println("Binary Best: " + binaryBest);
            System.out.println("Binary Avg: " + binaryAvg);
            System.out.println("Binary Worst: " + binaryWorst);

            System.out.println("----------------------------------");
        }
    }
}