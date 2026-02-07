package LinearSearch;

public class LS_5_Find_Min {
    public static void main(String[] args) {
        int arr[]={2,2,3,4,1,7,2,9};
        FindMin(arr);
    }
    public static void FindMin(int arr[]){
        int min= arr[0];
        for (int i = 1 ; i< arr.length; i++){
            if (min > arr[i]){
                min = arr[i];
            }
        }
        System.out.println("Minimum element is: "+ min);
    }
}
