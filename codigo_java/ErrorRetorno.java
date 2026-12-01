public class ErrorRetorno {
    static int doble(int n) {
        return n * 2;
    }
    static double doble(int n) {
        return n * 2.0;
    }
    public static void main(String[] args) {
        System.out.println(doble(4));
    }
}
