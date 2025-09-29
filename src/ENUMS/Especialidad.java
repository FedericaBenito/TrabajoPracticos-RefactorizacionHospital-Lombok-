package ENUMS;

public enum Especialidad {
    CARDIOLOGIA("Cardiología"),
    PEDIATRIA("Pediatría"),
    NEUROLOGIA("Neurología"),
    DERMATOLOGIA("Dermatología"),
    TRAUMATOLOGIA("Traumatología"),
    GINECOLOGIA("Ginecología"),
    ONCOLOGIA("Oncología"),
    OFTALMOLOGIA("Oftalmología"),
    PSIQUIATRIA("Psiquiatría"),
    UROLOGIA("Urología"),
    GASTROENTEROLOGIA("Gastroenterología"),
    ENDOCRINOLOGIA("Endocrinología");

    private final String nombre;

    Especialidad(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
