package ejercicio1;

public class Hora {
    protected int hora;
    protected int minutos;

    // Constructor: Valida los parámetros antes de asignar
    public Hora(int hora, int minutos) {
        if (!setHora(hora)) {
            this.hora = 0; // Valor por defecto si es inválido
        }
        if (!setMinutos(minutos)) {
            this.minutos = 0; // Valor por defecto si es inválido
        }
    }

    // Incrementa la hora en un minuto
    public void inc() {
        minutos++;
        if (minutos > 59) {
            minutos = 0;
            hora++;
            if (hora > 23) {
                hora = 0;
            }
        }
    }

    // Asigna minutos si el valor es válido (0-59)
    public boolean setMinutos(int valor) {
        boolean esValido = false;
        if (valor >= 0 && valor <= 59) {
            this.minutos = valor;
            esValido = true;
        }
        return esValido;
    }

    // Asigna hora si el valor es válido (0-23)
    public boolean setHora(int valor) {
        boolean esValido = false;
        if (valor >= 0 && valor <= 23) {
            this.hora = valor;
            esValido = true;
        }
        return esValido;
    }

    // Devuelve la representación "hora:minutos"
    @Override
    public String toString() {
        return hora + ":" + String.format("%02d", minutos);
    }
}
	
	

