public class PromocionImplicita {
    static void mostrar(double x) {
        System.out.println("double: " + x);
    }
    static void mostrar(String s) {
        System.out.println("String: " + s);
    }
    public static void main(String[] args) {
        mostrar(5);
        mostrar("Hola");
    }
}
