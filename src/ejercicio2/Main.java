package ejercicio2;

public class Main {
    public static void main(String[] args) {
        
        // Creación de los objetos según el ejemplo
        Empleado E1 = new Empleado("Rafa");
        Directivo D1 = new Directivo("Mario");
        Operario OP1 = new Operario("Alfonso");
        Oficial OF1 = new Oficial("Luis");
        Tecnico T1 = new Tecnico("Pablo");

        // Impresión de resultados
        // Al usar System.out.println(), Java llama automáticamente al método toString() de cada objeto
        System.out.println(E1);
        System.out.println(D1);
        System.out.println(OP1);
        System.out.println(OF1);
        System.out.println(T1);
    }
}