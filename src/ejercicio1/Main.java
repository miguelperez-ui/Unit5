package ejercicio1;

public class Main {
    public static void main(String[] args) {
        
        // --- Prueba de la clase Hora ---
        System.out.println("--- PRUEBA CLASE HORA ---");
        Hora h = new Hora(23, 59);
        System.out.println("Hora inicial: " + h); // Debería mostrar 23:59
        
        h.inc();
        System.out.println("Después de inc(): " + h); // Debería mostrar 0:00 (cambio de día)
        
        if (h.setMinutos(45)) {
            System.out.println("Minutos cambiados: " + h);
        }

        // --- Prueba de la clase HoraExacta ---
        System.out.println("\n--- PRUEBA CLASE HORAEXACTA ---");
        HoraExacta he = new HoraExacta(12, 30, 59);
        System.out.println("Hora exacta inicial: " + he); // 12:30:59
        
        he.inc();
        System.out.println("Después de inc() (un segundo): " + he); // 12:31:00
        
        // Prueba de validación
        System.out.println("\n--- PRUEBA DE VALIDACIÓN ---");
        boolean exito = he.setSegundo(75); // Valor inválido
        System.out.println("¿Se pudo cambiar a 75 segundos?: " + (exito ? "Sí" : "No"));
        
        he.setHora(23);
        he.setMinutos(59);
        he.setSegundo(59);
        System.out.println("Casi medianoche: " + he);
        he.inc();
        System.out.println("Medianoche exacta: " + he); // 0:00:00
    }
}