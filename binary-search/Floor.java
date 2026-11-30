// Floor: Greatest element in array smaller or equal to target

// Example 1:
// Input: arr = [2, 3, 5, 9, 14, 16, 18], target = 15
// Ouput: 

import java.util.Arrays;

class Floor {

    public int floor(int[] arr, int target) {

        int start = 0, end = arr.length - 1, mid;
        while(start<=end) {
            mid = start+(end-start)/2;

            if(target<arr[mid]) {
                end = mid - 1;
            } else if(target>arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }

        return end;
    }

    public static void main(String[] args) {

        int arr[] = {2, 3, 5, 9, 14, 16, 18};
        int target = -15;

        Floor obj = new Floor();
        int ans = obj.floor(arr, target);
        System.out.println("Input: "+ Arrays.toString(arr));
        System.out.println("Output: "+ ans);
    }
}
