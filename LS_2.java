package LinearSearch;

public class LS_2 {
    public static void main(String[] args) {
        int arr[] = {2,2,3,4,1,7,2,9};
        LinearSearch(arr, 2 , false);
        LinearSearch(arr, 2 , true);

    }
    public static void LinearSearch(int arr[], int target, boolean findLast ){
        int ans = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                ans = i;
                if (findLast == false) {
                    break;
                }
            }
        }
            if (ans == -1) {
                System.out.println("Element not present in array");
            } else {
                System.out.println("Find element at pos: " + ans);
            }
        }
    }
