package EXCEPTIONS;

// Excepción personalizada para manejar errores de validación
public class ValidacionException extends Exception {
    public ValidacionException(String message) {
        super(message);
    }
}
