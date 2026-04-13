package ejercicio1;

public class HoraExacta extends Hora {
    protected int segundos;

    // Constructor: Usa super() para inicializar hora y minutos, y valida los segundos
    public HoraExacta(int hora, int minutos, int segundos) {
        super(hora, minutos); // Llama al constructor de la clase Hora
        if (!setSegundo(segundos)) {
            this.segundos = 0; // Valor por defecto si es inválido
        }
    }

    // Asigna segundos si el valor es válido (0-59)
    public boolean setSegundo(int valor) {
        boolean esValido = false;
        if (valor >= 0 && valor <= 59) {
            this.segundos = valor;
            esValido = true;
        }
        return esValido;
    }

    // Sobrescribe el método inc() para incrementar un segundo
    @Override
    public void inc() {
        segundos++;
        if (segundos > 59) {
            segundos = 0;
            super.inc(); // Si los segundos llegan a 60, llamamos al inc() de la clase padre (minutos)
        }
    }

    // Sobrescribe toString() para incluir los segundos
    @Override
    public String toString() {
        // Aprovechamos el toString de la clase padre y añadimos los segundos
        return super.toString() + ":" + String.format("%02d", segundos);
    }
}