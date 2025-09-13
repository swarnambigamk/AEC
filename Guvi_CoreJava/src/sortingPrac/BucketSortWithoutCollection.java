package sortingPrac;

public class BucketSortWithoutCollection {

    public static void bucketSort(double[] arr) {
        int n = arr.length;
        double[][] buckets = new double[n][n]; // n buckets, each can hold n elements
        int[] bucketCount = new int[n];        // to keep track of number of elements in each bucket

        // Step 1: Distribute array elements into buckets
        for (int i = 0; i < n; i++) {
            int bucketIndex = (int) (arr[i] * n);
            if (bucketIndex == n) bucketIndex = n - 1; // edge case for 1.0
            buckets[bucketIndex][bucketCount[bucketIndex]] = arr[i];
            bucketCount[bucketIndex]++;
        }

        // Step 2: Sort individual buckets using insertion sort
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < bucketCount[i]; j++) {
                double key = buckets[i][j];
                int k = j - 1;
                while (k >= 0 && buckets[i][k] > key) {
                    buckets[i][k + 1] = buckets[i][k];
                    k--;
                }
                buckets[i][k + 1] = key;
            }
        }

        // Step 3: Concatenate buckets back into original array
        int index = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < bucketCount[i]; j++) {
                arr[index++] = buckets[i][j];
            }
        }
    }

    public static void main(String[] args) {
        double[] arr = {0.897, 0.565, 0.656, 0.1234, 0.665, 0.3434};

        System.out.println("Original Array:");
        for (double num : arr) System.out.print(num + " ");
        System.out.println();

        bucketSort(arr);

        System.out.println("Sorted Array:");
        for (double num : arr) System.out.print(num + " ");
    }
}