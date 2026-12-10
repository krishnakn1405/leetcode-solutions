// Find position of an element in a sorted array of infinite numbers

// Given a sorted array arr[] of infinite numbers. The task is to search for an element k in the array.

// Examples:
// Input: arr[] = [3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170], k = 10
// Output: 4
// Explanation: 10 is at index 4 in array.

// Input: arr[] = [2, 5, 7, 9], k = 3
// Output: -1
// Explanation: 3 is not present in array.

public class InfiniteArray {


    public int ans(int[] arr, int target) {

        // first find the range
        // first start with a box of size 2
        int start = 0;
        int end = 1;

        // condition for the target to lie in the range
        while (target > arr[end]) {
            int temp = end + 1; // this is my new start
            // double the box value
            // end = previous end + sizeofbox*2
            end = end + (end - start + 1) * 2;
            start = temp;
        }

        return binarySearch(arr, target, start, end);
    }

    private int binarySearch(int[] arr, int target, int start, int end) {

        while(start <= end) {
            // find the middle element
            // int mid = (start + end) / 2; // might be possible that (start + end) exceeds the range of int in java
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                // ans found
                return mid;
            }
        }

        return -1;

    }


    public static void main(String[] args) {

        int[] arr = {3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170};
        int target = 10;

        InfiniteArray obj = new InfiniteArray();

        System.out.println("Output is: " + obj.ans(arr, target));

    }

}