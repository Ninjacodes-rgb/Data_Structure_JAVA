package LinearSearch;

public class LS_6_2dArrayOrMatrix {
    public static void main(String[] args) {
        int arr2d[][]= {
                {2,4,1,5,1},
                {6,7,3,4,2},
                {8,1,2,2,3},
                {5,5,5,8,4}
        };
        SearchIn2dArray(arr2d, 3, false);

    }
    public static void SearchIn2dArray(int arr2d[][] , int target , boolean findLast){
        int outerIndex = -1;
        int innerIndex = -1;
        for (int i = 0 ; i< arr2d.length; i++){
            for (int j = 0 ; j<arr2d[i].length ; j++){
                if (target == arr2d[i][j]){
                    outerIndex = i;
                    innerIndex = j;
                    if (findLast == false){
                        break;
                    }
                }
            }
        }
        if (outerIndex != -1) {
            System.out.println("Found at: (" + outerIndex + ", " + innerIndex + ")");
        } else {
            System.out.println("Element not found");
        }
    }

}
