package R_Level_1;

public class OneToN {
    public static void main(String[] args) {
        call(5);
    }

    static void call(int n){
        if (n == 0){
            return;
        }
        call(n-1);
        System.out.println(n);
    }
}
