package sortingPrac;

import java.util.*;

public class BucketSort {
    static void bucketSort(float arr[], int n) {
        if (n <= 0)
            return;
        
        // Create n empty buckets
        @SuppressWarnings("unchecked")
        Vector<Float>[] buckets = new Vector[n];
        for (int i = 0; i < n; i++)
            buckets[i] = new Vector<Float>();

        // Put array elements into buckets
        for (int i = 0; i < n; i++) {
            int idx = (int) arr[i] * n;
            buckets[idx].add(arr[i]);
        }

        // Sort each bucket
        for (int i = 0; i < n; i++)
            Collections.sort(buckets[i]);

        // Concatenate all buckets
        int index = 0;
        for (int i = 0; i < n; i++) {
            for (float num : buckets[i]) {
                arr[index++] = num;
            }
        }
    }

    public static void main(String args[]) {
        float arr[] = { (float)0.897, (float)0.565,
                        (float)0.656, (float)0.1234,
                        (float)0.665, (float)0.3434 };
        int n = arr.length;
        System.out.println("Original Array: " + Arrays.toString(arr));
        bucketSort(arr, n);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
    }
}

