package LinearSearch;

public class LS_4_Find_Max {
    public static void main(String[] args) {
        int arr[]= {2,2,3,4,1,7,2,9};
        FindMax(arr);
    }
    public static void FindMax(int arr[]){
        int max = arr[0];
//        int res1 = Integer.MIN_VALUE;
        for (int i = 0; i<arr.length;i++){
            if (max < arr[i]){
                max = arr[i];
            }
        }
        System.out.println("Maximum element is: " + max);
    }
}
