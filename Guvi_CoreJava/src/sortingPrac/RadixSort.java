package sortingPrac;

//Java Program for Radix Sort (LSD)
import java.util.*;

public class RadixSort {
 // Get maximum value in array
 static int getMax(int arr[]) {
     int max = arr[0];
     for (int i = 1; i < arr.length; i++)
         if (arr[i] > max)
             max = arr[i];
     return max;
 }

 // Counting sort by digit
 static void countingSort(int arr[], int exp) {
     int n = arr.length;
     int output[] = new int[n];
     int count[] = new int[10];
     Arrays.fill(count, 0);

     // Count occurrences of digits
     for (int i = 0; i < n; i++)
         count[(arr[i] / exp) % 10]++;

     // Cumulative count
     for (int i = 1; i < 10; i++)
         count[i] += count[i - 1];

     // Build output array
     for (int i = n - 1; i >= 0; i--) {
         output[count[(arr[i] / exp) % 10] - 1] = arr[i];
         count[(arr[i] / exp) % 10]--;
     }

     // Copy to original array
     for (int i = 0; i < n; i++)
         arr[i] = output[i];
 }

 // Main Radix Sort
 static void radixSort(int arr[]) {
     int m = getMax(arr);
     for (int exp = 1; m / exp > 0; exp *= 10)
         countingSort(arr, exp);
 }

 public static void main(String[] args) {
     int arr[] = {170, 45, 75, 90, 802, 24, 2, 66};
     System.out.println("Original Array: " + Arrays.toString(arr));
     radixSort(arr);
     System.out.println("Sorted Array: " + Arrays.toString(arr));
 }
}
