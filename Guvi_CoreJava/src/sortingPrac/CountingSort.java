package sortingPrac;


public class CountingSort {

    // Function to perform Counting Sort
    public static void countingSort(int[] arr) {
        int n = arr.length;

        // Step 1: Find maximum value
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max)
                max = arr[i];
        }

        // Step 2: Create count array
        int[] count = new int[max + 1];

        // Step 3: Store frequency of each element
        for (int i = 0; i < n; i++) {
            count[arr[i]]++;
        }

        // Step 4: Modify count array (cumulative sum)
        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1];
        }

        // Step 5: Build output array (stable order)
        int[] output = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            output[count[arr[i]] - 1] = arr[i];
            count[arr[i]]--;
        }

        // Step 6: Copy output to original array
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    // Main function
    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 8, 3, 3, 1};

        System.out.println("Original Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        countingSort(arr);

        System.out.println("\nSorted Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
