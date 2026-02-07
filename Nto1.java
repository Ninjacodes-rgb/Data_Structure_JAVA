package R_Level_1;

public class Nto1 {
    public static void main(String[] args) {
        call(5);
    }
    static void call(int n){
        if (n == 0){
            return ;
        }
        System.out.println(n);
        call(n-1);
    }
}
