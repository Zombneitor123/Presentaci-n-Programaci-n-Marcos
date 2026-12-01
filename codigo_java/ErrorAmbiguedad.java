public class ErrorAmbiguedad {
    static void operar(int a, double b) {
        System.out.println("int-double: " + (a + b));
    }
    static void operar(double a, int b) {
        System.out.println("double-int: " + (a + b));
    }
    public static void main(String[] args) {
        operar(2, 3);
    }
}
