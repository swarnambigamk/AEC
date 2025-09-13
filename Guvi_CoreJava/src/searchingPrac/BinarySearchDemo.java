package searchingPrac;

import java.util.Arrays;

public class BinarySearchDemo {
    public static int binarySearch(int arr[], int key) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == key)
                return mid;
            if (arr[mid] < key)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {2, 6, 8, 12, 15, 20};
        int key = 8;

        int result = binarySearch(arr, key);
        if (result == -1)
            System.out.println("Element not found");
        else
            System.out.println("Element found at index " + result);
    }
}
