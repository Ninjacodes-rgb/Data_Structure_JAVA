package R_Level_1;

public class OneToNTo1 {
    public static void main(String[] args) {
        callBoth(5);
    }
    static void callBoth(int n){
        if (n == 0){
            return;
        }
        System.out.println(n);
        callBoth(n-1);
        System.out.println(n);
    }
}
