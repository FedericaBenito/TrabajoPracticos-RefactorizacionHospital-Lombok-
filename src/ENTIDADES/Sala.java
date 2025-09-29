package ENTIDADES;

public class Sala {
    private int numero;
    private String tipo; // Ejemplo: "Consulta", "Emergencia", etc.

    // Constructor de Sala
    public Sala(int numero, String tipo) {
        this.numero = numero;
        this.tipo = tipo;
    }

    // Getters y setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}

