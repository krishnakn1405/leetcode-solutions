// Find First and Last Position of Element in Sorted Array

// Given an array of integers arr sorted in non-decreasing order, find the starting and ending position of a given target value.

// If target is not found in the array, return [-1, -1].

// You must write an algorithm with O(log n) runtime complexity.

// Example 1:
// Input: arr = [5,7,7,8,8,10], target = 8
// Output: [3,4]

// Example 2:
// Input: arr = [5,7,7,8,8,10], target = 6
// Output: [-1,-1]

// Example 3:
// Input: arr = [], target = 0
// Output: [-1,-1]

import java.util.Arrays;

public class FindFirstAndLastPositionOfElementInSortedArray {

    public int[] searchRange(int[] arr, int target) {

        int[] ans = {-1, -1};

        ans[0] = search(arr, target, true);

        if(ans[0] != -1) {
            ans[1] = search(arr, target, false);
        }

        return ans;

    }

    private int search(int[] arr, int target, boolean findStartIndex) {
    
        int ans = -1;

        int start = 0, end = arr.length - 1, mid;
        
        while(start<=end) {
            mid = start+(end-start)/2;

            if(target<arr[mid]) {
                end = mid - 1;
            } else if(target>arr[mid]) {
                start = mid + 1;
            } else {
                ans = mid;
                if(findStartIndex) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }

        return ans;
    } 

    public static void main(String[] args) {

        int[] arr = {5, 7, 7, 7, 7, 8, 8, 10};
        int target = 7;

        FindFirstAndLastPositionOfElementInSortedArray obj= new FindFirstAndLastPositionOfElementInSortedArray();
        int[] result = obj.searchRange(arr, target);
        System.out.println("Input: " + Arrays.toString(arr));
        System.out.println("Target: "+target);
        System.out.println("Output: "+ Arrays.toString(result));
    }
}