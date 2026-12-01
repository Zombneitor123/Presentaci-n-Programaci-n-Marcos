public class EntradaCine {
    static double precio(int uds) { return uds * 8.0; }
    static double precio(int uds, double dto) {
        return precio(uds) - dto;
    }
    static String precio(String bono, int uds) {
        return bono + ": " + (uds * 6.0) + " EUR";
    }
    public static void main(String[] args) {
        System.out.println(precio(2));
        System.out.println(precio(2, 3.5));
        System.out.println(precio("VIP", 2));
    }
}
