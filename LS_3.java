package LinearSearch;

// Multiple occurrences
public class LS_3 {
    public static void main(String[] args) {
        int arr[] = {2, 2, 3, 4, 1, 7, 2, 9};
        LinearSearchMultipleOcc(arr, 2);
    }

    public static void LinearSearchMultipleOcc(int arr[], int target) {
        int ans[] = new int[arr.length];
        int k = 0;

        // Store indices of occurrences
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                ans[k] = i;
                k++;
            }
        }

        if (k == 0) {
            System.out.println("Element not present in array");
        } else {
            System.out.print("Element found at positions: ");
            for (int i = 0; i < k; i++) {
                System.out.print(ans[i] + " ");
            }
        }
    }
}
