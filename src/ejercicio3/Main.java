package ejercicio3;

public class Main {
    public static void main(String[] args) {
        Producto p1 = new Producto("Tornillo", 0.50);
        Perecedero p2 = new Perecedero("Leche", 1.20, 1); // Queda 1 día (se divide entre 4)
        NoPerecedero p3 = new NoPerecedero("Arroz", 2.00, "Cereal");

        int cantidad = 10;

        System.out.println(p1 + " | Total (10 unidades): " + p1.calcular(cantidad));
        System.out.println(p2 + " | Total (10 unidades con descuento): " + p2.calcular(cantidad));
        System.out.println(p3 + " | Total (10 unidades): " + p3.calcular(cantidad));
    }
}