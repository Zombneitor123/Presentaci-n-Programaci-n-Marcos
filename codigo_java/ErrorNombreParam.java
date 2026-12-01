public class ErrorNombreParam {
    static int doble(int a) {
        return a * 2;
    }
    static int doble(int b) {
        return b * 3;
    }
    public static void main(String[] args) {
        System.out.println(doble(4));
    }
}
