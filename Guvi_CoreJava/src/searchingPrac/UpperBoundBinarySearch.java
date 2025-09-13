package searchingPrac;

class UpperBoundBinarySearch {
    static int upperBound(int[] arr, int target) {
        int low = 0, high = arr.length, result = arr.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] > target) {
                result = mid;
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int arr[] = {2, 4, 4, 4, 10, 18, 20};

        int target1 = 4;
        int target2 = 5;
        int target3 = 20;

        System.out.println("Array: {2, 4, 4, 4, 10, 18, 20}");

        System.out.println("\nTarget = " + target1);
        System.out.println("Upper Bound: " + upperBound(arr, target1));

        System.out.println("\nTarget = " + target2);
        System.out.println("Upper Bound: " + upperBound(arr, target2));

        System.out.println("\nTarget = " + target3);
        System.out.println("Upper Bound: " + upperBound(arr, target3));
    }
}