package EXCEPTIONS;

// Excepción personalizada para manejar errores relacionados con citas
public class CitaException extends Exception {
    public CitaException(String message) {
        super(message);
    }
}
